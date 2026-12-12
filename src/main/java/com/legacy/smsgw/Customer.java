package com.legacy.smsgw;

public class Customer {

    private String id;
    private String name;
    private String country;
    private double balance;
    private Integer monthlyQuota;
    private Integer sentThisMonth;

    public Customer(String id, String name, String country, double balance, Integer monthlyQuota, Integer sentThisMonth) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.balance = balance;
        this.monthlyQuota = monthlyQuota;
        this.sentThisMonth = sentThisMonth;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCountry() { return country; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public Integer getMonthlyQuota() { return monthlyQuota; }
    public Integer getSentThisMonth() { return sentThisMonth; }
    public void setSentThisMonth(Integer sentThisMonth) { this.sentThisMonth = sentThisMonth; }

    public boolean quotaReached() {
        return sentThisMonth == monthlyQuota;
    }
}
