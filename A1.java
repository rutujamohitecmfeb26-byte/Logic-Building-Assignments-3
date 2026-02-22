import java.util.Scanner;
class SumProgram {

   
    int sumOfTwoNumbers(int num1, int num2) {
        int sum = num1 + num2;
        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter first number: ");
        int number1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int number2 = sc.nextInt();

        
        int result = sumOfTwoNumbers(number1, number2);

        
        System.out.println("Sum = " + result);

        sc.close();
    }
}