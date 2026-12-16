package com.model;

public class Payment{
    private String cardNo;
    private double amt;

    public Payment() {}

    public Payment(String cardNo, double amt) {
        this.cardNo = cardNo;
        this.amt = amt;
    }

    public String getCardNo() { return cardNo; }
    public void setCardNo(String cardNo) { this.cardNo = cardNo; }

    public double getAmt() { return amt; }
    public void setAmt(double amt) { this.amt = amt; }
}