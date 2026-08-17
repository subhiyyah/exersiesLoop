import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //ex 1
        //write a program that prints the number form 1 to 100 such that
        //if the number is a multple of 3 ,you need to print fizz ihntead of that number
        //if the number is a multple of both 3 and 5 you need to print FizzBuzz

        for (int i = 1; i <= 100; i++) {
            System.out.println(i);
            if (i % 3 == 0 && i % 5==0) {
                System.out.println("Fizz Buzz");
                continue;


            }else if (i % 3 == 0) {
                System.out.println("Fizz ");
            }else if(i % 5 == 0) {
                System.out.println("Buzz");
            }

        }


        //ex2 write a java program to reverse a string
//        int count=0;
//        System.out.println("enter the story to reverse");
//        String story=input.nextLine();
//        count = story.length() - 1;
//        for(int i=0;i<=story.length()-1;i++) {
//
//           int re=count-i;
//            System.out.print(story.charAt(re));
//
//
//
//
//
//        }
        //ex 3 write a program to find the factorial value of any number entered through the keyboard

//         System.out.println("enter the number to be a factorial");
//         int num=input.nextInt();
//         int fac=1;
//
//         int i=1;
//         while(num!=0) {
//             fac=fac*i;
//             i++;
//             num--;
//         }System.out.println(fac);

        //ex4  two numbers are entered through the keyboard write a program to find the value of one number raised to the power of another
//        System.out.println("enter two number");
//        int num1=input.nextInt();
//        int num2=input.nextInt();
//        int pow=1;
//        for(int i =0;i<num2;i++){
//            pow=num1*num1;
//            num2--;
//            System.out.println(pow);

        //ex 5
        //ex write a program that reads a set of integers and then prints the sum of the even and odd integers
//        System.out.println("hello");
//        int num=0;
//        int sumEven=0;
//        int sumOdd=0;
//        int num2=0;
//        do{
//            System.out.println(" enter the number , when you want to stop insert -1");
//             num2=input.nextInt();
//            if(num2%2==0) {
//                sumEven = num2 + sumEven;
//            }else if (num2%2 !=0){
//                sumOdd=num2+sumOdd;
//            }
//
//        }while(num2!=-1);
//        System.out.println("sum evern is "+ sumEven);
//        System.out.println("sum odd is "+ sumOdd);

        //ex6
        //write a program that prompts the use to input a positive integer it should then output a message indicating whether the number is prime number
//        System.out.println("enter the number ");
//        int number = input.nextInt();
//        if (number >= 1) {
//            if (number == 2) {
//                System.out.println(" prime number " + number);
//            } else if (number == 3) {
//                System.out.println("prime number  " + 3);
//            } else if (number % 2 != 0 && number % 3 != 0) {
//                System.out.println("prime number " + number);
//
//
//            } else {
//                System.out.println("not a prime number " + number);
//            }
//        }
        //ex 6 in anther way to solve problem
//        int n;
//        System.out.println("enter the number");
//        n = input.nextInt();
//        for (int i = 2; i <= n; i++) {
//            if (n % i == 0) {
//                System.out.println("not a prime number");
//                break;
//            }
//                else if (n%i!=0){
//                    System.out.println("a prime number");
//                    break;
//
//
//            }
//
//        }
//
//        }
        //ex7
        //use a for loop to print heading for four weeks then use another for llp to print the days for each week
//        int week=4;
//        int day=1;
//        for(int i =1;i<=week;i++){
//            System.out.println("week "+ i);
//            for(int j=1;j<=7;j++){
//                System.out.println(" day is " +j);
//            }
//
//    }

        //ex8
        //write a program that check if the word is a palindrome or not if its is the same if we start reading it  from let to right or right to left
//        System.out.println("enter the word");
//        String word=input.nextLine();
//        int count=word.length()-1;
//        int count2=0;
//        for(int i=0;i<=word.length()-1;i++){
//            int re=count-1;
//            int normal=count2+1;
//        if(word.charAt(re)==word.charAt(normal)&&count2!=word.length()){
//
//            if(i==word.length()-1) {
//                System.out.println("it is a palindrome");
//            }
//        }else {
//            System.out.println("not a plaindrome");
//        }
    }
}

