class BankExecutor {

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();
        b1.accountId = 1;
        b1.accountHolderName = "Deepika";
        b1.balance = 50000;

        BankAccount b2 = new BankAccount();
        b2.accountId = 2;
        b2.accountHolderName = "Rahul";
        b2.balance = 30000;

        BankAccount b3 = new BankAccount();
        b3.accountId = 3;
        b3.accountHolderName = "Sneha";
        b3.balance = 45000;

        BankAccount b4 = new BankAccount();
        b4.accountId = 4;
        b4.accountHolderName = "Kiran";
        b4.balance = 60000;

        BankAccount b5 = new BankAccount();
        b5.accountId = 5;
        b5.accountHolderName = "Anjali";
        b5.balance = 25000;

        BankAccount b6 = new BankAccount();
        b6.accountId = 6;
        b6.accountHolderName = "Vikram";
        b6.balance = 70000;

        BankAccount b7 = new BankAccount();
        b7.accountId = 7;
        b7.accountHolderName = "Pooja";
        b7.balance = 35000;

        BankAccount b8 = new BankAccount();
        b8.accountId = 8;
        b8.accountHolderName = "Arjun";
        b8.balance = 80000;

        BankAccount b9 = new BankAccount();
        b9.accountId = 9;
        b9.accountHolderName = "Meena";
        b9.balance = 27000;

        BankAccount b10 = new BankAccount();
        b10.accountId = 10;
        b10.accountHolderName = "Ravi";
        b10.balance = 40000;

        BankAccount b11 = new BankAccount();
        b11.accountId = 11;
        b11.accountHolderName = "Kavya";
        b11.balance = 52000;

        BankAccount b12 = new BankAccount();
        b12.accountId = 12;
        b12.accountHolderName = "Suresh";
        b12.balance = 31000;

        BankAccount b13 = new BankAccount();
        b13.accountId = 13;
        b13.accountHolderName = "Divya";
        b13.balance = 48000;

        BankAccount b14 = new BankAccount();
        b14.accountId = 14;
        b14.accountHolderName = "Manoj";
        b14.balance = 65000;

        BankAccount b15 = new BankAccount();
        b15.accountId = 15;
        b15.accountHolderName = "Nisha";
        b15.balance = 29000;


        BankAccount accounts[] = new BankAccount[15];

        accounts[0] = b1;
        accounts[1] = b2;
        accounts[2] = b3;
        accounts[3] = b4;
        accounts[4] = b5;
        accounts[5] = b6;
        accounts[6] = b7;
        accounts[7] = b8;
        accounts[8] = b9;
        accounts[9] = b10;
        accounts[10] = b11;
        accounts[11] = b12;
        accounts[12] = b13;
        accounts[13] = b14;
        accounts[14] = b15;

        for (BankAccount account : accounts) {
            System.out.println("Account ID: " + account.accountId);
            System.out.println("Account Holder: " + account.accountHolderName);
            System.out.println("Balance: " + account.balance);
          
        }
    }
}


