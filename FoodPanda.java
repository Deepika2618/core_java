class FoodPanda {
    static double price;

    public static double search(String itemName){

        //itemName = itemName.intern();

        if(itemName == "IdliSambar"){ 
		price = 40.00; 
		return price; 
		}
        else if(itemName == "MeduVada"){
			price = 35; 
			return price;
			}
        else if(itemName == "SetDosa"){ 
		price = 60; 
		return price; 
		}
        else if(itemName == "NeerDosa"){ 
		price = 70; 
		return price; 
		}
        else if(itemName == "Pesarattu"){ 
		price = 80; 
		return price;
		}
        else if(itemName == "Appam"){ 
		price = 75; 
		return price; 
		}
        else if(itemName == "Idiyappam"){ 
		price = 90;
		return price; 
		}
        else if(itemName == "KeralaParotta"){ 
		price = 50;
		return price; 
		}
        else if(itemName == "EggCurry"){ 
		price = 120; 
		return price; 
		}
        else if(itemName == "MuttonCurry"){
			price = 250;
			return price; 
			}
        else if(itemName == "ChickenCurry"){ 
		price = 180; 
		return price; 
		}
        else if(itemName == "FishFry"){
			price = 200; 
			return price;
			}
        else if(itemName == "PrawnCurry"){
			price = 260; 
			return price; 
			}
        else if(itemName == "LemonRice"){ 
		price = 80; 
		return price; 
		}
        else if(itemName == "TamarindRice"){
			price = 90; 
			return price; 
			}
        else if(itemName == "CurdVada"){ 
		price = 60; 
		return price; 
		}
        else if(itemName == "TomatoRice"){
			price = 85;
			return price; 
			}
        else if(itemName == "VegUpma"){
			price = 50;
			return price; 
			}
        else if(itemName == "RagiMudda"){ 
		price = 70; 
	    return price;
		}
        else if(itemName == "SambarRice"){
			price = 90; 
			return price;
			}
        else if(itemName == "BisibeleBath"){
			price = 110;
			return price;
			}
        else if(itemName == "AvarekaluRice"){ 
		price = 120; 
		return price;
		}
        else if(itemName == "PepperChicken"){
			price = 200;
			return price; 
			}
        else if(itemName == "MuttonBiryani"){
			price = 280; 
			return price; 
			}
        else if(itemName == "EggBiryani"){ 
		price = 150; 
		return price; 
		}
        else if(itemName == "GheeRice"){
			price = 130; 
			return price; 
			}
        else if(itemName == "KesariBath"){
			price = 60; 
			return price;
			}
        else if(itemName == "MysorePak"){ 
		price = 80; 
		return price; 
		}
        else if(itemName == "BadamHalwa"){
			price = 120; 
			return price; 
			}
        else if(itemName == "FilterCoffee"){ 
		price = 30;
		return price;
		}

        return price;
    }

    public static double search(String itemName, int quantity){

        itemName = itemName.intern();

        if(itemName == "IdliSambar"){
			price =40 * quantity; 
			 return price;
			}
        else if(itemName == "MeduVada"){
			price= 35 * quantity;
			return price;
			}
        else if(itemName == "SetDosa"){ 
		price= 60 * quantity;
		return price;
		}
        else if(itemName == "NeerDosa"){ 
		price= 70 * quantity; 
		return price;
		}
        else if(itemName == "Pesarattu"){ 
		price= 80 * quantity; 
		return price;
		}
        else if(itemName == "Appam"){
			price= 75 * quantity; 
			return price;
			}
        else if(itemName == "Idiyappam"){
			price= 90 * quantity; 
			return price;
			}
        else if(itemName == "KeralaParotta"){ 
		price= 50 * quantity;
         return price;
		}
        else if(itemName == "EggCurry"){ 
		price= 120 * quantity; 
		return price;
		}
        else if(itemName == "MuttonCurry"){
			price= 250 * quantity; 
			return price;
			}
        else if(itemName == "ChickenCurry"){
			price= 180 * quantity; 
			return price;
			}
        else if(itemName == "FishFry"){ 
		price= 200 * quantity; 
		return price;
		}
        else if(itemName == "PrawnCurry"){ 
		price= 260 * quantity; 
		return price;
		}
        else if(itemName == "LemonRice"){
			price= 80 * quantity; 
			return price;
			}
        else if(itemName == "TamarindRice"){ 
		price= 90 * quantity;
          return price;
		}
        else if(itemName == "CurdVada"){ 
		price= 60 * quantity; 
		return price;
		}
        else if(itemName == "TomatoRice"){ 
		price= 85 * quantity; 
		return price; 
		}
        else if(itemName == "VegUpma"){
			price= 50 * quantity; 
			return price;
			}
        else if(itemName == "RagiMudda"){ 
		price= 70 * quantity; 
		return price;
		}
        else if(itemName == "SambarRice"){ 
		price= 90 * quantity; 
		return price;
		}
        else if(itemName == "BisibeleBath"){ 
		price= 110 * quantity; 
		return price;
		}
        else if(itemName == "AvarekaluRice"){ 
		price= 120 * quantity;
		return price;
		}
        else if(itemName == "PepperChicken"){
			price= 200 * quantity; 
			return price;
			}
        else if(itemName == "MuttonBiryani"){ 
		price= 280 * quantity; 
		return price;
		}
        else if(itemName == "EggBiryani"){ 
		price= 150 * quantity; 
		return price;
		}
        else if(itemName == "GheeRice"){ 
		price= 130 * quantity; 
		return price;
		}
        else if(itemName == "KesariBath"){
			price= 60 * quantity;
       return price;	
	   }
        else if(itemName == "MysorePak"){ 
		price= 80 * quantity; 
		return price;
		}
        else if(itemName == "BadamHalwa"){ 
		price= 120 * quantity; 
		return price;
		}
        else if(itemName == "FilterCoffee"){ 
		 price= 30 * quantity; 
		return price;
		}

        return price;
    }
}