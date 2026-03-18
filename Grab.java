class Grab {
    static double price;

    public static double search(String itemName){

        

        if(itemName == "SushiRoll"){
			price = 220; 
			return price;
			}
        else if(itemName == "Tempura")
		{ price = 200; 
	return price;
	}
        else if(itemName == "Ramen"){
			price = 180;

			return price; }
        else if(itemName == "UdonNoodles"){ 
		price = 170; 
		return price;
		}
        else if(itemName == "MisoSoup"){
			price = 90;
			return price; 
			}
        else if(itemName == "KimchiRice"){
			price = 150;
			return price; 
			}
        else if(itemName == "Bibimbap"){ 
		price = 200; 
		return price;
		}
        else if(itemName == "KoreanFriedChicken"){ 
		price = 240; 
		return price; 
		}
        else if(itemName == "SpringRolls"){ 
		price = 120; 
		return price; 
		}
        else if(itemName == "DimSum"){ 
		price = 160; 
		return price; 
		}
        else if(itemName == "BaoBuns"){ 
		price = 140; 
		return price; 
		}
        else if(itemName == "PadThai"){
			price = 180; 
			return price;
			}
        else if(itemName == "ThaiGreenCurry"){ 
		price = 210; 
		return price;
		}
        else if(itemName == "ThaiRedCurry"){ 
		price = 220; 
		return price; 
		}
        else if(itemName == "FriedWontons"){ 
		price = 130; 
		return price; 
		}
        else if(itemName == "DragonChicken"){
			price = 230; 
			return price; 
			}
        else if(itemName == "ChowMein"){
			price = 150; 
			return price; 
			}
        else if(itemName == "SingaporeNoodles"){
			price = 170; 
			return price; 
			}
        else if(itemName == "TeriyakiChicken"){ 
		price = 240;
		return price; 
		}
        else if(itemName == "TeriyakiPaneer"){ 
		price = 220;
		return price; 
		}
        else if(itemName == "MatchaLatte"){ 
		price = 140; 
		return price; 
		}
        else if(itemName == "BubbleTea"){
			price = 160; 
			return price;
			}
        else if(itemName == "ThaiIcedTea"){ 
		price = 120; 
		return price; 
		}
        else if(itemName == "CoconutWaterDrink"){ 
		price = 90; 
		return price;
		}
        else if(itemName == "LycheeJuice"){ 
		price = 110; 
		return price; 
		}
        else if(itemName == "MangoStickyRice"){ 
		price = 150; 
		return price;
		}
        else if(itemName == "SesameBalls"){ 
		price = 120; 
		return price; 
		}
        else if(itemName == "FortuneCookie"){ 
		price = 50;
		return price; 
		}
        else if(itemName == "EggTart"){ 
		price = 100; 
		return price; 
		}
        else if(itemName == "CustardBun"){ 
		price = 110; 
		return price; 
		}

        return price;
    }

    public static double search(String itemName, int quantity){

        itemName = itemName.intern();

         
		 if(itemName == "SushiRoll"){
			price = 220 * quantity; 
			return price;
			}
        else if(itemName == "Tempura")
		{ price = 200 * quantity; 
	return price;
	}
        else if(itemName == "Ramen"){
			price = 180 * quantity;

			return price; }
        else if(itemName == "UdonNoodles"){ 
		price = 170 * quantity; 
		return price;
		}
        else if(itemName == "MisoSoup"){
			price = 90 * quantity;
			return price; 
			}
        else if(itemName == "KimchiRice"){
			price = 150 * quantity;
			return price; 
			}
        else if(itemName == "Bibimbap"){ 
		price = 200 * quantity; 
		return price;
		}
        else if(itemName == "KoreanFriedChicken"){ 
		price = 240 * quantity; 
		return price; 
		}
        else if(itemName == "SpringRolls"){ 
		price = 120 * quantity; 
		return price; 
		}
        else if(itemName == "DimSum"){ 
		price = 160 * quantity; 
		return price; 
		}
        else if(itemName == "BaoBuns"){ 
		price = 140 * quantity; 
		return price; 
		}
        else if(itemName == "PadThai"){
			price = 180 * quantity; 
			return price;
			}
        else if(itemName == "ThaiGreenCurry"){ 
		price = 210 * quantity; 
		return price;
		}
        else if(itemName == "ThaiRedCurry"){ 
		price = 220 * quantity; 
		return price; 
		}
        else if(itemName == "FriedWontons"){ 
		price = 130 * quantity; 
		return price; 
		}
        else if(itemName == "DragonChicken"){
			price = 230 * quantity; 
			return price; 
			}
        else if(itemName == "ChowMein"){
			price = 150 * quantity; 
			return price; 
			}
        else if(itemName == "SingaporeNoodles"){
			price = 170 * quantity; 
			return price; 
			}
        else if(itemName == "TeriyakiChicken"){ 
		price = 240 * quantity;
		return price; 
		}
        else if(itemName == "TeriyakiPaneer"){ 
		price = 220 * quantity;
		return price; 
		}
        else if(itemName == "MatchaLatte"){ 
		price = 140 * quantity; 
		return price; 
		}
        else if(itemName == "BubbleTea"){
			price = 160 * quantity; 
			return price;
			}
        else if(itemName == "ThaiIcedTea"){ 
		price = 120 * quantity; 
		return price; 
		}
        else if(itemName == "CoconutWaterDrink"){ 
		price = 90 * quantity; 
		return price;
		}
        else if(itemName == "LycheeJuice"){ 
		price = 110 * quantity; 
		return price; 
		}
        else if(itemName == "MangoStickyRice"){ 
		price = 150 * quantity; 
		return price;
		}
        else if(itemName == "SesameBalls"){ 
		price = 120 * quantity; 
		return price; 
		}
        else if(itemName == "FortuneCookie"){ 
		price = 50 * quantity;
		return price; 
		}
        else if(itemName == "EggTart"){ 
		price = 100 * quantity; 
		return price; 
		}
        else if(itemName == "CustardBun"){ 
		price = 110 * quantity; 
		return price; 
		}

        return price;
    }
}