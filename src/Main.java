//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.

    Scanner input = new Scanner(System.in);

// Question 1
    //solve
    System.out.println("Enter two  number");
    double number1 = input.nextInt();
    double number2 = input.nextInt();

    System.out.println(number1 + " + " + number2 + " = " + (number1 + number2) );
    System.out.println(number1 + " - " + number2 + " = " + (number1 - number2) );
    System.out.println(number1 + " * " + number2 + " = " + (number1 * number2) );
    System.out.println(number1 + " / " + number2 + " = " + (number1 / number2) );
    System.out.println(number1 + " % " + number2 + " = " + (number1 % number2) );

// End of question 1


    //Question 2
//solve

    System.out.println("Enter number for multiplication table");

int number = input.nextInt();

for(int i =1; i<=10;i++){
    System.out.println(number + " * " + i + " = " + (number * i));
}

//End of question 2


    //Question  3
    System.out.println("Enter radius");
    double radius = input.nextDouble();

    System.out.println(2 * 3.14 * radius);

    //End of question  3

    //Question  4

    //solve
    System.out.println("Enter integers numbers to the count of numbers to calculate the average and if you finish enter 0 for stop");




    int nums = 0;
    nums = input.nextInt();
    int i =0;
    double numbersSum = 0;

    for( i = 0; nums != 0; i++){

        numbersSum = numbersSum + nums;
        nums = input.nextInt();
    }

    System.out.println("The average of your numbers: " + numbersSum / i);





//End of question  4


    //Question 5
//solve


    System.out.println("Enter three numbers");
    System.out.println("Enter the first Number");
    int number1_1 = input.nextInt();
    System.out.println("Enter the second Number");
    int number2 = input.nextInt();
    System.out.println("Enter the third Number");
    int number3 = input.nextInt();
 int sumOfNumber1and2 = 0;
    sumOfNumber1and2 = number1_1 + number2;

    if(sumOfNumber1and2 == number3){
        System.out.println("The sums of number " + number1 + " and " + number2 + " are equal the third number: " +  number3);
        System.out.println("The result is: true" );
    }
else{
        System.out.println("The result are: false");
    }

    //End of Question 5


    //Question 6




    System.out.println("Enter your word");
    String UserWord = input.nextLine();
StringBuilder sb = new StringBuilder();


    for(int i=0; i < UserWord.length();i--){
        System.out.println(sb.charAt());
        System.out.println(sb.toString(UserWord));

    }

    //End of question 6


//Question 7
//solve


    System.out.println("Enter number to check it is even or odd");
int numberCheck = input.nextInt();

if(numberCheck % 2 == 0){
    System.out.println("The number " + numberCheck + " are even");
}
else{
    System.out.println("The number " + numberCheck + " are odd");
}
    //End of question 7


    //Qestion 8

    //solve


    System.out.println("Enter temratures in Centigrade to converted to Fahrenheit");
    double Centigrade = input.nextInt();

    System.out.println("Temperature in Fahrenheit is: " + (Centigrade * 9/5 + 32));

//End of question 8


    //Qestion 9

    //ssssssssssssssssssssssssssssssss


    //End of question 9



//Qestion 10
    //solve

    System.out.println("Enter the Width and Height to calculate area and perimeter of a rectangle.");

    System.out.println("Enter the Width");

    double width = input.nextDouble();

    System.out.println("Enter the Height");

    double height = input.nextDouble();

    System.out.println("Area is: " + (width * height));
    System.out.println("Area is: " + ( 2 * (width + height) ));


    //End of question 10


    //Question 11
    //solve


    System.out.println("Enter two integer to compare");

    System.out.println("Enter first number");
    int firstNumber = input.nextInt();

    System.out.println("Enter second number");
    int secondNumber = input.nextInt();

if(firstNumber != secondNumber){
    System.out.println(firstNumber + " != " + secondNumber);
}
else{
    System.out.println(firstNumber + " = " + secondNumber);
}

    if(firstNumber < secondNumber){
        System.out.println(firstNumber + " < " + secondNumber);
    }
    else{
        System.out.println(firstNumber + " not smaller than " + secondNumber);
    }

    if(firstNumber <= secondNumber){
        System.out.println(firstNumber + " <= " + secondNumber);
    }
    else{
        System.out.println(firstNumber + " not smaller than or equal " + secondNumber);
    }

    //End of question 11


    //Question 12
//solve

    System.out.println("Enter second to convert to hours");
    System.out.println("Enter seconds");
    long second = input.nextLong();

    System.out.println(second / 3600);

//End of question 12



//Question 13
//solve

    System.out.println("Enter four integers to check are equal or not");

    System.out.println("Enter first number");
    int first_number = input.nextInt();

    System.out.println("Enter second number");
    int second_number = input.nextInt();

    System.out.println("Enter third number");
    int third_number = input.nextInt();

    System.out.println("Enter fourth number");
    int fourth_number = input.nextInt();


    if(first_number == second_number && third_number == fourth_number && first_number == third_number && second_number == fourth_number){
        System.out.println("The numbers are equal");
    }
else{
        System.out.println("The numbers are not equal");
    }


//End of question 13


    //Question 14
//solve

    System.out.println("Enter integer number to check type of number (negative , zero , positive");
    int checkNumber1 = input.nextInt();

    if(checkNumber1 < 0){
        System.out.println("Number is negative");
    } else if (checkNumber1 == 0) {
        System.out.println("Number is Zero");

    }
    else if(checkNumber1 > 0){
        System.out.println("The number is positive");

    }
else{
        System.out.println("Invalid input");
    }


    //End of question 14

//Question 15

//not
    System.out.println(" display the count of positive, negative and zeros entered");




    int nums = 0;
    nums = input.nextInt();
    int positve_count =0;
    double numbersSum = 0;

    double numbers = 0;

    int Zero_count =0;

    //counter
    int negative_count =0;
    int Zero_counter  =0;
            int negative_counter = 0;


    int positve_counter = 0;







    if(nums > 0) {
        for (positve_count = 0; nums != -1; positve_count++) {

            positve_counter = positve_count + 1;
            nums = input.nextInt();
        }

    } else if (nums == 0) {
        for (Zero_count = 0; nums != -1; Zero_count++) {


            nums = input.nextInt();
        }
    }
    else if (nums < -1) {
        for (negative_count = 0; nums != -1; negative_count++) {


            nums = input.nextInt();
        }

    }


    System.out.println("number of positive: " + positve_counter);
    System.out.println("number of Zero: " + Zero_counter);
    System.out.println("number of negative: " + negative_counter);


//End of question 15



    //Question 16



    //End of question 16


    //Question 17
//solve


    System.out.println("Enter numbers and stop to end program");

    int nums = input.nextInt();

    int large_number = 0;
    int small_number = input.nextInt();

    int i =0;



    for( i = 0; nums != 0; i++) {
        if (nums > large_number) {
            large_number = nums;


        } else if (nums < small_number) {
            small_number = nums;
        }
        nums = input.nextInt();
    }

    System.out.println("The large number: " + large_number);
    System.out.println("The small number: " + small_number);

    //End of question 17





//question 18



//End of question 18



}   // End program
