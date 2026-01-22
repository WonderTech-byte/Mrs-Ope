public class MathFunction{ 
    public static void main(String...arg){

        System.out.println(productOf(0,1));
    }




public static int productOf(int firstNumber, int secondNumber){
    int sum = 0;
    for(int count = 0; count < secondNumber; count++){
        sum +=firstNumber;
    }
    return sum;

}

}
