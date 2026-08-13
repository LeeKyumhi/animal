public class Animal {
    String name;
    String species;
    int age;

    public Animal(String name, String species, int age) {
        // TODO: 필드 초기화
        this.name = name;
        this.species =species;
        this.age = age;
    }

    public void introduce() {
        // TODO: "저는 OO입니다. 종류는 XX이고 나이는 N살입니다." 출력
        System.out.println("저는" + name + " 입니다. 종류는 " + species + "나이는 " + age + "살입니다." );
    }
    public void makeSound() {
        System.out.println("...");
    }
}