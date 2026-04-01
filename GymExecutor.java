class GymExecutor {
    public static void main(String[] args) {

      Gym gym1 = new Gym();
       gym1.gymId = 1;
       gym1.gymName = "FitZone Elite";
        gym1.location = "BTM Layout";
        gym1.timing = "6AM-10PM";
        gym1.membershipFee = 1100.0;

        Trainer tr1 = new Trainer();
        tr1.trainerId = 501;
        tr1.trainerName = "Aarav Sharma";
        tr1.specialization = "Cardio";
        tr1.experience = 2;
        tr1.salary = 21000.0;

        gym1.trainer = tr1;
        gym1.getGymDetails();


        Gym gym2 = new Gym();
        gym2.gymId = 2;
        gym2.gymName = "PowerHouse Gym";
        gym2.location = "Whitefield";
        gym2.timing = "6AM-10PM";
        gym2.membershipFee = 1200.0;

        Trainer tr2 = new Trainer();
        tr2.trainerId = 502;
        tr2.trainerName = "Vivaan Reddy";
        tr2.specialization = "Strength";
        tr2.experience = 3;
        tr2.salary = 22000.0;

        gym2.trainer = tr2;
        gym2.getGymDetails();


        Gym gym3 = new Gym();
        gym3.gymId = 3;
        gym3.gymName = "FlexFit Studio";
        gym3.location = "Indiranagar";
        gym3.timing = "6AM-10PM";
        gym3.membershipFee = 1300.0;

        Trainer tr3 = new Trainer();
        tr3.trainerId = 503;
        tr3.trainerName = "Aditya Verma";
        tr3.specialization = "Yoga";
        tr3.experience = 4;
        tr3.salary = 23000.0;

        gym3.trainer = tr3;
        gym3.getGymDetails();


        Gym gym4 = new Gym();
        gym4.gymId = 4;
        gym4.gymName = "Iron Temple";
        gym4.location = "Jayanagar";
        gym4.timing = "6AM-10PM";
        gym4.membershipFee = 1400.0;

        Trainer tr4 = new Trainer();
        tr4.trainerId = 504;
        tr4.trainerName = "Krishna Iyer";
        tr4.specialization = "Crossfit";
        tr4.experience = 5;
        tr4.salary = 24000.0;

        gym4.trainer = tr4;
        gym4.getGymDetails();


        Gym gym5 = new Gym();
        gym5.gymId = 5;
        gym5.gymName = "Muscle Factory";
        gym5.location = "Yelahanka";
        gym5.timing = "6AM-10PM";
        gym5.membershipFee = 1500.0;

        Trainer tr5 = new Trainer();
        tr5.trainerId = 505;
        tr5.trainerName = "Arjun Mehta";
        tr5.specialization = "Zumba";
        tr5.experience = 6;
        tr5.salary = 25000.0;

        gym5.trainer = tr5;
        gym5.getGymDetails();
		
	        Gym gym6 = new Gym();
        gym6.gymId = 6;
        gym6.gymName = "Core Fitness Club";
        gym6.location = "Electronic City";
        gym6.timing = "6AM-10PM";
        gym6.membershipFee = 1600.0;

        Trainer tr6 = new Trainer();
        tr6.trainerId = 506;
        tr6.trainerName = "Sai Kiran";
        tr6.specialization = "Cardio";
        tr6.experience = 7;
        tr6.salary = 26000.0;

        gym6.trainer = tr6;
        gym6.getGymDetails();


        Gym gym7 = new Gym();
        gym7.gymId = 7;
        gym7.gymName = "Beast Mode Gym";
        gym7.location = "Marathahalli";
        gym7.timing = "6AM-10PM";
        gym7.membershipFee = 1700.0;

        Trainer tr7 = new Trainer();
        tr7.trainerId = 507;
        tr7.trainerName = "Rohan Singh";
        tr7.specialization = "Strength";
        tr7.experience = 8;
        tr7.salary = 27000.0;

        gym7.trainer = tr7;
        gym7.getGymDetails();


        Gym gym8 = new Gym();
        gym8.gymId = 8;
        gym8.gymName = "Zen Yoga Studio";
        gym8.location = "HSR Layout";
        gym8.timing = "6AM-10PM";
        gym8.membershipFee = 1800.0;

        Trainer tr8 = new Trainer();
        tr8.trainerId = 508;
        tr8.trainerName = "Yash Patel";
        tr8.specialization = "Yoga";
        tr8.experience = 9;
        tr8.salary = 28000.0;

        gym8.trainer = tr8;
        gym8.getGymDetails();


        Gym gym9 = new Gym();
        gym9.gymId = 9;
        gym9.gymName = "CrossFit Arena";
        gym9.location = "Rajajinagar";
        gym9.timing = "6AM-10PM";
        gym9.membershipFee = 1900.0;

        Trainer tr9 = new Trainer();
        tr9.trainerId = 509;
        tr9.trainerName = "Dev Malhotra";
        tr9.specialization = "Crossfit";
        tr9.experience = 10;
        tr9.salary = 29000.0;

        gym9.trainer = tr9;
        gym9.getGymDetails();


        Gym gym10 = new Gym();
        gym10.gymId = 10;
        gym10.gymName = "DanceFit Studio";
         gym10.location = "Malleshwaram";
        gym10.timing = "6AM-10PM";
        gym10.membershipFee = 2000.0;

        Trainer tr10 = new Trainer();
        tr10.trainerId = 510;
        tr10.trainerName = "Ishaan Khanna";
        tr10.specialization = "Zumba";
        tr10.experience = 11;
        tr10.salary = 30000.0;

        gym10.trainer = tr10;
        gym10.getGymDetails();


       Gym gym11 = new Gym();
        gym11.gymId = 11;
        gym11.gymName = "Cardio Burn Gym";
        gym11.location = "Banashankari";
        gym11.timing = "6AM-10PM";
        gym11.membershipFee = 2100.0;

        Trainer tr11 = new Trainer();
        tr11.trainerId = 511;
        tr11.trainerName = "Manav Nair";
         tr11.specialization = "Cardio";
        tr11.experience = 12;
        tr11.salary = 31000.0;

        gym11.trainer = tr11;
        gym11.getGymDetails();


        Gym gym12 = new Gym();
        gym12.gymId = 12;
        gym12.gymName = "Strength Hub";
         gym12.location = "KR Puram";
        gym12.timing = "6AM-10PM";
        gym12.membershipFee = 2200.0;

        Trainer tr12 = new Trainer();
        tr12.trainerId = 512;
        tr12.trainerName = "Aryan Das";
         tr12.specialization = "Strength";
        tr12.experience = 13;
        tr12.salary = 32000.0;

        gym12.trainer = tr12;
        gym12.getGymDetails();


        Gym gym13 = new Gym();
        gym13.gymId = 13;
        gym13.gymName = "Yoga Bliss Center";
         gym13.location = "Hebbal";
        gym13.timing = "6AM-10PM";
        gym13.membershipFee = 2300.0;

        Trainer tr13 = new Trainer();
        tr13.trainerId = 513;
        tr13.trainerName = "Kabir Joshi";
        tr13.specialization = "Yoga";
        tr13.experience = 14;
        tr13.salary = 33000.0;

        gym13.trainer = tr13;
        gym13.getGymDetails();


        Gym gym14 = new Gym();
        gym14.gymId = 14;
         gym14.gymName = "Iron Warriors";
        gym14.location = "Kengeri";
       gym14.timing = "6AM-10PM";
        gym14.membershipFee = 2400.0;

        Trainer tr14 = new Trainer();
        tr14.trainerId = 514;
        tr14.trainerName = "Rahul Sinha";
        tr14.specialization = "Crossfit";
        tr14.experience = 15;
        tr14.salary = 34000.0;

        gym14.trainer = tr14;
        gym14.getGymDetails();


        Gym gym15 = new Gym();
       gym15.gymId = 15;
        gym15.gymName = "Zumba Dance Club";
        gym15.location = "Magadi Road";
        gym15.timing = "6AM-10PM";
        gym15.membershipFee = 2500.0;

        Trainer tr15 = new Trainer();
         tr15.trainerId = 515;
        tr15.trainerName = "Neel Gupta";
        tr15.specialization = "Zumba";
        tr15.experience = 1;
        tr15.salary = 35000.0;

        gym15.trainer = tr15;
        gym15.getGymDetails();
		
        Gym gym16 = new Gym();
        gym16.gymId = 16;
         gym16.gymName = "FitLife Studio";
        gym16.location = "Koramangala";
         gym16.timing = "6AM-10PM";
        gym16.membershipFee = 2600.0;

        Trainer tr16 = new Trainer();
        tr16.trainerId = 516;
        tr16.trainerName = "Harsh Vardhan";
        tr16.specialization = "Cardio";
        tr16.experience = 2;
        tr16.salary = 36000.0;

        gym16.trainer = tr16;
        gym16.getGymDetails();


        Gym gym17 = new Gym();
        gym17.gymId = 17;
        gym17.gymName = "Power Pulse Gym";
        gym17.location = "Bellandur";
        gym17.timing = "6AM-10PM";
        gym17.membershipFee = 2700.0;

        Trainer tr17 = new Trainer();
        tr17.trainerId = 517;
        tr17.trainerName = "Siddharth Rao";
        tr17.specialization = "Strength";
        tr17.experience = 3;
        tr17.salary = 37000.0;

        gym17.trainer = tr17;
        gym17.getGymDetails();
 
        Gym gym18 = new Gym();
        gym18.gymId = 18;
        gym18.gymName = "Yoga Harmony";
       gym18.location = "Sarjapur Road";
        gym18.timing = "6AM-10PM";
        gym18.membershipFee = 2800.0;

        Trainer tr18 = new Trainer();
        tr18.trainerId = 518;
        tr18.trainerName = "Kunal Shetty";
        tr18.specialization = "Yoga";
        tr18.experience = 4;
        tr18.salary = 38000.0;

        gym18.trainer = tr18;
        gym18.getGymDetails();


        Gym gym19 = new Gym();
        gym19.gymId = 19;
        gym19.gymName = "CrossFit Kings";
         gym19.location = "Ulsoor";
        gym19.timing = "6AM-10PM";
         gym19.membershipFee = 2900.0;

        Trainer tr19 = new Trainer();
        tr19.trainerId = 519;
        tr19.trainerName = "Pranav Mishra";
        tr19.specialization = "Crossfit";
        tr19.experience = 5;
        tr19.salary = 39000.0;

        gym19.trainer = tr19;
        gym19.getGymDetails();


        Gym gym20 = new Gym();
         gym20.gymName = "Dance Fitness Zone";
        gym20.location = "Basavanagudi";
        gym20.timing = "6AM-10PM";
        gym20.membershipFee = 3000.0;

       Trainer tr20 = new Trainer();
        tr20.trainerId = 520;
        tr20.trainerName = "Tejas Kulkarni";
        tr20.specialization = "Zumba";
       tr20.experience = 6;
        tr20.salary = 40000.0;

        gym20.trainer = tr20;
        gym20.getGymDetails();


        Gym gym21 = new Gym();
        gym21.gymId = 21;
        gym21.gymName = "Cardio Pro Gym";
        gym21.location = "RT Nagar";
        gym21.timing = "6AM-10PM";
        gym21.membershipFee = 3100.0;

        Trainer tr21 = new Trainer();
        tr21.trainerId = 521;
        tr21.trainerName = "Varun Choudhary";
        tr21.specialization = "Cardio";
        tr21.experience = 7;
        tr21.salary = 41000.0;

        gym21.trainer = tr21;
        gym21.getGymDetails();


       Gym gym22 = new Gym();
       gym22.gymId = 22;
        gym22.gymName = "Strength Factory";
        gym22.location = "Domlur";
          gym22.timing = "6AM-10PM";
        gym22.membershipFee = 3200.0;

        Trainer tr22 = new Trainer();
        tr22.trainerId = 522;
        tr22.trainerName = "Amit Pillai";
        tr22.specialization = "Strength";
        tr22.experience = 8;
        tr22.salary = 42000.0;

        gym22.trainer = tr22;
        gym22.getGymDetails();


        Gym gym23 = new Gym();
        gym23.gymId = 23;
        gym23.gymName = "Yoga Soul Studio";
        gym23.location = "Nagawara";
        gym23.timing = "6AM-10PM";
        gym23.membershipFee = 3300.0;

        Trainer tr23 = new Trainer();
       tr23.trainerId = 523;
        tr23.trainerName = "Ritik Arora";
        tr23.specialization = "Yoga";
        tr23.experience = 9;
        tr23.salary = 43000.0;

        gym23.trainer = tr23;
        gym23.getGymDetails();


        Gym gym24 = new Gym();
        gym24.gymId = 24;
        gym24.gymName = "CrossFit Titans";
        gym24.location = "Peenya";
        gym24.timing = "6AM-10PM";
        gym24.membershipFee = 3400.0;

        Trainer tr24 = new Trainer();
        tr24.trainerId = 524;
        tr24.trainerName = "Sahil Bansal";
        tr24.specialization = "Crossfit";
        tr24.experience = 10;
        tr24.salary = 44000.0;

        gym24.trainer = tr24;
        gym24.getGymDetails();

       Gym gym25 = new Gym();
        gym25.gymId = 25;
        gym25.gymName = "Zumba Vibes";
        gym25.location = "Yeshwanthpur";
        gym25.timing = "6AM-10PM";
        gym25.membershipFee = 3500.0;

        Trainer tr25 = new Trainer();
        tr25.trainerId = 525;
        tr25.trainerName = "Nikhil Jain";
        tr25.specialization = "Zumba";
        tr25.experience = 11;
        tr25.salary = 45000.0;

        gym25.trainer = tr25;
        gym25.getGymDetails();


        Gym gym26 = new Gym();
        gym26.gymId = 26;
        gym26.gymName = "FitX Gym";
        gym26.location = "Kalyan Nagar";
        gym26.timing = "6AM-10PM";
        gym26.membershipFee = 3600.0;

        Trainer tr26 = new Trainer();
        tr26.trainerId = 526;
        tr26.trainerName = "Omkar Deshmukh";
        tr26.specialization = "Cardio";
        tr26.experience = 12;
        tr26.salary = 46000.0;

        gym26.trainer = tr26;
        gym26.getGymDetails();


        Gym gym27 = new Gym();
        gym27.gymId = 27;
        gym27.gymName = "Power Gym Arena";
        gym27.location = "Hennur Road";
        gym27.timing = "6AM-10PM";
        gym27.membershipFee = 3700.0;

        Trainer tr27 = new Trainer();
        tr27.trainerId = 527;
        tr27.trainerName = "Ankit Tiwari";
        tr27.specialization = "Strength";
        tr27.experience = 13;
        tr27.salary = 47000.0;

        gym27.trainer = tr27;
        gym27.getGymDetails();


        Gym gym28 = new Gym();
        gym28.gymId = 28;
        gym28.gymName = "Yoga Wellness Hub";
        gym28.location = "Vijayanagar";
        gym28.timing = "6AM-10PM";
        gym28.membershipFee = 3800.0;

        Trainer tr28 = new Trainer();
        tr28.trainerId = 528;
        tr28.trainerName = "Darshan gowda";
        tr28.specialization = "Yoga";
        tr28.experience = 14;
        tr28.salary = 48000.0;

        gym28.trainer = tr28;
        gym28.getGymDetails();


        Gym gym29 = new Gym();
        gym29.gymId = 29;
        gym29.gymName = "CrossFit Pro Club";
        gym29.location = "Chandapura";
        gym29.timing = "6AM-10PM";
        gym29.membershipFee = 3900.0;

        Trainer tr29 = new Trainer();
        tr29.trainerId = 529;
        tr29.trainerName = "puneet saxena";
        tr29.specialization = "Crossfit";
        tr29.experience = 15;
        tr29.salary = 49000.0;

        gym29.trainer = tr29;
        gym29.getGymDetails();

       
    }
}
