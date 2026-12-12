package dev.josesanchez.smsgateway.legacy;

public interface ReceiptListener {
    void onReceipt(String carrierRef, String status);
}
