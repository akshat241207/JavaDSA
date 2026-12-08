import java.util.Scanner;
public class FirstProgram {
    static void numbercheck(int a){
        if(a > 0){
            System.out.println("Your given number is Positive");
        }
        else{
            System.out.println("Your given number is negative");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number : ");
        int number = sc.nextInt();
        numbercheck(number);
    }
}
