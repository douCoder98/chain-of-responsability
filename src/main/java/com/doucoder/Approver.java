package com.doucoder;

public abstract class Approver {
    private Approver nextApprover;
    protected String role;
    protected String password;
    protected String otp;

    public Approver(String role, String password, String otp) {
        this.role = role;
        this.password = password;
        this.otp = otp;
    }

    public Approver setNextApprover(Approver nextApprover) {
        this.nextApprover = nextApprover;
        return this.nextApprover;
    }

    public void approve(double amount) {
        if (nextApprover != null && !process(amount, this.password, this.role, this.otp)) {
            nextApprover.approve(amount);
        }

        if (nextApprover == null && !process(amount, this.password, this.role, this.otp)) {
            System.out.println("Aucune approbation possible pour le montant: " + amount);
        }
    }

    protected abstract boolean login(String password, String role, String otp);

    protected abstract boolean process(double amount, String password, String role, String otp);
}
