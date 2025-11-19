package JavaDay1;

public class AnimalTest {
    public static void main(String[] args) {
        Dogs dogs = new Dogs();
        Cats cats = new Cats();
        Cow cow = new Cow();

        System.out.println("find the sound of Animal makes a sound \n");
        dogs.sound1();
        cats.sound2();
        cow.sound3();
    }
}
