class LibraryExecutor {

    public static void main(String[] args) {

        Library lib = new Library();

        lib.addBook("Java Basics");
        lib.addBook("Python Guide");
        lib.addBook("C Programming");
        lib.addBook("Data Structures");
        lib.addBook("Algorithms");
        lib.addBook("DBMS");
        lib.addBook("Operating System");
        lib.addBook("Computer Networks");
        lib.addBook("Software Engineering");
        lib.addBook("Web Development");
        lib.addBook("Spring Boot");
        lib.addBook("React JS");
        lib.addBook("Machine Learning");

        lib.getBooks();
    }
}