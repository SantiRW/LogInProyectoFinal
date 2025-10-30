package com.example.loginpf.Model;

public class Client extends Person {
    private String userName;
    private String password;
    private double amount;

    public  Client() {
    }

    public Client(String userName, String password, double amount) {
        this.userName = userName;
        this.password = password;
        this.amount = amount;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Cliente";
    }

}
