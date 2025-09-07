import java.util.Scanner;

public class f1 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int score=sc.nextInt();
        if(score>=35 && score<60){
            System.out.println("I can get video game");
        }else if(score>=60 && score<90){
            System.out.println("I can get Iphone");
        }
        else if(score>=90){
            System.out.println("I can get MacBook Pro");
        }
        else{
            System.out.println("Study hard");
        }
    }
}
