package dev.josesanchez.smsgateway.legacy;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Stand-in for a real SMS carrier, so the gateway can be run without paying anyone.
 * NOT part of the kata: you do not need to refactor this class.
 *
 * Behaviour by destination number:
 *   ends in 0000  -> HTTP 500 (carrier failure)
 *   ends in 9999  -> responds after 8 seconds (slower than the gateway's timeout)
 *   anything else -> HTTP 200 with a carrier reference
 */
@RestController
public class FakeCarrierController {

    @PostMapping("/fake-carrier/send")
    public ResponseEntity<String> send(@RequestParam("to") String to,
                                       @RequestParam(value = "text", required = false) String text)
            throws InterruptedException {
        if (to.endsWith("0000")) {
            return ResponseEntity.internalServerError().body("CARRIER_UNAVAILABLE");
        }
        if (to.endsWith("9999")) {
            Thread.sleep(8000);
        }
        return ResponseEntity.ok("C-" + UUID.randomUUID().toString().substring(0, 8));
    }
}
