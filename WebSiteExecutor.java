class WebSiteExecutor {

    public static void main(String[] args) {

WebSite site = new WebSite();

CustomerAccount acc1 = new CustomerAccount();
acc1.accountId = 1;
acc1.name = "Deepika";
acc1.email = "deepika@gmail.com";
acc1.password = "pass123";

boolean added = site.createAccount(acc1);
System.out.println("Account Added: " + added);
		
CustomerAccount acc2 = new CustomerAccount();
acc2.accountId = 2;
acc2.name = "Rahul";
acc2.email = "rahul@gmail.com";
acc2.password = "pass234";
System.out.println(site.createAccount(acc2));

CustomerAccount acc3 = new CustomerAccount();
acc3.accountId = 3;
acc3.name = "Anjali";
acc3.email = "anjali@gmail.com";
acc3.password = "pass345";
System.out.println(site.createAccount(acc3));

CustomerAccount acc4 = new CustomerAccount();
acc4.accountId = 4;
acc4.name = "Kiran";
acc4.email = "kiran@gmail.com";
acc4.password = "pass456";
System.out.println(site.createAccount(acc4));

CustomerAccount acc5 = new CustomerAccount();
acc5.accountId = 5;
acc5.name = "Sneha";
acc5.email = "sneha@gmail.com";
acc5.password = "pass567";
System.out.println(site.createAccount(acc5));

CustomerAccount acc6 = new CustomerAccount();
acc6.accountId = 6;
acc6.name = "Arjun";
acc6.email = "arjun@gmail.com";
acc6.password = "pass678";
System.out.println(site.createAccount(acc6));

CustomerAccount acc7 = new CustomerAccount();
acc7.accountId = 7;
acc7.name = "Pooja";
acc7.email = "pooja@gmail.com";
acc7.password = "pass789";
System.out.println(site.createAccount(acc7));

CustomerAccount acc8 = new CustomerAccount();
acc8.accountId = 8;
acc8.name = "Ravi";
acc8.email = "ravi@gmail.com";
acc8.password = "pass890";
System.out.println(site.createAccount(acc8));

CustomerAccount acc9 = new CustomerAccount();
acc9.accountId = 9;
acc9.name = "Meena";
acc9.email = "meena@gmail.com";
acc9.password = "pass901";
System.out.println(site.createAccount(acc9));

CustomerAccount acc10 = new CustomerAccount();
acc10.accountId = 10;
acc10.name = "Vikram";
acc10.email = "vikram@gmail.com";
acc10.password = "pass012";
System.out.println(site.createAccount(acc10));

CustomerAccount acc11 = new CustomerAccount();
acc11.accountId = 11;
acc11.name = "Divya";
acc11.email = "divya@gmail.com";
acc11.password = "pass111";
System.out.println(site.createAccount(acc11));

CustomerAccount acc12 = new CustomerAccount();
acc12.accountId = 12;
acc12.name = "Manoj";
acc12.email = "manoj@gmail.com";
acc12.password = "pass222";
System.out.println(site.createAccount(acc12));

CustomerAccount acc13 = new CustomerAccount();
acc13.accountId = 13;
acc13.name = "Kavya";
acc13.email = "kavya@gmail.com";
acc13.password = "pass333";
System.out.println(site.createAccount(acc13));

CustomerAccount acc14 = new CustomerAccount();
acc14.accountId = 14;
acc14.name = "Suresh";
acc14.email = "suresh@gmail.com";
acc14.password = "pass444";
System.out.println(site.createAccount(acc14));

CustomerAccount acc15 = new CustomerAccount();
acc15.accountId = 15;
acc15.name = "Lakshmi";
acc15.email = "lakshmi@gmail.com";
acc15.password = "pass555";
System.out.println(site.createAccount(acc15));

        site.getAccounts();
    }
}