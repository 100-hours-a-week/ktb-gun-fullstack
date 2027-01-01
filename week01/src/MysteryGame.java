public class MysteryGame extends  Game{
    protected String answer;
    protected String userNumber;
    public void inputNumber(){
        System.out.print("숫자 3자리를 입력하세요: ");
        userNumber = sc.nextLine();
        System.out.println("입력한 숫자: " + userNumber);
    }
}

