public class Animal {
    static String color = ("black");
    static String Dogname = "deva";

    public void sound(){
        System.out.println("bow,bow");
    }
    public void eat(){
        System.out.println("meat");

    }
    static class Dog extends Animal {
        public static void main(String[] args) {
            Dog dog = new Dog();
            dog.eat();
            dog.sound();
            System.out.println(Dogname+" is "+color+" in color");
        }
    }
}
