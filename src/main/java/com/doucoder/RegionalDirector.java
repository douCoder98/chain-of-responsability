package com.doucoder;

public class RegionalDirector extends Approver {
    private final String role = "REGIONAL_DIRECTOR";
    private final String password = "123456";
    private final String otp = "2222";

    public RegionalDirector(String role, String password, String otp) {
        super(role, password, otp);
    }

    protected boolean process(double amount, String password, String role, String otp) {
        if (!login(password, role, otp)) {
            System.out.println("Échec de l'authentification pour le directeur régional");
            return false;
        } else {
            System.out.println("Authentification réussie pour le directeur régional");
        }
        if (amount > 5000 && amount <= 20000) {
            System.out.println("Approuvé par le directeur régional");
            return true;
        }
        return false;
    }

    protected boolean login(String password, String role, String otp) {
        return this.password.equals(password) && this.role.equals(role) && this.otp.equals(otp);
    }
}
