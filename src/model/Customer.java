package model;

public class Customer {
    private final String customerId; // unique id assigned by BankSystem
    private String name;
    private String address;
    private String phone;

    private SavingsAccount savingsAccount; // may be null
    private CheckingAccount checkingAccount; // may be null

    public Customer(String customerId, String name, String address, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public SavingsAccount getSavingsAccount() {
        return savingsAccount;
    }

    public CheckingAccount getCheckingAccount() {
        return checkingAccount;
    }

    public boolean hasSavings() {
        return savingsAccount != null;
    }

    public boolean hasChecking() {
        return checkingAccount != null;
    }

    public void setSavingsAccount(SavingsAccount acc) {
        this.savingsAccount = acc;
    }

    public void setCheckingAccount(CheckingAccount acc) {
        this.checkingAccount = acc;
    }

    public void removeSavingsAccount() {
        this.savingsAccount = null;
    }

    public void removeCheckingAccount() {
        this.checkingAccount = null;
    }


    @Override
    public String toString() {
        return "Customer : \n" +
                "       CustomerId ='" + customerId + "\',\n" +
                "       Name ='" + name + "\',\n" +
                "       Address ='" + address + "\',\n" +
                "       Phone ='" + phone + "\'\n\n";
    }
}
