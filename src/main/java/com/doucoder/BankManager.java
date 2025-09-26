package com.doucoder;

public class BankManager extends Approver {
    private final String role = "BANK_MANAGER";
    private final String password = "123456";
    private final String otp = "3333";
    
    public BankManager(String role, String password, String otp) {
        super(role, password, otp);
    }

    protected boolean process(double amount, String password, String role, String otp) {
        if (!login(password, role, otp)) {
            System.out.println("Échec de l'authentification pour le guichetier");
            return false;
        } else {
            System.out.println("Authentification réussie pour le manager de banque");
        }

        if (amount > 1000 && amount <= 5000) {
            System.out.println("Approuvé par le directeur de l'agence");
            return true;
        }
        return false;
    }

    protected boolean login(String password, String role, String otp) {
        return this.password.equals(password) && this.role.equals(role) && this.otp.equals(otp);
    }

}
