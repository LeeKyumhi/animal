# animal

코드잇 부트캠프에서 클래스와 배열을 이용한 동물원 접수 프로그램을 연습한 코드입니다.

## 학습 내용
- 클래스와 생성자: Animal 클래스의 필드(이름, 종류, 나이)를 생성자에서 this로 초기화합니다.
- 메서드: introduce()로 동물 소개를 출력하고, makeSound()를 정의합니다.
- 배열: 길이 10의 Animal 배열에 동물을 등록하고 count로 등록 수를 관리합니다.
- 입력과 흐름 제어: Scanner로 입력받고, while과 switch로 메뉴(등록, 보기, 종료)를 처리합니다.

## 파일
| 파일 | 내용 |
|---|---|
| `src/Animal.java` | 동물 정보를 담는 클래스 |
| `src/ZooReception.java` | 메뉴를 반복하며 동물을 등록하고 조회하는 프로그램 |
| `src/Dog.java`, `src/Cat.java`, `src/Bird.java` | 동물 종류별 클래스 선언 |
| `src/Main.java` | IntelliJ 기본 Main (1부터 5까지 출력) |

## 실행
IntelliJ에서 `src/ZooReception.java`를 실행하고 콘솔에 메뉴 번호를 입력합니다.
