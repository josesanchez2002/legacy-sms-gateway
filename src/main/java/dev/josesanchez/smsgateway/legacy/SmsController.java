package dev.josesanchez.smsgateway.legacy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SmsController {

    @Autowired
    SmsManager manager;

    @Autowired
    ReceiptProcessor receipts;

    // body: {"to": "+61400111222", "text": "hello"}
    @PostMapping("/api/sms")
    public ResponseEntity<String> send(@RequestBody String json) {
        try {
            String to = getField(json, "to");
            String text = getField(json, "text");
            SmsRecord r = manager.sendSms(to, text);
            if (r == null) {
                return ResponseEntity.badRequest().body("{\"error\":\"invalid request\"}");
            }
            return ResponseEntity.status(202).body("{\"id\":\"" + r.id + "\",\"status\":\"" + r.status + "\"}");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    // carrier posts delivery receipts here, form encoded
    @PostMapping("/api/receipts")
    public ResponseEntity<String> receipt(@RequestBody String body) {
        boolean ok = receipts.process(body);
        if (!ok) {
            return ResponseEntity.badRequest().body("bad receipt");
        }
        return ResponseEntity.ok("OK");
    }

    @GetMapping("/api/sms/{id}")
    public ResponseEntity<String> status(@PathVariable String id) {
        try {
            SmsRecord r = manager.getStatus(id);
            if (r == null) {
                return ResponseEntity.status(404).body("{\"error\":\"not found\"}");
            }
            String json = "{\"id\":\"" + r.id + "\",\"to\":\"" + r.to + "\",\"status\":\"" + r.status + "\"";
            if (r.carrierRef != null) {
                json = json + ",\"carrierRef\":\"" + r.carrierRef + "\"";
            }
            if (r.failureReason != null) {
                json = json + ",\"failureReason\":\"" + r.failureReason + "\"";
            }
            json = json + "}";
            return ResponseEntity.ok().header("Content-Type", "application/json").body(json);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    // very simple json reader, good enough for our payloads
    private String getField(String json, String name) {
        int i = json.indexOf("\"" + name + "\"");
        if (i < 0) return null;
        int colon = json.indexOf(":", i);
        int start = json.indexOf("\"", colon + 1);
        int end = json.indexOf("\"", start + 1);
        return json.substring(start + 1, end);
    }
}
