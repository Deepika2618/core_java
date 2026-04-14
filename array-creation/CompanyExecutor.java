class CompanyExecutor {

    public static void main(String[] args) {

        Company c1 = new Company();
        c1.companyId = 1;
        c1.companyName = "Tata Consultancy Services";

        Company c2 = new Company();
        c2.companyId = 2;
        c2.companyName = "Infosys";

        Company c3 = new Company();
        c3.companyId = 3;
        c3.companyName = "Wipro";

        Company c4 = new Company();
        c4.companyId = 4;
        c4.companyName = "HCL Technologies";

        Company c5 = new Company();
        c5.companyId = 5;
        c5.companyName = "Tech Mahindra";

        Company c6 = new Company();
        c6.companyId = 6;
        c6.companyName = "Reliance Industries";

        Company c7 = new Company();
        c7.companyId = 7;
        c7.companyName = "Adani Group";

        Company c8 = new Company();
        c8.companyId = 8;
        c8.companyName = "Flipkart";

        Company c9 = new Company();
        c9.companyId = 9;
        c9.companyName = "Amazon";

        Company c10 = new Company();
        c10.companyId = 10;
        c10.companyName = "Google";

        Company c11 = new Company();
        c11.companyId = 11;
        c11.companyName = "Microsoft";

        Company c12 = new Company();
        c12.companyId = 12;
        c12.companyName = "Apple";

        Company c13 = new Company();
        c13.companyId = 13;
        c13.companyName = "Accenture";

        Company c14 = new Company();
        c14.companyId = 14;
        c14.companyName = "Cognizant";

        Company c15 = new Company();
        c15.companyId = 15;
        c15.companyName = "Capgemini";


        Company companies[] = new Company[15];

        companies[0] = c1;
        companies[1] = c2;
        companies[2] = c3;
        companies[3] = c4;
        companies[4] = c5;
        companies[5] = c6;
        companies[6] = c7;
        companies[7] = c8;
        companies[8] = c9;
        companies[9] = c10;
        companies[10] = c11;
        companies[11] = c12;
        companies[12] = c13;
        companies[13] = c14;
        companies[14] = c15;


        for (Company company : companies) {
            System.out.println("Company ID: " + company.companyId);
            System.out.println("Company Name: " + company.companyName);
           
        }
    }
}
