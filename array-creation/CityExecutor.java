class CityExecutor {

    public static void main(String[] args) {

City c1 = new City();
c1.cityId = 1;
c1.cityName = "Bangalore";

City c2 = new City();
c2.cityId = 2;
c2.cityName = "Mysore";

City c3 = new City();
c3.cityId = 3;
c3.cityName = "Mangalore";

City c4 = new City();
c4.cityId = 4;
c4.cityName = "Hubli";

City c5 = new City();
c5.cityId = 5;
c5.cityName = "Belgaum";

City c6 = new City();
c6.cityId = 6;
c6.cityName = "Davangere";

City c7 = new City();
c7.cityId = 7;
c7.cityName = "Shimoga";

City c8 = new City();
c8.cityId = 8;
c8.cityName = "Tumkur";

City c9 = new City();
c9.cityId = 9;
c9.cityName = "Udupi";

City c10 = new City();
c10.cityId = 10;
c10.cityName = "Bellary";

City c11 = new City();
c11.cityId = 11;
c11.cityName = "Gulbarga";

City c12 = new City();
c12.cityId = 12;
c12.cityName = "Raichur";

City c13 = new City();
c13.cityId = 13;
c13.cityName = "Bidar";

City c14 = new City();
c14.cityId = 14;
c14.cityName = "Chitradurga";

City c15 = new City();
c15.cityId = 15;
c15.cityName = "Hassan";


      
        City cities[] = new City[15];

        cities[0] = c1;
        cities[1] = c2;
        cities[2] = c3;
        cities[3] = c4;
        cities[4] = c5;
        cities[5] = c6;
        cities[6] = c7;
        cities[7] = c8;
        cities[8] = c9;
        cities[9] = c10;
        cities[10] = c11;
        cities[11] = c12;
        cities[12] = c13;
        cities[13] = c14;
        cities[14] = c15;

		
 for (City city : cities) {
            System.out.println("City ID: " + city.cityId);
            System.out.println("City Name: " + city.cityName);
        }
    }
}



