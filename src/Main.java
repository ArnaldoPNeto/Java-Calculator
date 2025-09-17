import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
     Scanner scanner =  new Scanner(System.in);

     double  Num1;
     double  Num2;
     char operator;
     double result =0;
     boolean validOperation = true;

     System.out.print("Enter First Number: ");
     Num1 = scanner.nextDouble();

     System.out.print("Enter an Operator(+,-,*,/,^)");
     operator = scanner.next().charAt(0);

     System.out.print("Enter second Number: ");
     Num2 = scanner.nextDouble();

     switch(operator){
         case '+' -> result = Num1 + Num2;
         case '-' -> result = Num1 - Num2;
         case '*' -> result = Num1 * Num2;
         case '/' -> {
             if(Num2 == 0){
                 System.out.println("can not divide by zero!!!!!!");
                 validOperation = false;
             }else{
                 result = Num1 / Num2;
             }
         }
         case '^' -> result = Math.pow(Num1, Num2);
         default -> {
             System.out.println("Invalid Operator");
         validOperation= false;
         }

     };
        if(validOperation == true){
            System.out.println("Operation Successful");
            System.out.println("The result is: " + result);
        }



    scanner.close();
    }
}