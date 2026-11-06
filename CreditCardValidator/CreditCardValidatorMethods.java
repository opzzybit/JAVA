
import java.util.ArrayList;
import java.util.Scanner;

public class CreditCardValidatorMethods{


    public static String getTypeOfCreditCard(int[] numbers){
        System.out.println();



        if (numbers[0]  == 4){
            return "Visa Card ";
        }
        else if(numbers[0]  == 5){
            return "Master Card";
        }
         else if(numbers[0]  == 3 && numbers[1] == 7){
            return "American Express Card";
        }
         else if(numbers[0]  == 6){
            return "Discover Card";
        }
        else{
            return "Not found";
        }
        
    }
    public static int getLengthOfCreditCard(int[] numbers){
        int length = numbers.length;
        return length;
    }
    public static void main(String [] args){
        
        ArrayList<Integer> cardNumber = new ArrayList<Integer>();
        
       
        Scanner inputCollector = new Scanner(System.in);
        
        System.out.println("Enter Digit:");
        String userInput = inputCollector.nextLine();
        
//        for (int ){
//
//            cardNumber.add(Integer.parseInt(converter);
//        }
        
//        String typeConfirmation = getTypeOfCreditCard(cardNumber);
//        int cardLength   =  getLengthOfCreditCard(cardNumber);
//
//
//
    
    
    }
}
