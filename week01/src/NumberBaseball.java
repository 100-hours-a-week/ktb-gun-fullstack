import java.util.Random;

public class NumberBaseball extends MysteryGame{
    private int strike;
    private int ball;
    private int out;
    private int tryCount;
    private final int MAX_TRY = 9;

    public void generateAnswer(){
        Random random = new Random();
        tryCount = 0;
        answer = "";
        while(answer.length()<3){
            int number = random.nextInt(10);
            if(answer.contains(String.valueOf(number))){
                continue;
            }
            else{
                answer = answer + number;
            }
        }
    }

    public boolean threeNumber() {
        if(userNumber.length()!=3){
            System.out.println("잘못된 입력입니다.");
            System.out.println("숫자 세자리로 다시 입력해주세요.");
            return false;
        }
        for(int i=0; i<3; i++) {
            if (!(userNumber.charAt(i) >= '0' && userNumber.charAt(i) <= '9')) {
                System.out.println("잘못된 입력입니다.");
                System.out.println("숫자 세자리로 다시 입력해주세요.");
                return false;
            }
        }
        if (userNumber.charAt(0) == userNumber.charAt(1) ||
                userNumber.charAt(0) == userNumber.charAt(2) ||
                userNumber.charAt(1) == userNumber.charAt(2)) {
                System.out.println("잘못된 입력입니다.");
                System.out.println("서로 다른 숫자 세자리로 다시 입력해주세요.");
                return false;
        }
        return true;
    }

    public void checkAnswer() {
        strike=0;
        ball=0;
        out=0;

        for(int i=0; i<3; i++) {
            if (answer.charAt(i) == userNumber.charAt(i)) {
                strike++;
            } else if (answer.contains(String.valueOf(userNumber.charAt(i)))) {
                ball++;
            }
            else{
                out++;
            }
        }
        System.out.println("Strike: " + strike);
        System.out.println("Ball: " + ball);
        System.out.println("out: " + out);
        tryCount++;
    }

    public boolean isGameOver(){
        if (strike == 3){
            System.out.println("축하합니다! 정답을 맞추셨습니다.");
            return true;
        }
        else if (tryCount >= MAX_TRY){
            System.out.println("시도 횟수 " + MAX_TRY + "번을 모두 사용하셨습니다.");
            System.out.println("정답은 " + answer + " 였습니다");
            return true;
        }
        else{
            System.out.println("남은 시도 횟수는 " + (MAX_TRY-tryCount) + " 입니다");
            return false;
        }
    }
}
