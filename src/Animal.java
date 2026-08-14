import java.util.function.DoubleToIntFunction;

public abstract class Animal{
    private String name;
    private final AnimalType type;
    private int age;
    private HealthStatus healthStatus = HealthStatus.GOOD;
    public Animal(String name, AnimalType type, int age) {
        // TODO: 필드 초기화
        this.name = name;
        this.type = type;
        this.age = age;
        if (age < 0) {
            throw new IllegalArgumentException("나이는 음수일 수 없습니다: " + age);
        }
    }
    public abstract void makeSound();
    public String getName() {return name;}
    public int getAge() {return age;}
    private AnimalType getType() {return type;}
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("나이는 음수일 수 없습니다: " + age);
        }
    }
    public void setName(String name) {this.name = name;}

    public HealthStatus getHealthStatus() {
        return healthStatus;
    }

    public void setHealthStatus(HealthStatus healthStatus) {
        this.healthStatus = healthStatus;
    }
    public void introduce() {
        // TODO: "저는 OO입니다. 종류는 XX이고 나이는 N살입니다." 출력
        if (getHealthStatus() == HealthStatus.QUARANTINE) {
            System.out.println("저는" + getName() + " 입니다. 종류는 " + getType().getDisplayName() + "나이는 " + getAge() + "살입니다." + " [격리중] ");
        } else {
            System.out.println("저는" + getName() + " 입니다. 종류는 " + getType().getDisplayName() + "나이는 " + getAge() + "살입니다.");
        }
    }
}


