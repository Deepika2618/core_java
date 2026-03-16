class Hospital {

    static String doctorNames[] = {"Dr. Anil Kumar","Dr. Priya Sharma","Dr. Ramesh Rao","Dr. Sneha Patil","Dr. Vijay Shetty","Dr. Kavitha Nair","Dr. Arjun Malhotra","Dr. Neha Gupta","Dr. Suresh Iyer","Dr. Pooja Verma","Dr. Kiran Deshpande","Dr. Nikhil Kulkarni"
    };

    public static void getDoctors() {
        System.out.println("start get doctors");
        for (String doctor : doctorNames) {
            System.out.println(doctor);
        }
        System.out.println("end of the data");
    }
}

