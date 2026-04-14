class BookHouseExecutor {

    public static void main(String[] args) {

        BookHouse b1 = new BookHouse();
        b1.houseId = 1;
        b1.houseName = "Sapna Book House";

        BookHouse b2 = new BookHouse();
        b2.houseId = 2;
        b2.houseName = "Blossom Book House";

        BookHouse b3 = new BookHouse();
        b3.houseId = 3;
        b3.houseName = "Higginbothams Book House";

        BookHouse b4 = new BookHouse();
        b4.houseId = 4;
        b4.houseName = "Oxford Book House";

        BookHouse b5 = new BookHouse();
        b5.houseId = 5;
        b5.houseName = "Crossword Book House";

        BookHouse b6 = new BookHouse();
        b6.houseId = 6;
        b6.houseName = "Landmark Book House";

        BookHouse b7 = new BookHouse();
        b7.houseId = 7;
        b7.houseName = "Just Books House";

        BookHouse b8 = new BookHouse();
        b8.houseId = 8;
        b8.houseName = "Bookworm House";

        BookHouse b9 = new BookHouse();
        b9.houseId = 9;
        b9.houseName = "Readers Corner House";

        BookHouse b10 = new BookHouse();
        b10.houseId = 10;
        b10.houseName = "Book Palace House";

        BookHouse b11 = new BookHouse();
        b11.houseId = 11;
        b11.houseName = "Pages Book House";

        BookHouse b12 = new BookHouse();
        b12.houseId = 12;
        b12.houseName = "Kitab Khana House";

        BookHouse b13 = new BookHouse();
        b13.houseId = 13;
        b13.houseName = "Chapter One House";

        BookHouse b14 = new BookHouse();
        b14.houseId = 14;
        b14.houseName = "The Book Shop House";

        BookHouse b15 = new BookHouse();
        b15.houseId = 15;
        b15.houseName = "Knowledge Hub Book House";


        BookHouse houses[] = new BookHouse[15];

        houses[0] = b1;
        houses[1] = b2;
        houses[2] = b3;
        houses[3] = b4;
        houses[4] = b5;
        houses[5] = b6;
        houses[6] = b7;
        houses[7] = b8;
        houses[8] = b9;
        houses[9] = b10;
        houses[10] = b11;
        houses[11] = b12;
        houses[12] = b13;
        houses[13] = b14;
        houses[14] = b15;

        for (BookHouse house : houses) {
            System.out.println("House ID: " + house.houseId);
            System.out.println("House Name: " + house.houseName);
        }
    }
}


