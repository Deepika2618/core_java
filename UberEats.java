class UberEats {
    static double price;

    public static double search(String itemName){

        

        if(itemName == "FalafelWrap"){ 
		price = 120; 
		return price;
		}
       else if(itemName == "HummusPlate")
		{ price = 150; 
	     return price; 
	    }
        else if(itemName == "Shawarma"){
			price = 180;
			return price; 
			}
         else if(itemName == "GreekSalad")
		{ price = 130; 
	   return price; 
	   }
       else if(itemName == "CaesarSalad"){
		   price = 140;
		   return price; 
		   }
        else if(itemName == "GrilledFish"){ 
		price = 250;
		return price;
		}
        else if(itemName == "BBQChickenWings"){ 
		price = 220; 
		return price; 
		}
        else if(itemName == "CheeseLasagna"){ 
		price = 200; 
		return price;
		}
		
        else if(itemName == "ChickenLasagna"){ 
		price = 240; 
		return price;
		}
        else if(itemName == "SpaghettiPasta"){
			price = 180; 
			return price; 
			}
        else if(itemName == "WhiteSaucePasta"){ 
		price = 190;
		return price; 
		}
        else if(itemName == "RedSaucePasta"){ 
		price = 170; 
		return price;
		}
        else if(itemName == "GarlicBread"){ 
		price = 90; 
		return price;
		}
        else if(itemName == "StuffedGarlicBread"){ 
		price = 120; 
		return price; 
		}
        else if(itemName == "CheeseBalls"){ 
		price = 110;
		return price; 
		}
        else if(itemName == "OnionRings"){
			price = 100;
			return price;
			}
        else if(itemName == "FrenchFries"){ 
		price = 80;
		return price;
		}
        else if(itemName == "PeriPeriFries"){
			price = 100;
			return price; 
			}
        else if(itemName == "LoadedFries"){
			price = 140; 
			return price; 
			}
        else if(itemName == "HotDog"){
			price = 130;
			return price; 
			}
        else if(itemName == "ChickenHotDog"){ 
		price = 150; 
		return price;
		}
        else if(itemName == "Tacos"){
			price = 160;
		return price;
		}
        else if(itemName == "ChickenTacos"){ 
		price = 180; 
		return price;
		}
        else if(itemName == "Nachos"){ 
		price = 140;
		return price;
		}
        else if(itemName == "CheeseNachos"){
			price = 160;
			return price; 
			}
        else if(itemName == "BrownRiceBowl"){ 
		price = 150; 
		return price; 
		}
        else if(itemName == "QuinoaSalad"){ 
		price = 170; 
		return price; 
		}
        else if(itemName == "AvocadoToast"){ 
		price = 130; 
		return price; 
		}
        else if(itemName == "Pancakes"){
			price = 120;
			return price;
			}
        else if(itemName == "Waffles"){ 
		price = 140; 
		return price; 
		}

        return price;
    }

    public static double search(String itemName, int quantity){

        itemName = itemName.intern();
if(itemName == "FalafelWrap"){ 
		price = 120 * quantity; 
		return price;
		}
       else if(itemName == "HummusPlate")
		{ price = 150 * quantity; 
	     return price; 
	    }
        else if(itemName == "Shawarma"){
			price = 180 * quantity;
			return price; 
			}
         else if(itemName == "GreekSalad")
		{ price = 130 * quantity; 
	   return price; 
	   }
       else if(itemName == "CaesarSalad"){
		   price = 140 * quantity;
		   return price; 
		   }
        else if(itemName == "GrilledFish"){ 
		price = 250 * quantity;
		return price;
		}
        else if(itemName == "BBQChickenWings"){ 
		price = 220 * quantity; 
		return price; 
		}
        else if(itemName == "CheeseLasagna"){ 
		price = 200 * quantity; 
		return price;
		}
		
        else if(itemName == "ChickenLasagna"){ 
		price = 240 * quantity; 
		return price;
		}
        else if(itemName == "SpaghettiPasta"){
			price = 180 * quantity; 
			return price; 
			}
        else if(itemName == "WhiteSaucePasta"){ 
		price = 190 * quantity;
		return price; 
		}
        else if(itemName == "RedSaucePasta"){ 
		price = 170 * quantity; 
		return price;
		}
        else if(itemName == "GarlicBread"){ 
		price = 90 * quantity; 
		return price;
		}
        else if(itemName == "StuffedGarlicBread"){ 
		price = 120 * quantity; 
		return price; 
		}
        else if(itemName == "CheeseBalls"){ 
		price = 110 * quantity;
		return price; 
		}
        else if(itemName == "OnionRings"){
			price = 100 * quantity;
			return price;
			}
        else if(itemName == "FrenchFries"){ 
		price = 80 * quantity;
		return price;
		}
        else if(itemName == "PeriPeriFries"){
			price = 100 * quantity;
			return price; 
			}
        else if(itemName == "LoadedFries"){
			price = 140 * quantity; 
			return price; 
			}
        else if(itemName == "HotDog"){
			price = 130 * quantity;
			return price; 
			}
        else if(itemName == "ChickenHotDog"){ 
		price = 150 * quantity; 
		return price;
		}
        else if(itemName == "Tacos"){
			price = 160 * quantity;
		return price;
		}
        else if(itemName == "ChickenTacos"){ 
		price = 180 * quantity; 
		return price;
		}
        else if(itemName == "Nachos"){ 
		price = 140 * quantity;
		return price;
		}
        else if(itemName == "CheeseNachos"){
			price = 160 * quantity;
			return price; 
			}
        else if(itemName == "BrownRiceBowl"){ 
		price = 150 * quantity; 
		return price; 
		}
        else if(itemName == "QuinoaSalad"){ 
		price = 170 * quantity; 
		return price; 
		}
        else if(itemName == "AvocadoToast"){ 
		price = 130 * quantity; 
		return price; 
		}
        else if(itemName == "Pancakes"){
			price = 120 * quantity;
			return price;
			}
        else if(itemName == "Waffles"){ 
		price = 140 * quantity; 
		return price; 
		}

        return price;
    }
}