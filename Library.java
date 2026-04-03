class Library{

String bookNames[]=new String[13];
int index;


public boolean addBook(String book){
    boolean isBookAdded=false;

    if(index < bookNames.length){ 

        if(book != null && !book.isEmpty()){
            bookNames[index++]=book;
            isBookAdded=true;

        }else System.out.println(book + " is invalid");

    }else System.out.println("Library is full of books.......");

    return isBookAdded;
}

public void getBooks(){
    System.out.println("Available books");

    for(String book:bookNames)
        System.out.println( "Rhe books are:"+book);
}
}