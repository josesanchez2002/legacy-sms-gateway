package dev.josesanchez.smsgateway.legacy;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class CarrierConnection {

    private static CarrierConnection instance;

    private String url = "http://localhost:8080/fake-carrier/send";
    private int connectTimeout = 5000;
    private int readTimeout = 5000;
    private String apiKey = "legacy-carrier-key-123456";

    private CarrierConnection() {
    }

    public static CarrierConnection getInstance() {
        if (instance == null) {
            instance = new CarrierConnection();
        }
        return instance;
    }

    // returns the carrier reference, or null if it didn't work
    public String send(String to, String text) {
        try {
            HttpURLConnection con = (HttpURLConnection) new URL(url).openConnection();
            con.setRequestMethod("POST");
            con.setConnectTimeout(connectTimeout);
            con.setReadTimeout(readTimeout);
            con.setDoOutput(true);
            con.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            con.setRequestProperty("X-Api-Key", apiKey);
            String form = "to=" + to + "&text=" + text;
            OutputStream os = con.getOutputStream();
            os.write(form.getBytes());
            os.flush();
            int code = con.getResponseCode();
            if (code != 200) {
                InputStream err = con.getErrorStream();
                BufferedReader r = new BufferedReader(new InputStreamReader(err));
                String line = r.readLine();
                System.out.println("Carrier error " + code + ": " + line);
                return null;
            }
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String ref = in.readLine();
            in.close();
            return ref;
        } catch (Exception e) {
            return null;
        }
    }
}
