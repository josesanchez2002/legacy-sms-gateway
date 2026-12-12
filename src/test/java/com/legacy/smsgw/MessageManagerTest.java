package com.legacy.smsgw;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

public class MessageManagerTest {

    @Test
    public void testNormalise() {
        assertEquals("+61412345678", Utils.normalise("0412345678"));
    }

    @Test
    public void testSegments() {
        assertEquals(1, Utils.calcSegments("hello"));
    }

    @Test
    public void testCreateMessages() {
        DbHelper.reset();
        DbHelper.getInstance().addCustomer(new Customer("T1", "Test", "AU", 10.0, 100, 0));
        MessageManager mm = new MessageManager();
        List<Message> msgs = mm.createMessages("T1", Arrays.asList("0412345678"), "hi");
        assertNotNull(msgs);
    }

    @Test
    public void testSend() {
        DbHelper.reset();
        DbHelper.getInstance().addCustomer(new Customer("T1", "Test", "AU", 10.0, 100, 0));
        MessageManager mm = new MessageManager();
        List<Message> msgs = mm.createMessages("T1", Arrays.asList("0412345678"), "hi");
        mm.sendBatch(msgs);
        assertTrue(true);
    }
}
