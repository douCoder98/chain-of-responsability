package com.doucoder;

public class NationalDirector extends Approver {
    private final String role = "NATIONAL_DIRECTOR";
    private final String password = "123456";
    private final String otp = "1111";

    public NationalDirector(String role, String password, String otp) {
        super(role, password, otp);
    }

    protected boolean process(double amount, String password, String role, String otp) {
        if (!login(password, role, otp)) {
            System.out.println("Échec de l'authentification pour le directeur national");
            return false;
        } else {
            System.out.println("Authentification réussie pour le directeur national");
        }

        if (amount > 20000 && amount <= 100000) {
            System.out.println("Approuvé par le directeur national");
            return true;
        }
        return false;
    }

    protected boolean login(String password, String role, String otp) {
        return this.password.equals(password) && this.role.equals(role) && this.otp.equals(otp);
    }
}
