package com.legacy.smsgw;

import java.util.Date;

/**
 * SMS message.
 * TODO: make fields private one day (dmk 2014)
 */
public class Message {

    public String id;
    public String customerId;
    public String to;
    public String body;
    public String status;   // NEW, SENT, DELIVERED, FAILED, UNDELIV
    public String supplier;
    public Date createdAt;
    public Date deliveredAt;
    public int segments;
    public double cost;

    public Message(String id, String customerId, String to, String body) {
        this.id = id;
        this.customerId = customerId;
        this.to = to;
        this.body = body;
        this.status = "NEW";
        this.createdAt = new Date();
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public Date getDeliveredAt() {
        return deliveredAt;
    }

    // two messages are the same if same recipient and same text (used for de-dupe)
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Message)) return false;
        Message m = (Message) o;
        return m.to.equals(this.to) && m.body.equals(this.body);
    }

    public String toString() {
        return "Message[" + id + "," + to + "," + status + "," + supplier + "," + cost + "]";
    }
}
