class Bank {
    int bankId;
    String bankName;
    String branch;
    String ifscCode;
    String city;
    AccountHolder accountHolder;

    public void getBankDetails() {
        System.out.println("the bank Id is " + bankId);
        System.out.println("the bank Name is " + bankName);
        System.out.println("the bank branch is " + branch);
        System.out.println("the bank ifscCode is " + ifscCode);
        System.out.println("the bank city is " + city);
        accountHolder.getAccountHolderDetails();
    }
}

class AccountHolder {
    int accountNumber;
    String holderName;
    double balance;
    String accountType;
    String mobile;

    public void getAccountHolderDetails() {
        System.out.println("the accountHolder accountNumber is " + accountNumber);
        System.out.println("the accountHolder holderName is " + holderName);
        System.out.println("the accountHolder balance is " + balance);
        System.out.println("the accountHolder accountType is " + accountType);
        System.out.println("the accountHolder mobile is " + mobile);
    }
}
