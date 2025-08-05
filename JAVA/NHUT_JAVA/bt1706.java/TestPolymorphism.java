public class TestPolymorphism {
    public static void main(String[] args) {
        Animal a1 = new Animal();
        Animal a2 = new Dog();      
        Animal a3 = new Puppy();   // b. Đây gọi là gì?

        a1.speak(); // c. Kết quả? Vì sao?
        a2.speak(); // d. Kết quả? Vì sao?
        a3.speak(); // e. Kết quả? Vì sao?
    }
}