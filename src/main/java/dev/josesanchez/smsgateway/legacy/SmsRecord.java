package dev.josesanchez.smsgateway.legacy;

import java.util.Date;

public class SmsRecord {

    public String id;
    public String to;
    public String text;
    public String status;
    public String carrierRef;
    public String failureReason;
    public Date created;

    public SmsRecord() {
    }

    public SmsRecord(String id, String to, String text, String status) {
        this.id = id;
        this.to = to;
        this.text = text;
        this.status = status;
        this.created = new Date();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || !(o instanceof SmsRecord)) return false;
        SmsRecord other = (SmsRecord) o;
        return id != null && id.equals(other.id);
    }

    public String toString() {
        return "SmsRecord[id=" + id + ", to=" + to + ", text=" + text + ", status=" + status + ", ref=" + carrierRef + "]";
    }
}
