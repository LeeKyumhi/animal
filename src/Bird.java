public class Bird extends Animal implements Feedable {
    public Bird(String name, int age) {
        // TODO: super(name, "개", age) 호출
        super(name, AnimalType.BIRD, age);
    }

    @Override
    public void makeSound() {
        // TODO: "멍멍!" 출력
        System.out.println("짹쨱");

    }

    @Override
    public void feed(String food) {
        // TODO: name + "에게 먹이를 줍니다: " + food 출력
        System.out.println(getName() + "에게 먹이를 줍니다 "+ food);
    }
}