class WebSite {

    CustomerAccount accounts []= new CustomerAccount[15];
    int index;

    public boolean createAccount(CustomerAccount account) {

        boolean isAccountAdded = false;

        boolean isIdValid = false;
        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;

        if (account.accountId > 0) {
            isIdValid = true;
        } else System.out.println(account.accountId + " is invalid");

        if (account.name != null && !account.name.isEmpty()) {
            isNameValid = true;
        } else System.out.println(account.name + " is invalid");

        if (account.email != null && account.email.contains("@")) {
            isEmailValid = true;
        } else System.out.println(account.email + " is invalid");

        if (account.password != null && !account.password.isEmpty()) {
            isPasswordValid = true;
        } else System.out.println(account.password + " is invalid");

        if (isIdValid && isNameValid && isEmailValid && isPasswordValid) {
            accounts[index++] = account;
            isAccountAdded = true;
        }

        return isAccountAdded;
    }

    void getAccounts() {
        System.out.println("Customer Accounts are:");

        for (CustomerAccount account : accounts) {
            
                System.out.println("Account Id: " + account.accountId);
                System.out.println("Name: " + account.name);
                System.out.println("Email: " + account.email);
                System.out.println("Password: " + account.password);
                System.out.println("----------------------");
        
        }
    }
}