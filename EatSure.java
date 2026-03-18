class EatSure {
    static double price;

    public static double search(String itemName){


        if(itemName == "Burger"){
			price = 120;
			return price; 
			}
        else if(itemName == "Pizza"){
			price = 250;
			return price; 
			}
        else if(itemName == "FrenchFries"){ 
		price = 90; 
		return price;
		}
        else if(itemName == "Pasta"){
			price = 180; 
			return price;
			}
        else if(itemName == "Sandwich"){ 
		price = 100; 
		return price; 
		}
        else if(itemName == "Momos"){
			price = 110; 
			return price; 
			}
        else if(itemName == "Noodles"){ 
		price = 130;
		return price; 
		}
        else if(itemName == "Manchurian"){ 
		price = 140; 
		return price;
		}
        else if(itemName == "FriedRice"){ 
		price = 150; 
		return price;
		}
        else if(itemName == "ChickenBiryani"){
			price = 220; 
			return price; 
			}
        else if(itemName == "VegBiryani"){ 
		price = 180; 
		return price;
		}
        else if(itemName == "PaneerButterMasala"){
			price = 200; 
			return price;
			}
        else if(itemName == "ButterNaan"){
			price = 50; 
			return price; 
			}
        else if(itemName == "MasalaDosa"){ 
		price = 80;
		return price;
		}
        else if(itemName == "Idli"){ 
		price = 40; 
		return price;
		}
        else if(itemName == "Vada"){ 
		price = 35;
		return price; 
		}
        else if(itemName == "IceCream"){ 
		price = 60; 
		return price;
		}
        else if(itemName == "ChocolateCake"){ 
		price = 150; 
		return price;
		}
        else if(itemName == "GulabJamun"){ 
		price = 70; 
		
		return price;
		}
        else if(itemName == "Rasgulla"){
			price = 75; 
			return price; 
			}
        else if(itemName == "PaniPuri"){ 
		price = 50;
		return price;
		}
        else if(itemName == "BhelPuri"){ 
		price = 60; 
		return price;
		}
        else if(itemName == "SevPuri"){ 
		price = 55; 
		return price;
		}
        else if(itemName == "DahiPuri"){ 
		price = 65; 
		return price;
		}
        else if(itemName == "AlooParatha"){
			price = 90;

			return price;
			}
        else if(itemName == "PaneerParatha"){ 
		price = 120;
		return price; 
		}
        else if(itemName == "CholeBhature"){
			price = 140; 
			return price; 
			}
        else if(itemName == "RajmaChawal"){
			price = 130; 
			return price;
			}
        else if(itemName == "DalTadka"){ 
		price = 110; 
		return price; 
		}
        else if(itemName == "JeeraRice"){
			price = 100; 
			return price; 
			}
        else if(itemName == "VegPulao"){ 
		price = 140; 
		return price;
		}
        else if(itemName == "ChickenTikka"){ 
		price = 200; 
		
		return price; 
		}
        else if(itemName == "PaneerTikka"){
			price = 180;
			return price;
			}
        else if(itemName == "SpringRoll"){
			price = 120;
			return price; 
			}
        else if(itemName == "ChilliPaneer"){ 
		price = 170;
		return price;
		}
        else if(itemName == "HakkaNoodles"){
			price = 150; 
			return price; 
			}
        else if(itemName == "SchezwanRice"){ 
		price = 160; 
		return price; 
		}
        else if(itemName == "VegBurger"){
			price = 110; 
			return price; 
			}
        else if(itemName == "ChickenBurger"){
			price = 150; 
			
			return price;
			}
        else if(itemName == "ColdCoffee"){ 
		price = 90;
		return price; 
		}
        else if(itemName == "MilkShake"){ 
		price = 100; 
		return price; 
		}
        else if(itemName == "Brownie"){ 
		price = 120; 
		return price; 
		}
        else if(itemName == "Donut"){

		price = 80; 
		return price; 
		}
        else if(itemName == "Cupcake"){ 
		price = 70; 
		return price;
		}
        else if(itemName == "FruitSalad"){ 
		price = 90; 
		return price; 
		}
        else if(itemName == "VegWrap"){
			price = 100; 
			return price;
			}
        else if(itemName == "ChickenWrap"){ 
		price = 140; 
		return price; 
		}
        else if(itemName == "Tacos"){ 
		
		price = 160; 
		return price; 
		}
        else if(itemName == "Nachos"){ 
		price = 150; 
		return price;
		}

        return price;
    }

    public static double search(String itemName, int quantity){

        

        if(itemName == "Burger"){
			price = 120 * quantity;
			return price; 
			}
        else if(itemName == "Pizza"){
			price = 250 * quantity;
			return price; 
			}
        else if(itemName == "FrenchFries"){ 
		price = 90 * quantity; 
		return price;
		}
        else if(itemName == "Pasta"){
			price = 180 * quantity; 
			return price;
			}
        else if(itemName == "Sandwich"){ 
		price = 100 * quantity; 
		return price; 
		}
        else if(itemName == "Momos"){
			price = 110 * quantity; 
			return price; 
			}
        else if(itemName == "Noodles"){ 
		price = 130 * quantity;
		return price; 
		}
        else if(itemName == "Manchurian"){ 
		price = 140 * quantity; 
		return price;
		}
        else if(itemName == "FriedRice"){ 
		price = 150 * quantity; 
		return price;
		}
        else if(itemName == "ChickenBiryani"){
			price = 220 * quantity; 
			return price; 
			}
        else if(itemName == "VegBiryani"){ 
		price = 180 * quantity; 
		return price;
		}
        else if(itemName == "PaneerButterMasala"){
			price = 200 * quantity; 
			return price;
			}
        else if(itemName == "ButterNaan"){
			price = 50 * quantity; 
			return price; 
			}
        else if(itemName == "MasalaDosa"){ 
		price = 80 * quantity;
		return price;
		}
        else if(itemName == "Idli"){ 
		price = 40 * quantity; 
		return price;
		}
        else if(itemName == "Vada"){ 
		price = 35 * quantity;
		return price; 
		}
        else if(itemName == "IceCream"){ 
		price = 60 * quantity; 
		return price;
		}
        else if(itemName == "ChocolateCake"){ 
		price = 150 * quantity; 
		return price;
		}
        else if(itemName == "GulabJamun"){ 
		price = 70 * quantity; 
		
		return price;
		}
        else if(itemName == "Rasgulla"){
			price = 75 * quantity; 
			return price; 
			}
        else if(itemName == "PaniPuri"){ 
		price = 50 * quantity;
		return price;
		}
        else if(itemName == "BhelPuri"){ 
		price = 60 * quantity; 
		return price;
		}
        else if(itemName == "SevPuri"){ 
		price = 55 * quantity; 
		return price;
		}
        else if(itemName == "DahiPuri"){ 
		price = 65 * quantity; 
		return price;
		}
        else if(itemName == "AlooParatha"){
			price = 90 * quantity;

			return price;
			}
        else if(itemName == "PaneerParatha"){ 
		price = 120 * quantity;
		return price; 
		}
        else if(itemName == "CholeBhature"){
			price = 140 * quantity; 
			return price; 
			}
        else if(itemName == "RajmaChawal"){
			price = 130 * quantity; 
			return price;
			}
        else if(itemName == "DalTadka"){ 
		price = 110 * quantity; 
		return price; 
		}
        else if(itemName == "JeeraRice"){
			price = 100 * quantity; 
			return price; 
			}
        else if(itemName == "VegPulao"){ 
		price = 140 * quantity; 
		return price;
		}
        else if(itemName == "ChickenTikka"){ 
		price = 200 * quantity; 
		
		return price; 
		}
        else if(itemName == "PaneerTikka"){
			price = 180 * quantity;
			return price;
			}
        else if(itemName == "SpringRoll"){
			price = 120 * quantity;
			return price; 
			}
        else if(itemName == "ChilliPaneer"){ 
		price = 170 * quantity;
		return price;
		}
        else if(itemName == "HakkaNoodles"){
			price = 150 * quantity; 
			return price; 
			}
        else if(itemName == "SchezwanRice"){ 
		price = 160 * quantity; 
		return price; 
		}
        else if(itemName == "VegBurger"){
			price = 110 * quantity; 
			return price; 
			}
        else if(itemName == "ChickenBurger"){
			price = 150 * quantity; 
			
			return price;
			}
        else if(itemName == "ColdCoffee"){ 
		price = 90 * quantity;
		return price; 
		}
        else if(itemName == "MilkShake"){ 
		price = 100 * quantity; 
		return price; 
		}
        else if(itemName == "Brownie"){ 
		price = 120 * quantity; 
		return price; 
		}
        else if(itemName == "Donut"){

		price = 80 * quantity; 
		return price; 
		}
        else if(itemName == "Cupcake"){ 
		price = 70 * quantity; 
		return price;
		}
        else if(itemName == "FruitSalad"){ 
		price = 90 * quantity; 
		return price; 
		}
        else if(itemName == "VegWrap"){
			price = 100 * quantity; 
			return price;
			}
        else if(itemName == "ChickenWrap"){ 
		price = 140 * quantity; 
		return price; 
		}
        else if(itemName == "Tacos"){ 
		
		price = 160 * quantity; 
		return price; 
		}
        else if(itemName == "Nachos"){ 
		price = 150 * quantity; 
		return price;
		}

        return price;
    }

    }
