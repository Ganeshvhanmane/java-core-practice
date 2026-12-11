import java.util.Scanner;

public class Main {

    static boolean isEven(int n) {
       return n % 2 == 0;
    }

    static String grade(int marks) {
        if(marks >= 75){
            return "Distinction";
        } else if(marks >= 40){
            return "Pass";
        } else {
            return "Fail";
        }
    }

    static void greet(String name){
        System.out.println("Hello " + name + ", Good Morning!");
    }

    public static void main(String[] args) {
        greet("Ganesh");

        System.out.print("Enter your marks - ");
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();
        String result2 = grade(marks);
        System.out.println(result2);


        for(int n = 1; n <= 10; n++){
            if(isEven(n)){
                System.out.println(n);
            }
        }
    }
}
