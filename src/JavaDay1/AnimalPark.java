package JavaDay1;

public class AnimalPark {
	void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dogs extends AnimalPark {
    void sound1() {
        System.out.println("Dog barks");
    }
}


class Cats extends Animal {
    void sound2() {
        System.out.println("Cat meows");
    }
}


class Cow extends Animal {
    void sound3() {
        System.out.println("Cow maaaaaw");
    }
}


