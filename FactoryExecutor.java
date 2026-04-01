class FactoryExecutor {
    public static void main(String[] args) {
      
Factory fac1 = new Factory();
fac1.factoryId = 1;
fac1.factoryName = "Alpha_Textiles";
fac1.industry = "Textile";
fac1.location = "jayanager";
fac1.workers = 60;

Machine mc1 = new Machine();
mc1.machineId = 1101;
mc1.machineName = "AutoLoom_X1";
mc1.machineType = "Semi-Automated";
mc1.powerConsumption = 12;
mc1.status = "Running";

fac1.machine = mc1;
fac1.getFactoryDetails();


Factory fac2 = new Factory();
fac2.factoryId = 2;
fac2.factoryName = "prime fabrics";
fac2.industry = "Auto";
fac2.location = "Peenya";
fac2.workers = 70;

Machine mc2 = new Machine();
mc2.machineId = 1102;
mc2.machineName = "WeaveMaster_2000";
mc2.machineType = "Automated";
mc2.powerConsumption = 14;
mc2.status = "Running";

fac2.machine = mc2;
fac2.getFactoryDetails();


Factory fac3 = new Factory();
fac3.factoryId = 3;
fac3.factoryName = "elite weaves";
fac3.industry = "Chemical";
fac3.location = "Bommasandara";
fac3.workers = 80;

Machine mc3 = new Machine();
mc3.machineId = 1103;
mc3.machineName = "FiberTech_Pro";
mc3.machineType = "Semi-Automated";
mc3.powerConsumption = 16;
mc3.status = "Running";

fac3.machine = mc3;
fac3.getFactoryDetails();


Factory fac4 = new Factory();
fac4.factoryId = 4;
fac4.factoryName = "urban textalie";
fac4.industry = "Electronics";
fac4.location = "hosur road";
fac4.workers = 90;

Machine mc4 = new Machine();
mc4.machineId = 1104;
mc4.machineName = "LoomCraft_A1";
mc4.machineType = "Automated";
mc4.powerConsumption = 18;
mc4.status = "Running";

fac4.machine = mc4;
fac4.getFactoryDetails();


Factory fac5 = new Factory();
fac5.factoryId = 5;
fac5.factoryName = "golden looms";
fac5.industry = "Food";
fac5.location = "whitefeild";
fac5.workers = 100;

Machine mc5 = new Machine();
mc5.machineId = 1105;
mc5.machineName = "TextileBot_ZX";
mc5.machineType = "Semi-Automated";
mc5.powerConsumption = 20;
mc5.status = "Under Maintenance";

fac5.machine = mc5;
fac5.getFactoryDetails();


Factory fac6 = new Factory();
fac6.factoryId = 6;
fac6.factoryName = "Royal fiber";
fac6.industry = "Textile";
fac6.location = "rajajinager";
fac6.workers = 110;

Machine mc6 = new Machine();
mc6.machineId = 1106;
mc6.machineName = "WeaveX_Plus";
mc6.machineType = "Automated";
mc6.powerConsumption = 22;
mc6.status = "Running";

fac6.machine = mc6;
fac6.getFactoryDetails();


Factory fac7 = new Factory();
fac7.factoryId = 7;
fac7.factoryName = "Prime fabrics";
fac7.industry = "Auto";
fac7.location = "electronic city";
fac7.workers = 120;

Machine mc7 = new Machine();
mc7.machineId = 1107;
mc7.machineName = "ClothMaker_Elite";
mc7.machineType = "Semi-Automated";
mc7.powerConsumption = 24;
mc7.status = "Running";

fac7.machine = mc7;
fac7.getFactoryDetails();


Factory fac8 = new Factory();
fac8.factoryId = 8;
fac8.factoryName = "nexteen";
fac8.industry = "Chemical";
fac8.location = "bidadi";
fac8.workers = 130;

Machine mc8 = new Machine();
mc8.machineId = 1108;
mc8.machineName = "SpinPro_360";
mc8.machineType = "Automated";
mc8.powerConsumption = 26;
mc8.status = "Running";

fac8.machine = mc8;
fac8.getFactoryDetails();


Factory fac9 = new Factory();
fac9.factoryId = 9;
fac9.factoryName = "superior cloth mills";
fac9.industry = "Electronics";
fac9.location = "nelamangala";
fac9.workers = 140;

Machine mc9 = new Machine();
mc9.machineId = 1109;
mc9.machineName = "Fabricator_Max";
mc9.machineType = "Semi-Automated";
mc9.powerConsumption = 28;
mc9.status = "Running";

fac9.machine = mc9;
fac9.getFactoryDetails();


Factory fac10 = new Factory();
fac10.factoryId = 10;
fac10.factoryName = "Dynamics looms";
fac10.industry = "Food";
fac10.location = "=Doddaballapuara";
fac10.workers = 150;

Machine mc10 = new Machine();
mc10.machineId = 1110;
mc10.machineName = "ThreadGen_X";
mc10.machineType = "Automated";
mc10.powerConsumption = 30;
mc10.status = "Under Maintenance";

fac10.machine = mc10;
fac10.getFactoryDetails();


Factory fac11 = new Factory();
fac11.factoryId = 11;
fac11.factoryName = "Percision fabrics";
fac11.industry = "Textile";
fac11.location = "Kumbalagodu";
fac11.workers = 160;

Machine mc11 = new Machine();
mc11.machineId = 1111;
mc11.machineName = "AutoWeave_Smart";
mc11.machineType = "Semi-Automated";
mc11.powerConsumption = 32;
mc11.status = "Running";

fac11.machine = mc11;
fac11.getFactoryDetails();


Factory fac12 = new Factory();
fac12.factoryId = 12;
fac12.factoryName = "Infinity weaves";
fac12.industry = "Auto";
fac12.location = "KR puram";
fac12.workers = 170;

Machine mc12 = new Machine();
mc12.machineId = 1112;
mc12.machineName = "FiberFlow_Pro";
mc12.machineType = "Automated";
mc12.powerConsumption = 34;
mc12.status = "Running";

fac12.machine = mc12;
fac12.getFactoryDetails();


Factory fac13 = new Factory();
fac13.factoryId = 13;
fac13.factoryName = "classic textile works";
fac13.industry = "Chemical";
fac13.location = "Hoskote";
fac13.workers = 180;

Machine mc13 = new Machine();
mc13.machineId = 1113;
mc13.machineName = "LoomXpress_500";
mc13.machineType = "Semi-Automated";
mc13.powerConsumption = 36;
mc13.status = "Running";

fac13.machine = mc13;
fac13.getFactoryDetails();


Factory fac14 = new Factory();
fac14.factoryId = 14;
fac14.factoryName = "proweave industeris ";
fac14.industry = "Electronics";
fac14.location = "tumkur";
fac14.workers = 190;

Machine mc14 = new Machine();
mc14.machineId = 1114;
mc14.machineName = "TextileCore_Elite";
mc14.machineType = "Automated";
mc14.powerConsumption = 38;
mc14.status = "Running";

fac14.machine = mc14;
fac14.getFactoryDetails();



Factory fac15 = new Factory();
fac15.factoryId = 15;
fac15.factoryName = "global textaile crop";
fac15.industry = "Food";
fac15.location = "jignai";
fac15.workers = 200;

Machine mc15 = new Machine();
mc15.machineId = 1115;
mc15.machineName = "WeaveTech_Ultra";
mc15.machineType = "Semi-Automated";
mc15.powerConsumption = 40;
mc15.status = "Under Maintenance";

fac15.machine = mc15;
fac15.getFactoryDetails();



Factory fac16 = new Factory();
fac16.factoryId = 16;
fac16.factoryName = "viszion fabrics";
fac16.industry = "Textile";
fac16.location = "anekal";
fac16.workers = 210;

Machine mc16 = new Machine();
mc16.machineId = 1116;
mc16.machineName = "SpinMaster_Pro";
mc16.machineType = "Automated";
mc16.powerConsumption = 42;
mc16.status = "Running";

fac16.machine = mc16;
fac16.getFactoryDetails();



Factory fac17 = new Factory();
fac17.factoryId = 17;
fac17.factoryName = "eco weave solution";
fac17.industry = "Auto";
fac17.location = "devamnahalli";
fac17.workers = 220;

Machine mc17 = new Machine();
mc17.machineId = 1117;
mc17.machineName = "FabricX_Auto";
mc17.machineType = "Semi-Automated";
mc17.powerConsumption = 44;
mc17.status = "Running";

fac17.machine = mc17;
fac17.getFactoryDetails();


Factory fac18 = new Factory();
fac18.factoryId = 18;
fac18.factoryName = "heritage textails";
fac18.industry = "Chemical";
fac18.location = "kanakapura";
fac18.workers = 230;

Machine mc18 = new Machine();
mc18.machineId = 1118;
mc18.machineName = "ThreadPro_Max";
mc18.machineType = "Automated";
mc18.powerConsumption = 46;
mc18.status = "Running";

fac18.machine = mc18;
fac18.getFactoryDetails();


Factory fac19 = new Factory();
fac19.factoryId = 19;
fac19.factoryName = "future fiber unit";
fac19.industry = "Electronics";
fac19.location = "sarjpura";
fac19.workers = 240;

Machine mc19 = new Machine();
mc19.machineId = 1119;
mc19.machineName = "ClothGen_Advanced";
mc19.machineType = "Semi-Automated";
mc19.powerConsumption = 48;
mc19.status = "Running";

fac19.machine = mc19;
fac19.getFactoryDetails();


Factory fac20 = new Factory();
fac20.factoryId = 20;
fac20.factoryName = "crystal cloth mills";
fac20.industry = "Food";
fac20.location = "Magadi";
fac20.workers = 250;

Machine mc20 = new Machine();
mc20.machineId = 1120;
mc20.machineName = "AutoFiber_X";
mc20.machineType = "Automated";
mc20.powerConsumption = 50;
mc20.status = "Under Maintenance";

fac20.machine = mc20;
fac20.getFactoryDetails();


Factory fac21 = new Factory();
fac21.factoryId = 21;
fac21.factoryName = "smart textails plant";
fac21.industry = "Textile";
fac21.location = "Bannergatta";
fac21.workers = 260;

Machine mc21 = new Machine();
mc21.machineId = 1121;
mc21.machineName = "WeaveBot_900";
mc21.machineType = "Semi-Automated";
mc21.powerConsumption = 52;
mc21.status = "Running";

fac21.machine = mc21;
fac21.getFactoryDetails();


Factory fac22 = new Factory();
fac22.factoryId = 22;
fac22.factoryName = "mega weaves";
fac22.industry = "Auto";
fac22.location = "Hebbal zone";
fac22.workers = 270;

Machine mc22 = new Machine();
mc22.machineId = 1122;
mc22.machineName = "LoomPro_Advanced";
mc22.machineType = "Automated";
mc22.powerConsumption = 54;
mc22.status = "Running";

fac22.machine = mc22;
fac22.getFactoryDetails();


Factory fac23 = new Factory();
fac23.factoryId = 23;
fac23.factoryName = "ultra fabric solution";
fac23.industry = "Chemical";
fac23.location = "Kengeri area";
fac23.workers = 280;

Machine mc23 = new Machine();
mc23.machineId = 1123;
mc23.machineName = "FabricMaster_XL";
mc23.machineType = "Semi-Automated";
mc23.powerConsumption = 56;
mc23.status = "Running";

fac23.machine = mc23;
fac23.getFactoryDetails();


Factory fac24 = new Factory();
fac24.factoryId = 24;
fac24.factoryName = "platinum textalies";
fac24.industry = "Electronics";
fac24.location = "Mysore road";
fac24.workers = 290;

Machine mc24 = new Machine();
mc24.machineId = 1124;
mc24.machineName = "TextileDrive_Pro";
mc24.machineType = "Automated";
mc24.powerConsumption = 58;
mc24.status = "Running";

fac24.machine = mc24;
fac24.getFactoryDetails();


Factory fac25 = new Factory();
fac25.factoryId = 25;
fac25.factoryName = "apex fabric industries";
fac25.industry = "Food";
fac25.location = "BTM layout";
fac25.workers = 300;

Machine mc25 = new Machine();
mc25.machineId = 1125;
mc25.machineName = "FiberAuto_Elite";
mc25.machineType = "Semi-Automated";
mc25.powerConsumption = 60;
mc25.status = "Under Maintenance";

fac25.machine = mc25;
fac25.getFactoryDetails();


Factory fac26 = new Factory();
fac26.factoryId = 26;
fac26.factoryName = "rapid weave";
fac26.industry = "Textile";
fac26.location = "hsr industrial layout";
fac26.workers = 310;

Machine mc26 = new Machine();
mc26.machineId = 1126;
mc26.machineName = "SpinX_Pro";
mc26.machineType = "Automated";
mc26.powerConsumption = 62;
mc26.status = "Running";

fac26.machine = mc26;
fac26.getFactoryDetails();


Factory fac27 = new Factory();
fac27.factoryId = 27;
fac27.factoryName = "bright fiber";
fac27.industry = "Auto";
fac27.location = "marathahalli zone";
fac27.workers = 320;

Machine mc27 = new Machine();
mc27.machineId = 1127;
mc27.machineName = "ThreadMaster_360";
mc27.machineType = "Semi-Automated";
mc27.powerConsumption = 64;
mc27.status = "Running";

fac27.machine = mc27;
fac27.getFactoryDetails();


Factory fac28 = new Factory();
fac28.factoryId = 28;
fac28.factoryName = "fusion textailes";
fac28.industry = "Chemical";
fac28.location = "bellandur area";
fac28.workers = 330;

Machine mc28 = new Machine();
mc28.machineId = 1128;
mc28.machineName = "ClothBot_Ultra";
mc28.machineType = "Automated";
mc28.powerConsumption = 66;
mc28.status = "Running";

fac28.machine = mc28;
fac28.getFactoryDetails();


Factory fac29 = new Factory();
fac29.factoryId = 29;
fac29.factoryName = "WeaveCore_Max";
fac29.industry = "Electronics";
fac29.location = "rajajinagar zone";
fac29.workers = 340;

Machine mc29 = new Machine();
mc29.machineId = 1129;
mc29.machineName = "titan fabrics";
mc29.machineType = "Semi-Automated";
mc29.powerConsumption = 68;
mc29.status = "Running";

fac29.machine = mc29;
fac29.getFactoryDetails();
	}
}