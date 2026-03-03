package tema_09.ejercicio_PT1_13.Bank;

import tema_09.ejercicio_PT1_13.Bank.Interfaces.Movements;

public class CurrentAccount implements Movements{
    private String iban;
    private long balance;

    public CurrentAccount(){
        this.iban = "";
        this.balance = 0;
    }

    public CurrentAccount(long balance){
        this.iban = "";
        this.balance = balance;
    }

    @Override
    public void deposit(long amount) {
        
    }

    @Override
    public void withdraw(long amount) {
    }

    @Override
    public void transfer(long amount, String iban) {
    }

    public String getIban() {
        return iban;
    }

    public long getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString();
    }
}
