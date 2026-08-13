import java.util.Scanner;

public class ZooReception {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Animal[] zoo = new Animal[10];
        int count = 0; // 현재 등록된 동물 수
        boolean registered = false;
        boolean running = true;   // 반복문 종료를 제어하는 플래그

        while (running) {
            System.out.println("===== 동물원 접수 =====");
            System.out.println("1. 동물 등록");
            System.out.println("2. 동물 정보 보기");
            System.out.println("0. 종료");
            System.out.print("선택> ");

            int choice = sc.nextInt();
            sc.nextLine(); // 개행 문자 처리

            switch (choice) {
                case 1:
                    // TODO: count == zoo.length 면 "더 이상 등록할 수 없습니다"
                    // TODO: 아니면 입력받아 new Animal(...) 생성 후 zoo[count++] = ...
                    if (count == zoo.length){
                        System.out.println("더이상 등록할 수 없습니다.");
                        break;
                    }else{
                        System.out.print("이름> ");
                        String name = sc.nextLine();
                        System.out.print("종류> ");
                        String species = sc.nextLine();
                        System.out.print("나이> ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        zoo[count] = new Animal(name,species,age);
                        count = count +1 ;
                    }
                    break;
                case 2:
                    // TODO: zoo를 count만큼 순회하며 introduce() 호출
                    for (int i =0; i < count; i++){
                        zoo[i].introduce();
                    }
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
        }
    }
}