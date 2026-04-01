class AdithyaBirlaGroupExecutor {
    public static void main(String[] args) {
        AdithyaBirlaGroup abg1 = new AdithyaBirlaGroup(); 
		abg1.groupId=1; 
		abg1.groupName="ABG_Cement_Elite"; 
		abg1.sector="Cement";
		abg1.headquarters="Mumbai"; 
		abg1.revenue=10500.0;
		
		
		RCB rcb1=new RCB(); 
		rcb1.teamId=1301;
		rcb1.teamName="RCB_Royal_Strikers"; 
		rcb1.captain="Aarav Sharma"; 
		rcb1.titles=1; 
	    rcb1.homeGround="Chinnaswamy Stadium"; 
		abg1.rcb=rcb1; 
		abg1.getGroupDetails();
        AdithyaBirlaGroup abg2 = new AdithyaBirlaGroup(); 
		
		abg2.groupId=2; 
	abg2.groupName="ABG_Telecom_Networks"; 
	abg2.sector="Telecom"; 
	abg2.headquarters="Bangalore";
	abg2.revenue=11000.0; 
	RCB rcb2=new RCB();
	rcb2.teamId=1302; 
	rcb2.teamName="RCB_Power_Hitters"; 
	rcb2.captain="Vivaan Reddy"; 
	rcb2.titles=2; 
	rcb2.homeGround="Wankhede  Stadium"; 
	abg2.rcb=rcb2;
	abg2.getGroupDetails();
	
        AdithyaBirlaGroup abg3 = new AdithyaBirlaGroup(); 
		
  abg3.groupId=3; 
    abg3.groupName="ABG_Fashion_Hub"; 
	abg3.sector="Fashion";
	abg3.headquarters="Kolkata"; 
	abg3.revenue=11500.0;

	RCB rcb3=new RCB();
	rcb3.teamId=1303; 
	rcb3.teamName="RCB_Knight_Riders";
	rcb3.captain="Aditya Verma"; 
	rcb3.titles=0; 
	rcb3.homeGround="Eden Gardens";
	abg3.rcb=rcb3;
	abg3.getGroupDetails();
	
        AdithyaBirlaGroup abg4 = new AdithyaBirlaGroup();
		abg4.groupId=4; 
		abg4.groupName="ABG_Finance_Solutions";
		abg4.sector="Finance";
	abg4.headquarters="Delhi"; 
	abg4.revenue=12000.0;
	RCB rcb4=new RCB(); 
	rcb4.teamId=1304;
	rcb4.teamName="RCB_Delhi_Warriors";
	rcb4.captain="Krishna Iyer"; 
	rcb4.titles=1; 
	rcb4.homeGround="Arun Jaitley Stadium"; 
	
	abg4.rcb=rcb4; 
	abg4.getGroupDetails();
	
        AdithyaBirlaGroup abg5 = new AdithyaBirlaGroup();
		abg5.groupId=5; 
		abg5.groupName="ABG_Mining_Core";
		abg5.sector="Mining"; 
		abg5.headquarters="Chennai"; 
		abg5.revenue=12500.0;
		RCB rcb5=new RCB();
		rcb5.teamId=1305; 
		rcb5.teamName="RCB_Chennai_Kings";
		rcb5.captain="Arjun Mehta";
		rcb5.titles=2; 
		rcb5.homeGround="MA Chidambaram Stadium"; 
		abg5.rcb=rcb5; 
		abg5.getGroupDetails();
		
		
     AdithyaBirlaGroup abg6 = new AdithyaBirlaGroup(); 
	 abg6.groupId=6; 
	 abg6.groupName="ABG_Cement_Pro"; 
	 abg6.sector="Cement";
	 abg6.headquarters="Hyderabad"; 
	 abg6.revenue=13000.0;
	 RCB rcb6=new RCB();
	 rcb6.teamId=1306;
	 rcb6.teamName="RCB_Hyderabad_Heroes"; 
	 rcb6.captain="Sai Kiran"; 
	 rcb6.titles=0;

	 rcb6.homeGround="Rajiv Gandhi Intl Stadium";
	 abg6.rcb=rcb6; 
	 abg6.getGroupDetails();
	 
        AdithyaBirlaGroup abg7 = new AdithyaBirlaGroup(); 
		abg7.groupId=7; 
		abg7.groupName="ABG_Cement_Pro"; 
		abg7.sector="Telecom";
		abg7.headquarters="Mohali"; 
		abg7.revenue=13500.0; 
		RCB rcb7=new RCB();
		rcb7.teamId=1307; 
		rcb7.teamName="RCB_Mumbai_Masters"; 
		rcb7.captain="Rohan Singh";
		rcb7.titles=1; 
		rcb7.homeGround="Punjab Cricket Association Stadium";
		abg7.rcb=rcb7; 
		abg7.getGroupDetails();
		
        AdithyaBirlaGroup abg8 = new AdithyaBirlaGroup();
		abg8.groupId=8;
		abg8.groupName="ABG_Fashion_Trendz";
		abg8.sector="Fashion"; 
		abg8.headquarters="Jaipur";
		abg8.revenue=14000.0;
		RCB rcb8=new RCB(); 
		rcb8.teamId=1308; 
		rcb8.teamName="RCB_Vizag_Vikings"; 
		rcb8.captain="Yash Patel"; 
		rcb8.titles=2; 
		rcb8.homeGround="Sawai Mansingh Stadium"; 
		abg8.rcb=rcb8; 
		abg8.getGroupDetails();
		
        AdithyaBirlaGroup abg9 = new AdithyaBirlaGroup(); 
		abg9.groupId=9;  
		abg9.groupName="ABG_Finance_Growth";
		abg9.sector="Finance"; 
		abg9.headquarters="Lucknow"; 
		abg9.revenue=14500.0;
		RCB rcb9=new RCB();
		rcb9.teamId=1309; 
		rcb9.teamName="RCB_Lucknow_Giants"; 
		rcb9.captain="Dev Malhotra"; 
		rcb9.titles=0;
		rcb9.homeGround="Ekana Cricket Stadium"; 
		abg9.rcb=rcb9;
		abg9.getGroupDetails();
		
        AdithyaBirlaGroup abg10 = new AdithyaBirlaGroup(); 
		abg10.groupId=10;
		abg10.groupName="ABG_Mining_Resources"; 
		abg10.sector="Mining"; 
		abg10.headquarters="Ahmedabad";
		abg10.revenue=15000.0; 
		RCB rcb10=new RCB();
		rcb10.teamId=1310;
		rcb10.teamName="RCB_Gujarat_Titans";
		rcb10.captain="Ishaan Khanna"; 
		rcb10.titles=1; 
		rcb10.homeGround="Narendra Modi Stadium";
		abg10.rcb=rcb10;
		abg10.getGroupDetails();
        AdithyaBirlaGroup abg11 = new AdithyaBirlaGroup(); 
		abg11.groupId=11; 
		abg11.groupName="ABG_Cement_Max"; 
		abg11.sector="Cement"; 
		abg11.headquarters="Thiruvananthapuram"; 
		abg11.revenue=15500.0;
		RCB rcb11=new RCB(); 
		rcb11.teamId=1311; 
		rcb11.teamName="RCB_Kerala_Blazers"; 
		rcb11.captain="Manav Nair";
		rcb11.titles=2; 
		rcb11.homeGround="Greenfield  Stadium"; 
		abg11.rcb=rcb11; 
		abg11.getGroupDetails();
		
        AdithyaBirlaGroup abg12 = new AdithyaBirlaGroup(); 
		abg12.groupId=12; 
		abg12.groupName="ABG_Fashion_Style"; 
		abg12.sector="Telecom"; 
		abg12.headquarters="Indore";
		abg12.revenue=16000.0; 
		RCB rcb12=new RCB(); 
		rcb12.teamId=1312; 
		rcb12.teamName="RCB_Indore_Chargers"; 
		rcb12.captain="Kabir Joshi"; 
		rcb12.titles=0;
		rcb12.homeGround="Holkar Stadium"; 
		abg12.rcb=rcb12; 
		abg12.getGroupDetails();
		
        AdithyaBirlaGroup abg13 = new AdithyaBirlaGroup(); 
		abg13.groupId=13; 
		abg13.groupName="ABG_Telecom_Connect"; 
		abg13.sector="Fashion";
		abg13.headquarters="Guwahati";
		abg13.revenue=16500.0;
		RCB rcb13=new RCB(); 
		rcb13.teamId=1313; 
		rcb13.teamName="RCB_Assam_Tigers"; 
		rcb13.captain="Aryan Das"; 
		rcb13.titles=1; 
		rcb13.homeGround="Barsapara Cricket Stadium";
		abg13.rcb=rcb13;

		abg13.getGroupDetails();
        AdithyaBirlaGroup abg14 = new AdithyaBirlaGroup(); 
		abg14.groupId=14; 
		abg14.groupName="ABG_Finance_Trust";
		abg14.sector="Finance"; 
		abg14.headquarters="Ranchi";
		abg14.revenue=17000.0; 
		RCB rcb14=new RCB();
		rcb14.teamId=1314; 
		rcb14.teamName="RCB_Ranchi_Raiders"; 
		rcb14.captain="Rahul Sinha";
		rcb14.titles=2; 
		rcb14.homeGround="JSCA  Stadium"; 
		abg14.rcb=rcb14; 
		abg14.getGroupDetails();
		
        AdithyaBirlaGroup abg15 = new AdithyaBirlaGroup(); 
		abg15.groupId=15; 
		abg15.groupName="ABG_Mining_Power";
		abg15.sector="Mining"; 
		abg15.headquarters="Nagpur";
		abg15.revenue=17500.0;
		RCB rcb15=new RCB(); 
		rcb15.teamId=1315; 
		rcb15.teamName="RCB_Nagpur_Ninjas";
		rcb15.captain="Neel Gupta"; 
		rcb15.titles=0;
		rcb15.homeGround="Vidarbha Cricket Association Stadium"; 
		abg15.rcb=rcb15; 
		abg15.getGroupDetails();
		
        AdithyaBirlaGroup abg16 = new AdithyaBirlaGroup(); 
		abg16.groupId=16; 
		abg16.groupName="ABG_Cement_Infra"; 
		abg16.sector="Cement"; 
		abg16.headquarters="Mumbai";
		abg16.revenue=18000.0; 
		
		RCB rcb16=new RCB(); 
		rcb16.teamId=1316; 
		rcb16.teamName="RCB_Mumbai_Masters"; 
		rcb16.captain="Harsh Vardhan"; 
		rcb16.titles=1; 
		rcb16.homeGround="Brabourne Stadium";
		abg16.rcb=rcb16; 
		abg16.getGroupDetails();
		
        AdithyaBirlaGroup abg17 = new AdithyaBirlaGroup(); 
		abg17.groupId=17; 
		abg17.groupName="ABG_Telecom_Global";
		abg17.sector="Telecom"; 
		abg17.headquarters="Navi Mumbai"; 
		abg17.revenue=18500.0; 
		RCB rcb17=new RCB(); 
		rcb17.teamId=1317;
		rcb17.teamName="RCB_Navi_Mumbai_Knights"; 
		rcb17.captain="Siddharth Rao";
		rcb17.titles=2; 
		rcb17.homeGround="DY Patil Stadium"; 
		abg17.rcb=rcb17;
		abg17.getGroupDetails();
		
        AdithyaBirlaGroup abg18 = new AdithyaBirlaGroup();
		abg18.groupId=18;
		abg18.groupName="ABG_Fashion_Design";
		abg18.sector="Fashion"; 
		abg18.headquarters="Vizag"; 
		abg18.revenue=19000.0; 
		RCB rcb18=new RCB();
		rcb18.teamId=1318; 
		
		rcb18.teamName="RCB_Vizag_Vikings";
		rcb18.captain="Kunal Shetty";
		rcb18.titles=0;
		rcb18.homeGround="Dr YS Rajasekhara Reddy Stadium"; 
		abg18.rcb=rcb18; 
		abg18.getGroupDetails();
		
        AdithyaBirlaGroup abg19 = new AdithyaBirlaGroup(); 
		abg19.groupId=19; 
		abg19.groupName="ABG_Finance_Capital";

		abg19.sector="Finance";
		abg19.headquarters="Bhubaneswar"; 
		abg19.revenue=19500.0; 
		RCB rcb19=new RCB(); 
		rcb19.teamId=1319;
		rcb19.teamName="RCB_Odisha_Orions";
		rcb19.captain="Pranav Mishra"; 
		rcb19.titles=1; 
		rcb19.homeGround="Kalinga Stadium";
		abg19.rcb=rcb19; 
		abg19.getGroupDetails();
		
        AdithyaBirlaGroup abg20 = new AdithyaBirlaGroup(); 
		abg20.groupId=20;
		abg20.groupName="ABG_Mining_Force"; 
		abg20.sector="Mining";
		abg20.headquarters="Jamshedpur";
		abg20.revenue=20000.0; 
		RCB rcb20=new RCB();
		rcb20.teamId=1320;
		rcb20.teamName="RCB_Jamshedpur_Jets"; 
		
		rcb20.captain="Tejas Kulkarni"; 
		rcb20.titles=2;
		rcb20.homeGround="Keenan Stadium"; 
		abg20.rcb=rcb20;
		abg20.getGroupDetails();
		
        AdithyaBirlaGroup abg21 = new AdithyaBirlaGroup();
		abg21.groupId=21; 
		abg21.groupName="ABG_Cement_Strong"; 
		abg21.sector="Cement";
		abg21.headquarters="Hyderabad"; 
		abg21.revenue=20500.0;
		RCB rcb21=new RCB(); 
		rcb21.teamId=1321; 
		rcb21.teamName="RCB_Deccan_Daredevils"; 
		rcb21.captain="Varun Choudhary"; 
		rcb21.titles=0; 
		rcb21.homeGround="Lal Bahadur Shastri Stadium";
		abg21.rcb=rcb21; abg21.getGroupDetails();
		
        AdithyaBirlaGroup abg22 = new AdithyaBirlaGroup();

		abg22.groupId=22;
		abg22.groupName="ABG_Telecom_Digital"; 
		abg22.sector="Telecom";
		abg22.headquarters="Kochi"; 
		abg22.revenue=21000.0; 
		RCB rcb22=new RCB(); 
		rcb22.teamId=1322;
		rcb22.teamName="RCB_Kochi_Kings"; 
	 rcb22.captain="Amit Pillai"; 
		rcb22.titles=1; 
		rcb22.homeGround="Nehru Stadium"; 
		
	abg22.rcb=rcb22; 
		abg22.getGroupDetails();
        AdithyaBirlaGroup abg23 = new AdithyaBirlaGroup(); 
		abg23.groupId=23; 
	abg23.groupName="ABG_Fashion_Luxury";
  abg23.sector="Fashion"; 
		abg23.headquarters="Chandigarh";
		abg23.revenue=21500.0;
	 RCB rcb23=new RCB();
		rcb23.teamId=1323;
		rcb23.teamName="RCB_Chandigarh_Champions"; 
	rcb23.captain="Ritik Arora"; 
		rcb23.titles=2; 
		rcb23.homeGround="Sector 16 Stadium";
		abg23.rcb=rcb23; 
		abg23.getGroupDetails();
        AdithyaBirlaGroup abg24 = new AdithyaBirlaGroup();
		abg24.groupId=24; 
		abg24.groupName="ABG_Finance_Invest"; 
		abg24.sector="Finance"; 
		abg24.headquarters="Jalandhar";
		abg24.revenue=22000.0; 
		RCB rcb24=new RCB(); 
		
		rcb24.teamId=1324; 
		rcb24.teamName="RCB_Chandigarh_Champions"; 
		rcb24.captain="Sahil Bansal"; 
		rcb24.titles=0; 
		rcb24.homeGround="Gandhi Stadium"; 
		abg24.rcb=rcb24; 
		abg24.getGroupDetails();
		
        AdithyaBirlaGroup abg25 = new AdithyaBirlaGroup(); 
		abg25.groupId=25; 
		abg25.groupName="ABG_Mining_Zone";
		abg25.sector="Mining";
		abg25.headquarters="Delhi"; 
		abg25.revenue=22500.0; 
		
		RCB rcb25=new RCB(); 
		rcb25.teamId=1325;
		rcb25.teamName="RCB_Delhi_Dominators"; 
		rcb25.captain="Nikhil Jain"; 
		rcb25.titles=1;


		rcb25.homeGround="Feroz Shah Kotla Ground"; 
		abg25.rcb=rcb25; 
		abg25.getGroupDetails();
		
        AdithyaBirlaGroup abg26 = new AdithyaBirlaGroup();
		abg26.groupId=26;
		abg26.groupName="ABG_Cement_Struct";
		abg26.sector="Cement"; 
		abg26.headquarters="Gwalior";
		abg26.revenue=23000.0; 
		RCB rcb26=new RCB();
		rcb26.teamId=1326;
		rcb26.teamName="RCB_Gwalior_Gladiators";
		rcb26.captain="Omkar Deshmukh"; 
		rcb26.titles=2;
		rcb26.homeGround="Roop Singh Stadium"; 
		abg26.rcb=rcb26; 
		
		abg26.getGroupDetails();
        AdithyaBirlaGroup abg27 = new AdithyaBirlaGroup(); 
		abg27.groupId=27; 
		abg27.groupName="ABG_Telecom_Future"; 
		abg27.sector="Telecom"; 
		abg27.headquarters="Patna";
		abg27.revenue=23500.0;

		RCB rcb27=new RCB(); 
		rcb27.teamId=1327; 
		rcb27.teamName="RCB_Patna_Panthers";
		rcb27.captain="Ankit Tiwari"; 
		rcb27.titles=0; 
		rcb27.homeGround="Moin-ul-Haq Stadium";
		abg27.rcb=rcb27; 
		abg27.getGroupDetails();
        AdithyaBirlaGroup abg28 = new AdithyaBirlaGroup(); 
		abg28.groupId=28;
		abg28.groupName="ABG_Fashion_Vogue"; 
		abg28.sector="Fashion";
		abg28.headquarters="Delhi";
		abg28.revenue=24000.0;
		RCB rcb28=new RCB();
		rcb28.teamId=1328;
		rcb28.teamName="RCB_Nehru_Warriors"; 
		rcb28.captain="Darshan Gowda"; 
		rcb28.titles=1; 
		rcb28.homeGround="Jawaharlal Nehru Stadium";
		abg28.rcb=rcb28; 
		abg28.getGroupDetails();
		
        AdithyaBirlaGroup abg29 = new AdithyaBirlaGroup(); 
		abg29.groupId=29; 
		abg29.groupName="ABG_Finance_Plus"; 
		abg29.sector="Finance";
		abg29.headquarters="Kolkata"; 
		abg29.revenue=24500.0;
		RCB rcb29=new RCB(); 
		rcb29.teamId=1329;
		rcb29.teamName="RCB_Kolkata_Knights"; 
		rcb29.captain="Puneet Saxena"; 
		rcb29.titles=2; 
		rcb29.homeGround="Salt Lake Stadium"; 
		abg29.rcb=rcb29; 
		abg29.getGroupDetails();
    }
}
