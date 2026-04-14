class TheatreExecutor {

    public static void main(String[] arg) {

        Theatre t1 = new Theatre();
        t1.theatreId = 1;
        t1.theatreName = "PVR Cinemas";

        Theatre t2 = new Theatre();
        t2.theatreId = 2;
        t2.theatreName = "INOX";

        Theatre t3 = new Theatre();
        t3.theatreId = 3;
        t3.theatreName = "Cinepolis";

        Theatre t4 = new Theatre();
        t4.theatreId = 4;
        t4.theatreName = "Urvashi Theatre";

        Theatre t5 = new Theatre();
        t5.theatreId = 5;
        t5.theatreName = "Garuda Cinema";

        Theatre t6 = new Theatre();
        t6.theatreId = 6;
        t6.theatreName = "Innovative Multiplex";

        Theatre t7 = new Theatre();
        t7.theatreId = 7;
        t7.theatreName = "Sri Krishna Theatre";

        Theatre t8 = new Theatre();
        t8.theatreId = 8;
        t8.theatreName = "Prasanna Theatre";

        Theatre t9 = new Theatre();
        t9.theatreId = 9;
        t9.theatreName = "Nartaki Theatre";

        Theatre t10 = new Theatre();
        t10.theatreId = 10;
        t10.theatreName = "Balaji Theatre";

        Theatre t11 = new Theatre();
        t11.theatreId = 11;
        t11.theatreName = "Navrang Theatre";

        Theatre t12 = new Theatre();
        t12.theatreId = 12;
        t12.theatreName = "Rex Theatre";

        Theatre t13 = new Theatre();
        t13.theatreId = 13;
        t13.theatreName = "Santosh Theatre";

        Theatre t14 = new Theatre();
        t14.theatreId = 14;
        t14.theatreName = "Galaxy Theatre";

        Theatre t15 = new Theatre();
        t15.theatreId = 15;
        t15.theatreName = "Srinivasa Theatre";


        Theatre theatres[] = new Theatre[15];

        theatres[0] = t1;
        theatres[1] = t2;
        theatres[2] = t3;
        theatres[3] = t4;
        theatres[4] = t5;
        theatres[5] = t6;
        theatres[6] = t7;
        theatres[7] = t8;
        theatres[8] = t9;
        theatres[9] = t10;
        theatres[10] = t11;
        theatres[11] = t12;
        theatres[12] = t13;
        theatres[13] = t14;
        theatres[14] = t15;

        for (Theatre theatre : theatres) {
            System.out.println("Theatre ID: " + theatre.theatreId);
            System.out.println("Theatre Name: " + theatre.theatreName);
        }
    }
}



