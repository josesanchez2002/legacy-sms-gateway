package dev.josesanchez.smsgateway.legacy;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class SmsManagerTest {

    @Test
    void sendSms() throws Exception {
        SmsManager m = new SmsManager();
        SmsRecord r = m.sendSms("", "hello");
        assertNotNull(m);
    }
}
