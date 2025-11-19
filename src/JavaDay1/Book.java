package JavaDay1;

public class Book {
	
	String title = "Rich dad poor dad";
    String author = "Shakesphere";
    double price = 499.00;
    String title1 = "wings of fire";
    String author1 = "APJ";
    double pricedrop = 399.00;
    
    
    
    public void displayBook() {
    	
    	System.out.println("FIrst Book Details");
        System.out.println("Book Title : " + title);
        System.out.println("Author name: " + author);
        System.out.println("Offer Price: " + price);
       
    }
    
public void displayBook1() {
    	
		System.out.println("Second Book Details");
        System.out.println("Book Title : " + title1);
        System.out.println("Author name: " + author1);
        System.out.println("Offer Price: " + pricedrop);
       
    }   
    
    
    public static void main(String[] args) {
       
    	Book obj = new Book();
    	obj.displayBook();
    	obj.displayBook1();
    	
       
    }
}
