package com.doucoder;

public class Bank {

    public void approve(double amount) {
        if (amount <= 1000) {
            System.out.println("Approuvé par le guichetier");
        } else if (amount >1000 && amount <= 5000) {
            System.out.println("Appprouvé par le directeur de l'agence");
        } else if (amount > 5000 && amount <= 20000) {
            System.out.println("Approuvé par le directeur régional");
        } else {
            System.out.println("Refusé");
        }
    }

}
