public class Dog extends Animal implements Trainable, Feedable {
    public Dog(String name, int age) {
        // TODO: super(name, "개", age) 호출
        super(name, AnimalType.DOG, age);
    }

    @Override
    public void makeSound() {
        // TODO: "멍멍!" 출력\
        System.out.println("멍멍");
    }

    @Override
    public void train() {
        // TODO: name + " 훈련을 시작합니다. 앉아!" 출력
        System.out.printf(getName() + "훈련을 시작합ㄴ디ㅏ. 앉아!");
    }

    @Override
    public void feed(String food) {
        // TODO: name + "에게 먹이를 줍니다: " + food 출력
        System.out.println(getName() + "에게 먹이를 줍니다 "+ food);
    }
}