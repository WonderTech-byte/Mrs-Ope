import java.util.Scanner;
class MathFunction{
    public static void main(String...arg){

        System.out.print("Enter a number: ");
        int number = new Scanner(System.in).nextInt();
        
        System.out.println("The square of " + number + " is " + (number * number));
    }

}
