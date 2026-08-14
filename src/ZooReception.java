import java.util.InputMismatchException;
import java.util.Scanner;

public class ZooReception {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Animal[] zoo = new Animal[10];
        int count = 0; // 현재 등록된 동물 수
        boolean registered = false;
        boolean running = true;   // 반복문 종료를 제어하는 플래그

        while (running) {
            try {
                System.out.println("===== 동물원 접수 =====");
                System.out.println("1. 동물 등록");
                System.out.println("2. 동물 정보 보기");
                System.out.println("3. 동물 훈련시키기");
                System.out.println("4. 동물 먹이 주기");
                System.out.println("5. 동물 건강상태 변경");
                System.out.println("0. 종료");
                System.out.print("선택> ");

                int choice = sc.nextInt();
                sc.nextLine(); // 개행 문자 처리

                switch (choice) {
                    case 1:
                        // TODO: count == zoo.length 면 "더 이상 등록할 수 없습니다"
                        // TODO: 아니면 입력받아 new Animal(...) 생성 후 zoo[count++] = ...
                        if (count == zoo.length) {
                            System.out.println("더이상 등록할 수 없습니다.");
                            break;
                        }
                        try {
                            System.out.println("1. 개 2. 고양이 3. 새");
                            System.out.println("등록>");
                            int typeChoice = sc.nextInt();
                            sc.nextLine();
                            System.out.println("이름");
                            System.out.println("등록>");
                            String name = sc.nextLine();
                            for (int i = 0; i < count; i++) {
                                if (zoo[i].getName().equals(name)) {
                                    throw new IllegalStateException("이미 있는 이름입니다." + name);
                                }
                            }
                            System.out.println("나이");
                            System.out.println("등록>");
                            int age = sc.nextInt();
                            sc.nextLine();
                            if (age < 0) {
                                throw new IllegalArgumentException("나이는 음수일 수 없습니다.");
                            }
                            Animal animal = null;
                            switch (typeChoice) {
                                case 1:
                                    animal = new Dog(name, age);
                                    break;
                                case 2:
                                    animal = new Cat(name, age);
                                    break;
                                case 3:
                                    animal = new Bird(name, age);
                                    break;
                                default:
                                    System.out.println("잘못된 정보가 입력됐습니다. ");
                            }
                            if (animal == null) {
                                System.out.println("잘못 된 입력입니다.");
                                break;
                            }
                            zoo[count] = animal;
                            count = count + 1;
                            System.out.println("등록 완료");
                        } catch (IllegalArgumentException | IllegalStateException e) {
                            System.out.println("등록 실패: " + e.getMessage());
                        } finally {
                            System.out.println("[로그] 등록 요청 처리를 마칩니다");
                        }
                        break;
                    case 2:
                        // TODO: zoo를 count만큼 순회하며 introduce() 호출
                        for (int i = 0; i < count; i++) {
                            zoo[i].introduce();
                            zoo[i].makeSound();
                        }
                        break;
                    case 3:
                        for (int i = 0; i < count; i++) {
                            if (zoo[i] instanceof Trainable) {
                                ((Trainable) zoo[i]).train();
                            }
                        }
                        break;
                    case 4:
                        System.out.println("먹이 이름>");
                        String food = sc.nextLine();
                        for (int i = 0; i < count; i++) {
                            if (zoo[i] instanceof Feedable) {
                                ((Feedable) zoo[i]).feed(food);
                            }
                        }
                        break;
                    case 5:
                        System.out.println("동물의 이름을 알려주세요: ");
                        String name = sc.nextLine();
                        sc.nextLine();
                        int index = 0;
                        boolean flag = true;
                        for (int i = 0; i < count; i++) {
                            if ((zoo[i].getName()).equals(name)) {
                                index = i;
                                break;
                            }
                            if (i == (count - 1)) {
                                System.out.println("해당 동물을 찾을 수 없습니다");
                                flag = false;
                                break;
                            }
                        }
                        if (!flag) {
                            break;
                        }
                        HealthStatus[] status = HealthStatus.values();
                        System.out.println();
                        System.out.println("설정 가능 상태입니다.");
                        for (int i = 0; i < status.length; i++) {
                            System.out.print((i + 1) + ". " + status[i] + " ");
                        }
                        System.out.println();
                        System.out.println("동물의 현재 상태를 입력해주세요.");
                        int status_user = sc.nextInt();
                        sc.nextLine();
                        if (status_user < 1 || status_user > status.length) {
                            System.out.println("잘못된 선택입니다");
                            break;
                        }
                        (zoo[index]).setHealthStatus(status[status_user - 1]);
                        System.out.println("상태가 변경되었습니다");
                        break;
                    case 0:
                        System.out.println("프로그램을 종료합니다");
                        // TODO: 반복문을 빠져나가려면 여기서 무엇을 해야 할까요?
                        running = false;
                        break;
                    default:
                        // TODO: 잘못된 입력 처리
                        System.out.println("잘못된 입력입니다. 다시 입력해주세요");
                }
            }catch(InputMismatchException e){
                System.out.println("숫자를 입력해주세여 ");
                sc.nextLine(); // TODO: 버퍼 비우기 잊지 말 것
            }
        }
    }
}