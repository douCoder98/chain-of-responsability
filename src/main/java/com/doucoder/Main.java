package com.doucoder;

public class Main {
    public static void main(String[] args) {
        Approver teller = new Teller("TELLER", "123456", "0000");
        
        teller.setNextApprover(new RegionalDirector("REGIONAL_DIRECTOR", "123456", "2222"))
                .setNextApprover(new BankManager("BANK_MANAGER", "123456", "3333"))
                .setNextApprover(new NationalDirector("NATIONAL_DIRECTOR", "123456", "1111"));

        double[] amounts = { 500, 25000, 200000, 2000, 10000 };

        for (double amount : amounts) {
            System.out.println("Demande d'approbation pour le montant: " + amount);
            teller.approve(amount);
            System.out.println();
        }
    }
}