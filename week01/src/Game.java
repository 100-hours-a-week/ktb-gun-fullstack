import java.util.Scanner;

public class Game {
    private String playerName;
    protected Scanner sc = new Scanner(System.in);

    public void inputName() {

        System.out.print("플레이어 이름을 입력하세요: ");
        playerName = sc.nextLine();

        System.out.println(playerName + "님 환영합니다!");
    }

    public boolean start() {

        while (true) {
            System.out.println("========== 숫자야구 ==========");
            System.out.println("1. 게임 시작");
            System.out.println("2. 게임 설명");
            System.out.println("3. 게임 종료");
            System.out.println("============================");
            System.out.print("메뉴를 선택하세요: ");
            String menuNumber = sc.nextLine();

            if (menuNumber.equals("1")) {
                System.out.println("게임을 시작합니다.");
                return true;
            }
            else if (menuNumber.equals("2")) {
                System.out.println("1. 컴퓨터가 0~9 사이의 서로 다른 숫자 3개를 선택합니다.");
                System.out.println("2. 플레이어는 컴퓨터가 선택한 숫자와 순서를 맞혀야 합니다.");
                System.out.println("3. 숫자와 위치가 모두 일치하면 Strike입니다.");
                System.out.println("4. 숫자는 일치하지만 위치가 다르면 Ball입니다.");
                System.out.println("5. 정답에 포함되지 않은 숫자는 Out입니다.");

            }
            else if (menuNumber.equals("3")) {
                System.out.println("게임을 종료합니다.");
                return false;
            }
            else {
                System.out.println("잘못된 입력입니다 번호만 입력해주세요");
            }
        }
    }

    public boolean restart() {
        System.out.println("게임을 다시 시작하시겠습니까?");
        System.out.println("1. 재시작");
        System.out.println("2. 종료");
        while(true) {
            String restartNumber = sc.nextLine();
            if (restartNumber.equals("1")) {
                return true;
            } else if (restartNumber.equals("2")) {
                return false;
            } else {
                System.out.println("잘못된 입력입니다 1,2 둘 중에 하나만 입력해주세요");
            }
        }
    }


}
