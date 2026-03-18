class MagicPin {
    static double price;

    public static double search(String itemName){

        

        if(itemName == "CholeBhature"){ 
		price = 120; 
		return price;
		}
        else if(itemName == "RajmaChawal"){
			price = 130; 
			return price;
			}
        else if(itemName == "AlooParatha"){ 
		price = 80; 
		return price; 
		}
        else if(itemName == "PaneerParatha"){ 
		price = 100; 
		return price;
		}
        else if(itemName == "PavBhaji"){
			price = 110; 
			return price; 
			}
        else if(itemName == "VadaPav"){ 
		price = 40; 
		return price; 
		}
        else if(itemName == "MisalPav"){ 
		price = 90;
		return price;
		}
        else if(itemName == "SabudanaKhichdi"){ 
		price = 70; 
		return price;
		}
        else if(itemName == "Thepla"){
			price = 60; 
			return price;
			}
        else if(itemName == "Dhokla"){ 
		price = 50; 
		return price; 
		}
        else if(itemName == "Khandvi"){
			price = 60; 
			return price; 
			}
        else if(itemName == "Undhiyu"){ 
		price = 150;
		return price; 
		}
        else if(itemName == "DalBaati"){ 
		price = 140; 
		return price;
		}
        else if(itemName == "GatteKiSabzi"){ 
		price = 130; 
		return price; 
		}
        else if(itemName == "LaalMaas"){ 
		price = 250; 
		return price;
		}
        else if(itemName == "KerSangri"){ 
		price = 160;
		return price; 
		}
        else if(itemName == "MakkiDiRoti"){
			price = 70; 
			return price;
			}
        else if(itemName == "SarsonDaSaag"){ 
		price = 120; 
		return price;
		}
        else if(itemName == "AmritsariKulcha"){ 
		price = 110; 
		return price;
		}
        else if(itemName == "ChanaMasala"){ 
		price = 120;
		return price; 
		}
        else if(itemName == "BhindiMasala"){
			price = 100;
			return price; 
			}
        else if(itemName == "BainganBharta"){ 
		price = 110;
		return price; 
		}
        else if(itemName == "KadhiPakora"){ 
		price = 90; 
		return price;
		}
        else if(itemName == "LaukiKofta"){
			price = 130; 
			return price; 
			}
        else if(itemName == "MalaiKofta"){ 
		price = 150; 
		return price; 
		}
        else if(itemName == "Rasgulla"){
			price = 60; 
		return price;
		}
        else if(itemName == "GulabJamun"){ 
		price = 70; 
		return price; 
		}
        else if(itemName == "Jalebi"){
			price = 80; 
			return price; 
			}
        else if(itemName == "Rabri"){ 
		price = 120; 
		return price;
		}
        else if(itemName == "Kulfi"){ 
		price = 90; 
		return price;
		}

        return price;
    }

    public static double search(String itemName, int quantity){

        itemName = itemName.intern();

        if(itemName == "CholeBhature"){ 
		price = 120 * quantity; 
		return price;
		}
        else if(itemName == "RajmaChawal"){
			price = 130 * quantity; 
			return price;
			}
        else if(itemName == "AlooParatha"){ 
		price = 80 * quantity; 
		return price; 
		}
        else if(itemName == "PaneerParatha"){ 
		price = 100 * quantity; 
		return price;
		}
        else if(itemName == "PavBhaji"){
			price = 110 * quantity; 
			return price; 
			}
        else if(itemName == "VadaPav"){ 
		price = 40 * quantity; 
		return price; 
		}
        else if(itemName == "MisalPav"){ 
		price = 90 * quantity;
		return price;
		}
        else if(itemName == "SabudanaKhichdi"){ 
		price = 70 * quantity; 
		return price;
		}
        else if(itemName == "Thepla"){
			price = 60 * quantity; 
			return price;
			}
        else if(itemName == "Dhokla"){ 
		price = 50 * quantity; 
		return price; 
		}
        else if(itemName == "Khandvi"){
			price = 60 * quantity; 
			return price; 
			}
        else if(itemName == "Undhiyu"){ 
		price = 150 * quantity;
		return price; 
		}
        else if(itemName == "DalBaati"){ 
		price = 140 * quantity; 
		return price;
		}
        else if(itemName == "GatteKiSabzi"){ 
		price = 130 * quantity; 
		return price; 
		}
        else if(itemName == "LaalMaas"){ 
		price = 250 * quantity; 
		return price;
		}
        else if(itemName == "KerSangri"){ 
		price = 160 * quantity;
		return price; 
		}
        else if(itemName == "MakkiDiRoti"){
			price = 70 * quantity; 
			return price;
			}
        else if(itemName == "SarsonDaSaag"){ 
		price = 120 * quantity; 
		return price;
		}
        else if(itemName == "AmritsariKulcha"){ 
		price = 110 * quantity; 
		return price;
		}
        else if(itemName == "ChanaMasala"){ 
		price = 120 * quantity;
		return price; 
		}
        else if(itemName == "BhindiMasala"){
			price = 100 * quantity;
			return price; 
			}
        else if(itemName == "BainganBharta"){ 
		price = 110 * quantity;
		return price; 
		}
        else if(itemName == "KadhiPakora"){ 
		price = 90 * quantity; 
		return price;
		}
        else if(itemName == "LaukiKofta"){
			price = 130 * quantity; 
			return price; 
			}
        else if(itemName == "MalaiKofta"){ 
		price = 150 * quantity; 
		return price; 
		}
        else if(itemName == "Rasgulla"){
			price = 60 * quantity; 
		return price;
		}
        else if(itemName == "GulabJamun"){ 
		price = 70 * quantity; 
		return price; 
		}
        else if(itemName == "Jalebi"){
			price = 80 * quantity; 
			return price; 
			}
        else if(itemName == "Rabri"){ 
		price = 120 * quantity; 
		return price;
		}
        else if(itemName == "Kulfi"){ 
		price = 90 * quantity;
		return price;
		}

        return price;
		
    }
}