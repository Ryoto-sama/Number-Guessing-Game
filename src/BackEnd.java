import java.util.Random;

public class BackEnd {
    public int generateRandomNumber() {
        int num = 0;
        Random random = new Random();
        num = random.nextInt(100);
        return num;
    }
    public String inputNumber(int inputNum, int actualNum) {
        String res = "";
        if(inputNum==actualNum) {
            res = "Correct Guess";
        }
        else if ((inputNum - actualNum)<0) {
            if(Math.abs(inputNum - actualNum)>20) {
                res = "Very Low";
            }
            else if (Math.abs(inputNum - actualNum)>10 && Math.abs(inputNum - actualNum)<=20){
                res = "low";
            }
            else res = "close but low";
        }
        else if ((inputNum - actualNum)>0) {
            if(Math.abs(inputNum - actualNum)>20) {
                res = "Very High";
            }
            else if (Math.abs(inputNum - actualNum)>10 && Math.abs(inputNum - actualNum)<=20){
                res = "High";
            }
            else res = "close but high";
        }
        return res;
    }
}
