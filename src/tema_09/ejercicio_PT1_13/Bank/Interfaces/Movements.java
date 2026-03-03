package tema_09.ejercicio_PT1_13.Bank.Interfaces;

public interface Movements {
    public void deposit(long amount);
    public void withdraw(long amount);
    public void transfer(long amount, String iban);
}
