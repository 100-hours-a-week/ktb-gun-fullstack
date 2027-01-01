//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        NumberBaseball baseball = new NumberBaseball();
        baseball.inputName();
        if(baseball.start()) {
            while (true) {
                baseball.generateAnswer();
                while (true) {
                    while (true) {
                        baseball.inputNumber();
                        if (baseball.threeNumber()) {
                            break;
                        }
                    }
                    baseball.checkAnswer();
                    if (baseball.isGameOver()) {
                        break;
                    }
                }
                if(!baseball.restart()){
                    break;
                }
            }
        }
    }
}