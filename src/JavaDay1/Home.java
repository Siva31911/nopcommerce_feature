package JavaDay1;

public class Home {

	public static void main(String[] args) {
        Animal One = new Animal();
        Dog two = new Dog();
        Cat three = new Cat();

        System.out.println("---- Animal ----");
        One.displayInfo();

        System.out.println("\n---- Dog Details ----");
        two.showDogInfo();

        System.out.println("\n---- Cat Details ----");
        three.showCatInfo();
    }
}
