class Bank {
    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    Bank(int userId, String userName, long accountNumber, String accountType, double balance) {
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    void displayBankDetails(){
        System.out.println("Bank name: " + bankName);
    }

    void displayUserDetails(){
        System.out.println("User Id: " + userId);
        System.out.println("User Name: " + userName);
    }

    void displayAccountDetails(){
        System.out.println("Account number: " + accountNumber);
        System.out.println("Account type: " + accountType);
        System.out.println("Current Balance: " + balance);
    }
}