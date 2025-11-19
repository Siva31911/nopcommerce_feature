package JavaDay1;

public class Cat extends Animal {

	String color = "White"; 
	String Kitty = "Domestic";

    void showCatInfo()
    {
        displayInfo();  
        System.out.println("Color: " + color);
       
        System.out.println("Kitty nature: "+ Kitty);
        
    }
}
