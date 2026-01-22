import java.util.Arrays;
class ArrayFunction{
     public static void main(String...args){

        int[][] numbers =  {{5,6},{7,1},{3,2}};
        System.out.println(Arrays.toString(sort(sumOfArray(numbers))));
    }

    
           
 

    public static int[] sort(int[] numbers){
        int length = numbers.length;
        for(int index = 0; index < length; index++){
            for(int count = 0; count < length; count++){
                if(numbers[index] < numbers[count]){
                    int temporaryNumber = numbers[index];
                    numbers[index] = numbers[count];
                    numbers[count] =  temporaryNumber;
                }
            } 
        }
        return numbers;
    }

//
//    public static int[] squareOfArray(int[] numbers){
//        numbers = sort(numbers);
//        for(int index = 0; index < numbers.length; index++){
//            int square = numbers[index] * numbers[index];
//                numbers[index] = square;
//        }   
//        return numbers; 
//    }


    public static int[] sumOfArray(int[][] numbers){
        int[] sumOfNumbers = new int[numbers.length];
        int sum = 0;
        int count = 0;
        for(int index = 0; index < numbers.length; index++){
            for(count = 0; count < numbers[0].length; count++){
                sum += numbers[index][count];
            }
            sumOfNumbers[index]=  sum;
            sum = 0;
        }
        return sumOfNumbers;
    }

//    public static int[] sort(int[] numbers){
//        for(int index = 0; index < (numbers.length)/2; index++){
//
//                if(numbers[index] > numbers[index+1]){
//                 numbers[index] =  numbers[index+1] - (numbers[index+1] - numbers[index]);
//                 numbers[index+1] =  numbers[index] + (numbers[index+1] - numbers[index]);
//           
//                    
//                }
//            } 
//        }
//        return numbers;
//    }
//
   




}
