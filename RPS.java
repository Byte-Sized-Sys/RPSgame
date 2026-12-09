import java.util.Scanner;
import java.util.Random;

public class RPS {
    private String userName;
    private int userScore;
    private int cpuScore;
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        scan.close();
    }

    public void getUserName(Scanner scan){
        System.out.println("Please type your name: ");
        userName = scan.nextLine();
    }

    public int getUserSign(Scanner scan){
        System.out.println("Pick your sign: ");
        String sign = scan.nextLine();

        return convertSignToNum(sign.toLowerCase());
    }

    public int convertSignToNum(String sign){
        if(sign == null){
            System.out.println("Sign was NULL.");
            return 404;
        } else {
            sign.toLowerCase().replaceAll("\\s+","");
        }

        if(sign == "rock"){
            return 0;
        } else if(sign == "paper"){
            return 1;
        } else if(sign == "scissor"){
            return 2;
        }
        return 0;
    }

    
    public String convertNumberToSign(int num){
        if (num == 0){
            return "Rock ";
        } else if (num == 1){
            return "Paper ";
        }else if (num == 2){
            return "Scissor ";
        }

        return "Some error occured ";
    }

    public void playOneRound(){

    }



}


