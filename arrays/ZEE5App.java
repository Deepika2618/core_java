class ZEE5App {
    public static void main(String[] args) {

        String platformName = "ZEE5";
        // Hindi Movies
        String h1="Rangbaaz"; String h2="URI"; String h3="The Kashmir Files"; String h4="Khaali Peeli"; String h5="Helmet";
        String h6="Kaagaz"; String h7="State of Siege"; String h8="Dhaakad"; String h9="Love Hostel"; String h10="Operation Parindey";
        String h11="Bang Baaja Baaraat"; String h12="Judgementall Hai Kya"; String h13="Veere Di Wedding"; String h14="Rustom"; String h15="Tashan";
        String h16="Te3n"; String h17="Azhar"; String h18="Mom"; String h19="Pink"; String h20="Badla";
        String h21="Naam Shabana"; String h22="Baby"; String h23="Raees"; String h24="Fan"; String h25="Don";
        String h26="Chandni Chowk to China"; String h27="Singh is King"; String h28="Jolly LLB"; String h29="Kahaani"; String h30="Gunday";

        String hindiMovies[]={h1,h2,h3,h4,h5,h6,h7,h8,h9,h10,h11,h12,h13,h14,h15,h16,h17,h18,h19,h20,h21,h22,h23,h24,h25,h26,h27,h28,h29,h30};

        // English Movies
        String e1="The Transporter"; String e2="Now You See Me"; String e3="The Accountant"; String e4="Salt"; String e5="Olympus Has Fallen";
        String e6="London Has Fallen"; String e7="Angel Has Fallen"; String e8="Speed"; String e9="The Mask"; String e10="Rush Hour";
        String e11="Rush Hour 2"; String e12="Rush Hour 3"; String e13="The Mummy"; String e14="Tomb Raider"; String e15="Resident Evil";
        String e16="Alien"; String e17="Predator"; String e18="Terminator"; String e19="Die Hard"; String e20="Taken";
        String e21="The Equalizer"; String e22="Jason Bourne"; String e23="Skyfall"; String e24="Casino Royale"; String e25="Quantum of Solace";
        String e26="Mission Impossible 2"; String e27="Mission Impossible 3"; String e28="Jack Reacher"; String e29="Looper"; String e30="Oblivion";

        String englishMovies[]={e1,e2,e3,e4,e5,e6,e7,e8,e9,e10,e11,e12,e13,e14,e15,e16,e17,e18,e19,e20,e21,e22,e23,e24,e25,e26,e27,e28,e29,e30};

        // Web Series
        String w1="Abhay"; String w2="Rangbaaz Phirse"; String w3="Sunflower"; String w4="Never Kiss Your Best Friend"; String w5="Karenjit Kaur";
        String w6="Kaali"; String w7="Poison"; String w8="Code M"; String w9="Jeet Ki Zid"; String w10="Naxalbari";
        String w11="Bicchoo Ka Khel"; String w12="Fittrat"; String w13="Jamai Raja 2.0"; String w14="The Final Call"; String w15="State of Siege 26/11";
        String w16="Qubool Hai 2.0"; String w17="Broken News"; String w18="Duranga"; String w19="Mukhbir"; String w20="Tripling";
        String w21="Cubicles"; String w22="TVF Pitchers"; String w23="Engineering Girls"; String w24="Girls Hostel"; String w25="Permanent Roommates";
        String w26="Humorously Yours"; String w27="Bang Baang"; String w28="Kark Rogue"; String w29="Black Widows"; String w30="Mentalhood";

        String webSeries[]={w1,w2,w3,w4,w5,w6,w7,w8,w9,w10,w11,w12,w13,w14,w15,w16,w17,w18,w19,w20,w21,w22,w23,w24,w25,w26,w27,w28,w29,w30};

        // Kids Zone
        String k1="Chhota Bheem"; String k2="Motu Patlu"; String k3="Shiva"; String k4="Little Krishna"; String k5="Bal Ganesh";
        String k6="Gattu Battu"; String k7="Rudra"; String k8="Bhoot Bandhus"; String k9="Roll No 21"; String k10="Krishna Balram";
        String k11="Mighty Raju"; String k12="Chacha Bhatija"; String k13="Pakdam Pakdai"; String k14="Oggy and Cockroaches"; String k15="Larva";
        String k16="Titoo"; String k17="Mickey Mouse"; String k18="Donald Duck"; String k19="Kung Fu Panda"; String k20="Madagascar";
        String k21="Ice Age"; String k22="Boss Baby"; String k23="Tom and Jerry"; String k24="Pokemon"; String k25="Ben 10";
        String k26="Doraemon"; String k27="Shinchan"; String k28="Peppa Pig"; String k29="Power Rangers"; String k30="Minions";

        String kidsZone[]={k1,k2,k3,k4,k5,k6,k7,k8,k9,k10,k11,k12,k13,k14,k15,k16,k17,k18,k19,k20,k21,k22,k23,k24,k25,k26,k27,k28,k29,k30};

        // Thriller Shows
        String t1="Duranga"; String t2="Mithya"; String t3="Abhay Season 2"; String t4="Code M Season 2"; String t5="Poison 2";
        String t6="The Final Call"; String t7="Naxalbari"; String t8="Sunflower 2"; String t9="Kaali 2"; String t10="Black Widows";
        String t11="Mentalhood"; String t12="State of Siege"; String t13="Rangbaaz Darr Ki Rajneeti"; String t14="Mukhbir"; String t15="Bicchoo Ka Khel";
        String t16="Jeet Ki Zid"; String t17="Fittrat"; String t18="Jamai Raja 2.0"; String t19="Karenjit Kaur"; String t20="Qubool Hai 2.0";
        String t21="Broken News"; String t22="Abhay 3"; String t23="Duranga 2"; String t24="The Chargesheet"; String t25="Poison 3";
        String t26="Mithya 2"; String t27="Sunflower 3"; String t28="Code M 3"; String t29="Naxalbari 2"; String t30="State of Siege Temple Attack";

        String thrillerShows[]={t1,t2,t3,t4,t5,t6,t7,t8,t9,t10,t11,t12,t13,t14,t15,t16,t17,t18,t19,t20,t21,t22,t23,t24,t25,t26,t27,t28,t29,t30};

        // Award Winners
        String a1="Gully Boy"; String a2="Article 15"; String a3="Badhaai Ho"; String a4="Andhadhun"; String a5="Raazi";
        String a6="Uri"; String a7="Super Deluxe"; String a8="Tumbbad"; String a9="Newton"; String a10="Talvar";
        String a11="Pink"; String a12="Queen"; String a13="Kahaani"; String a14="Barfi"; String a15="Udaan";
        String a16="Black"; String a17="Swades"; String a18="Lagaan"; String a19="Dil Chahta Hai"; String a20="Rang De Basanti";
        String a21="Taare Zameen Par"; String a22="3 Idiots"; String a23="PK"; String a24="Dangal"; String a25="Bajrangi Bhaijaan";
        String a26="Chak De India"; String a27="Jodhaa Akbar"; String a28="Padmaavat"; String a29="Omkara"; String a30="Haider";

        String awardWinners[]={a1,a2,a3,a4,a5,a6,a7,a8,a9,a10,a11,a12,a13,a14,a15,a16,a17,a18,a19,a20,a21,a22,a23,a24,a25,a26,a27,a28,a29,a30};

        System.out.println("Platform: " + platformName);

        System.out.println("\nHindi Movies:");
        for(String movie : hindiMovies){ System.out.println(movie); }

        System.out.println("\nEnglish Movies:");
        for(String movie : englishMovies){ System.out.println(movie); }

        System.out.println("\nWeb Series:");
        for(String series : webSeries){ System.out.println(series); }

        System.out.println("\nKids Zone:");
        for(String kids : kidsZone){ System.out.println(kids); }

        System.out.println("\nThriller Shows:");
        for(String thriller : thrillerShows){ System.out.println(thriller); }

        System.out.println("\nAward Winners:");
        for(String award : awardWinners){ System.out.println(award); }
    }
}
/*
        String dramas[] = {
            "Kaali","Abhay","Rangbaaz","Jeet Ki Zid","The Broken News",
            "Tripling","Kaafir","Taish","Sunflower","Qubool Hai 2.0",
            "The Test Case","Lalbazaar","Naxalbari","Duranga","Mukhbir",
            "Raktanchal","Aashram","Code M","State of Siege","Bicchoo Ka Khel",
            "Avrodh","Ek Jhoothi Love Story","Gaalivaana","The Final Call","Fittrat",
            "Jamai 2.0","Mafia","Karenjit Kaur","The Verdict","Taj: Divided by Blood"
        };

        String comedies[] = {
            "Tripling","Sunflower","TVF Pitchers","The Office India","Chacha Vidhayak Hain Humare",
            "Permanent Roommates","Little Things","College Romance","What the Folks","Panchayat",
            "Baked","Humorously Yours","The Viral Fever","ImMature","Pushpavalli",
            "Mind the Malhotras","Adulting","Girls Hostel","Cubicles","The Adventures of Hatim",
            "Happy Hour","Wrong Number","The Reunion","Office Office","Sarabhai vs Sarabhai",
            "FIR","Ghar Jamai","Bhakarwadi","Taarak Mehta Ka Ooltah Chashmah","Khichdi"
        };

        String actionMovies[] = {
            "URI: The Surgical Strike","Gadar","KGF","KGF Chapter 2","Baaghi",
            "Baaghi 2","Baaghi 3","Singham","Singham Returns","Sooryavanshi",
            "Dabangg","Dabangg 2","Dabangg 3","War","Tiger Zinda Hai",
            "Ek Tha Tiger","Phantom","Baby","Naam Shabana","Holiday",
            "Satyameva Jayate","Commando","Commando 2","Commando 3","Shivaay",
            "Rowdy Rathore","Ghajini","Kick","Wanted","Shootout at Wadala"
        };

        String romanceMovies[] = {
            "Dilwale Dulhania Le Jayenge","Kuch Kuch Hota Hai","Kabir Singh","Veer-Zaara","Aashiqui 2",
            "Jab We Met","Tamasha","Kal Ho Naa Ho","Ae Dil Hai Mushkil","Yeh Jawaani Hai Deewani",
            "Love Aaj Kal","Barfi","Rockstar","Sanam Teri Kasam","Tanu Weds Manu",
            "Tanu Weds Manu Returns","Rehnaa Hai Terre Dil Mein","Hum Dil De Chuke Sanam","Mohabbatein","Raanjhanaa",
            "Fanaa","Saathiya","Ishq","Notebook","Laila Majnu",
            "Ek Villain","Half Girlfriend","Malang","Ok Jaanu","Lootera"
        };

        String biographies[] = {
            "MS Dhoni","Sanju","The Dirty Picture","Bhaag Milkha Bhaag","Mary Kom",
            "Neerja","Sardar Udham","Rocketry","The Social Network","Bohemian Rhapsody",
            "Oppenheimer","The Theory of Everything","Gandhi","The Imitation Game","Lincoln",
            "The Pianist","A Beautiful Mind","The Iron Lady","The Founder","Catch Me If You Can",
            "Dangal","Soorma","Shabaash Mithu","Gunjan Saxena","Super 30",
            "83","Manikarnika","Kesari","Jersey","Chak De India"
        };

        String thrillerShows[] = {
            "Abhay","Kaali","Duranga","The Final Call","Code M",
            "Mukhbir","Lalbazaar","Rangbaaz","State of Siege","Naxalbari",
            "Raktanchal","Bicchoo Ka Khel","Jeet Ki Zid","The Broken News","Taish",
            "Avrodh","Karenjit Kaur","The Verdict","The Test Case","Fittrat",
            "Qubool Hai 2.0","Jamai 2.0","Mafia","Gaalivaana","Ek Jhoothi Love Story",
            "Sunflower","Tripling","Kaafir","Aashram","Taj: Divided by Blood"
        };

        String suspense[] = {
            "Drishyam","Talvar","Andhadhun","Kahaani","Badla",
            "Ittefaq","The Girl on the Train","Gone Girl","Shutter Island","The Sixth Sense",
            "Zodiac","Prisoners","The Others","The Invisible Guest","Knives Out",
            "The Prestige","Get Out","Us","Split","Glass",
            "A Wednesday","Special 26","Raazi","Baby","Naam Shabana",
            "Hit","Ratsasan","Agent Sai Srinivasa","Anjaam Pathiraa","Game Over"
        };
		*/
/*
        System.out.println("The Platform Name is:\n" + platformName);

        System.out.println("\nDramas:");
        System.out.println(
            dramas[0]+"\n"+dramas[1]+"\n"+dramas[2]+"\n"+dramas[3]+"\n"+dramas[4]+","+
            dramas[5]+"\n"+dramas[6]+"\n"+dramas[7]+"\n"+dramas[8]+"\n"+dramas[9]+","+
            dramas[10]+"\n"+dramas[11]+"\n"+dramas[12]+"\n"+dramas[13]+"\n"+dramas[14]+","+
            dramas[15]+"\n"+dramas[16]+"\n"+dramas[17]+"\n"+dramas[18]+"\n"+dramas[19]+","+
            dramas[20]+"\n"+dramas[21]+"\n"+dramas[22]+"\n"+dramas[23]+"\n"+dramas[24]+","+
            dramas[25]+"\n"+dramas[26]+"\n"+dramas[27]+"\n"+dramas[28]+"\n"+dramas[29]
        );

        System.out.println("\nComedies:");
        System.out.println(
            comedies[0]+"\n"+comedies[1]+"\n"+comedies[2]+"\n"+comedies[3]+"\n"+comedies[4]+","+
            comedies[5]+"\n"+comedies[6]+"\n"+comedies[7]+"\n"+comedies[8]+"\n"+comedies[9]+","+
            comedies[10]+"\n"+comedies[11]+"\n"+comedies[12]+"\n"+comedies[13]+"\n"+comedies[14]+","+
            comedies[15]+"\n"+comedies[16]+"\n"+comedies[17]+"\n"+comedies[18]+"\n"+comedies[19]+","+
            comedies[20]+"\n"+comedies[21]+"\n"+comedies[22]+"\n"+comedies[23]+"\n"+comedies[24]+","+
            comedies[25]+"\n"+comedies[26]+"\n"+comedies[27]+"\n"+comedies[28]+"\n"+comedies[29]
        );

        System.out.println("\nAction Movies:");
        System.out.println(
            actionMovies[0]+"\n"+actionMovies[1]+"\n"+actionMovies[2]+"\n"+actionMovies[3]+"\n"+actionMovies[4]+","+
            actionMovies[5]+"\n"+actionMovies[6]+"\n"+actionMovies[7]+"\n"+actionMovies[8]+"\n"+actionMovies[9]+","+
            actionMovies[10]+"\n"+actionMovies[11]+"\n"+actionMovies[12]+"\n"+actionMovies[13]+"\n"+actionMovies[14]+","+
            actionMovies[15]+"\n"+actionMovies[16]+"\n"+actionMovies[17]+"\n"+actionMovies[18]+"\n"+actionMovies[19]+","+
            actionMovies[20]+"\n"+actionMovies[21]+"\n"+actionMovies[22]+"\n"+actionMovies[23]+"\n"+actionMovies[24]+","+
            actionMovies[25]+"\n"+actionMovies[26]+"\n"+actionMovies[27]+"\n"+actionMovies[28]+"\n"+actionMovies[29]
        );

        System.out.println("\nRomance Movies:");
        System.out.println(
            romanceMovies[0]+"\n"+romanceMovies[1]+"\n"+romanceMovies[2]+"\n"+romanceMovies[3]+"\n"+romanceMovies[4]+","+
            romanceMovies[5]+"\n"+romanceMovies[6]+"\n"+romanceMovies[7]+"\n"+romanceMovies[8]+"\n"+romanceMovies[9]+","+
            romanceMovies[10]+"\n"+romanceMovies[11]+"\n"+romanceMovies[12]+"\n"+romanceMovies[13]+"\n"+romanceMovies[14]+","+
            romanceMovies[15]+"\n"+romanceMovies[16]+"\n"+romanceMovies[17]+"\n"+romanceMovies[18]+"\n"+romanceMovies[19]+","+
            romanceMovies[20]+"\n"+romanceMovies[21]+"\n"+romanceMovies[22]+"\n"+romanceMovies[23]+"\n"+romanceMovies[24]+","+
            romanceMovies[25]+"\n"+romanceMovies[26]+"\n"+romanceMovies[27]+"\n"+romanceMovies[28]+"\n"+romanceMovies[29]
        );

        System.out.println("\nBiographies:");
        System.out.println(
            biographies[0]+"\n"+biographies[1]+"\n"+biographies[2]+"\n"+biographies[3]+"\n"+biographies[4]+"\n"+
            biographies[5]+"\n"+biographies[6]+"\n"+biographies[7]+"\n"+biographies[8]+"\n"+biographies[9]+"\n"+
            biographies[10]+"\n"+biographies[11]+"\n"+biographies[12]+"\n"+biographies[13]+"\n"+biographies[14]+"\n"+
            biographies[15]+"\n"+biographies[16]+"\n"+biographies[17]+"\n"+biographies[18]+"\n"+biographies[19]+"\n"+
            biographies[20]+"\n"+biographies[21]+"\n"+biographies[22]+"\n"+biographies[23]+"\n"+biographies[24]+"\n"+
            biographies[25]+"\n"+biographies[26]+"\n"+biographies[27]+"\n"+biographies[28]+"\n"+biographies[29]
        );

        System.out.println("\nThriller Shows:");
        System.out.println(
            thrillerShows[0]+"\n"+thrillerShows[1]+"\n"+thrillerShows[2]+"\n"+thrillerShows[3]+"\n"+thrillerShows[4]+","+
            thrillerShows[5]+"\n"+thrillerShows[6]+"\n"+thrillerShows[7]+"\n"+thrillerShows[8]+"\n"+thrillerShows[9]+","+
            thrillerShows[10]+"\n"+thrillerShows[11]+"\n"+thrillerShows[12]+"\n"+thrillerShows[13]+"\n"+thrillerShows[14]+","+
            thrillerShows[15]+"\n"+thrillerShows[16]+"\n"+thrillerShows[17]+"\n"+thrillerShows[18]+"\n"+thrillerShows[19]+","+
            thrillerShows[20]+"\n"+thrillerShows[21]+"\n"+thrillerShows[22]+"\n"+thrillerShows[23]+"\n"+thrillerShows[24]+","+
            thrillerShows[25]+"\n"+thrillerShows[26]+"\n"+thrillerShows[27]+"\n"+thrillerShows[28]+"\n"+thrillerShows[29]
        );

        System.out.println("\nSuspense:");
        System.out.println(
            suspense[0]+"\n"+suspense[1]+"\n"+suspense[2]+"\n"+suspense[3]+"\n"+suspense[4]+"\n"+
            suspense[5]+"\n"+suspense[6]+"\n"+suspense[7]+"\n"+suspense[8]+"\n"+suspense[9]+"\n"+
            suspense[10]+"\n"+suspense[11]+"\n"+suspense[12]+"\n"+suspense[13]+"\n"+suspense[14]+"\n"+
            suspense[15]+"\n"+suspense[16]+"\n"+suspense[17]+"\n"+suspense[18]+"\n"+suspense[19]+"\n"+
            suspense[20]+"\n"+suspense[21]+"\n"+suspense[22]+"\n"+suspense[23]+"\n"+suspense[24]+"\n"+
            suspense[25]+"\n"+suspense[26]+"\n"+suspense[27]+"\n"+suspense[28]+"\n"+suspense[29]
        );
    }
}*/
/*for each
System.out.println("The Platform Name is:\n" + platformName);

        System.out.println("\nDramas:");
        for(String drama:dramas){
			System.out.println(drama);
		}
		System.out.println("\nComedies:");
		for(String comedie:comedies){
			System.out.println(comedie);
		}
		System.out.println("\nAction Movies:");
		for(String actionMovie:actionMovies){
			System.out.println(actionMovies);
		}
		System.out.println("\nRomance Movies:");
		for(String romanceMovie:romanceMovies){
			System.out.println(romanceMovies);
		}
		System.out.println("\nBiographies:");
		for(String biographie:biographies){
			System.out.println(biographie);
		}
		System.out.println("\nThriller Shows:");
		for(String thrillerShow:thrillerShows){
			System.out.println(thrillerShow);
		}
		System.out.println("\nSuspense:");
		for(String suspens:suspense){
			System.out.println(suspens);
		}
		}
		}*/
		
		
		
		