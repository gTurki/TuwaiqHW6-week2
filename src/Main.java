import java.text.ParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    // Solution for Q1
    public static void solution1(Scanner input) {
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 1");
        System.out.println("<=========================================>");


        try {
            System.out.print("Please enter the 1st number: ");
            int firstNumQ1 = input.nextInt();

            System.out.print("Please enter the 2nd number: ");
            int secondNumQ1 = input.nextInt();

            System.out.println(firstNumQ1 + " + " + secondNumQ1 + " = " + (firstNumQ1 + secondNumQ1));
            System.out.println(firstNumQ1 + " - " + secondNumQ1 + " = " + (firstNumQ1 - secondNumQ1));
            System.out.println(firstNumQ1 + " x " + secondNumQ1 + " = " + (firstNumQ1 * secondNumQ1));
            System.out.println(firstNumQ1 + " / " + secondNumQ1 + " = " + (firstNumQ1 / secondNumQ1));
            System.out.println(firstNumQ1 + " mod " + secondNumQ1 + " = " + (firstNumQ1 % secondNumQ1));

        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");
            input.nextLine(); // to remove the invalid token in the buffer

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                               "\nOriginal Exception message: " + e.getMessage());
        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }

    }

    //Solution for Q2
    public static void solution2(Scanner input) throws Exception {
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 2");
        System.out.println("<=========================================>");

        System.out.print("Please enter a number: ");
        int numForQ2 = input.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(numForQ2 + " x " + i + " = " + (numForQ2 * i));
        }
    }

    // Solution for Q3
    public static void solution3(Scanner input) {
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 3");
        System.out.println("<=========================================>");

        try {
            System.out.print("Enter the area of the circle: ");
            float radius = input.nextFloat();
            float radiusSquared = radius * radius;

            System.out.println("Area is = " + (2 * 3.14 * radius));
            System.out.println("Parameter is = " + (3.14 * radiusSquared));

        } catch (InputMismatchException e) {
            System.out.println("Only Integers allowed here");
            input.nextLine(); // to remove the invalid token in the buffer

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }
    }

    // Solution for Q4
    public static void solution4(Scanner input) {
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 4");
        System.out.println("<=========================================>");

        try {
            System.out.print("Enter the count of numbers: ");
            int numbersCountQ4 = input.nextInt();

            int counterForAverageQ4 = 0;
            float sumOfNumbersQ4 = 0;
            float averageQ4 = 0;

            if (numbersCountQ4 <= 0) {
                throw new IllegalArgumentException("Must be more than 0");
            }
            for (int i = 0; i < numbersCountQ4; i++) {
                System.out.print("Enter an integer: ");
                int inputInteger = input.nextInt();

                sumOfNumbersQ4 += inputInteger;
                counterForAverageQ4++;
            }

            averageQ4 = sumOfNumbersQ4 / counterForAverageQ4;

            System.out.println("The average is: " + averageQ4);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            input.nextLine();

        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");
            input.nextLine();

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }
    }

    // Solution for Q5
    public static void solution5(Scanner input) throws Exception{
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 5");
        System.out.println("<=========================================>");

        System.out.print("Input the first number: ");
        int firstInputQ5 = input.nextInt();

        System.out.print("Input the second number: ");
        int secondInputQ5 = input.nextInt();

        System.out.print("Input the third number: ");
        int thirdInputQ5 = input.nextInt();

        boolean sumIsEqualTo3rd = false;

        if (firstInputQ5 + secondInputQ5 == thirdInputQ5) {
            sumIsEqualTo3rd = true;
        }

        System.out.print("The result is: " + sumIsEqualTo3rd);
    }

    // Solution for Q6
    public static void solution6(Scanner input) {
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 6");
        System.out.println("<=========================================>");

        try {
            System.out.print("Input a word: ");
            String userInputQ6 = input.nextLine();

            for (int i = userInputQ6.length() - 1; i >= 0; i--) {
                System.out.print(userInputQ6.charAt(i));
            }
            System.out.println();

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }
    }

    // Solution for Q7
    public static void solution7(Scanner input) throws Exception{
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 7");
        System.out.println("<=========================================>");

        System.out.print("Enter a number: ");
        int userInputQ7 = input.nextInt();

        if (userInputQ7 == 0) {
            throw new Exception("Zero is not even nor odd");
        }

        if (userInputQ7 % 2 == 0) {
            System.out.println("The number is Even.");
        } else {
            System.out.println("The number is Odd.");
        }

    }

    // Solution for Q8
    public static void solution8(Scanner input) {
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 8");
        System.out.println("<=========================================>");

        try {
            System.out.print("Enter temperature in Centigrade: ");
            double centigradeInputQ8 = input.nextDouble();

            double toFahrenheit = (centigradeInputQ8 * 1.8) + 32;

            System.out.println("Temperature in Fahrenheit is: " + toFahrenheit);

        } catch (InputMismatchException e) {
            System.out.println("Only numbers allowed as inputs here");
            input.nextLine();

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }
    }

    // Solution for Q9
    public static void solution9(Scanner input) {
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 9");
        System.out.println("<=========================================>");

        try {
            System.out.print("Input a string: ");
            String stringInputQ9 = input.nextLine();

            System.out.print("Input a number: ");
            int userIndexAtQ9 = input.nextInt();

            while (userIndexAtQ9 >= stringInputQ9.length() || userIndexAtQ9 < 0) {
                System.out.println("You cant enter an index greater than the string length or less than zero!");
                System.out.print("Input a number: ");
                userIndexAtQ9 = input.nextInt();
            }
            System.out.println(stringInputQ9.charAt(userIndexAtQ9));

        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");
            input.nextLine();

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }
    }

    // Solution for Q10
    public static void solution10(Scanner input) {
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 10");
        System.out.println("<=========================================>");

        try {
            System.out.print("Enter the width of the rectangle: ");
            float widthQ10 = input.nextFloat();

            System.out.print("Enter the length of the rectangle: ");
            float heightQ10 = input.nextFloat();


            System.out.println("Area is " + heightQ10 + " * " + widthQ10 + " = " + (heightQ10 * widthQ10));
            System.out.println("Parameter is 2 * (" + heightQ10 + " + " + widthQ10 + ") = " + (2 * (widthQ10 + heightQ10)));

        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");
            input.nextLine();

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }
    }

    // Solution for Q11
    public static void solution11(Scanner input) throws Exception{
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 11");
        System.out.println("<=========================================>");

        System.out.print("Input first integer: ");
        int firstIntQ11 = input.nextInt();

        System.out.print("Input second integer: ");
        int secondIntQ11 = input.nextInt();

        if (firstIntQ11 != secondIntQ11)
            System.out.println(firstIntQ11 + " != " + secondIntQ11);
        if (firstIntQ11 == secondIntQ11)
            System.out.println(firstIntQ11 + " = " + secondIntQ11);
        if (firstIntQ11 > secondIntQ11)
            System.out.println(firstIntQ11 + " > " + secondIntQ11);
        if (firstIntQ11 >= secondIntQ11)
            System.out.println(firstIntQ11 + " >= " + secondIntQ11);
        if (firstIntQ11 < secondIntQ11)
            System.out.println(firstIntQ11 + " < " + secondIntQ11);
        if (firstIntQ11 <= secondIntQ11)
            System.out.println(firstIntQ11 + " <= " + secondIntQ11);
    }

    // Solution for Q12
    public static void solution12(Scanner input) {
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 12");
        System.out.println("<=========================================>");

        try {
            System.out.print("Input seconds: ");
            int secondsInputQ12 = input.nextInt();

            int hours = secondsInputQ12 / 3600;
            secondsInputQ12 %= 3600;

            int minutes = secondsInputQ12 / 60;
            secondsInputQ12 %= 60;

            int seconds = secondsInputQ12;

            System.out.println(hours + ":" + minutes + ":" + seconds);

        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");
            input.nextLine();

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }
    }

    // Solution for Q13
    public static void solution13(Scanner input) throws Exception {
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 13");
        System.out.println("<=========================================>");

        System.out.print("Input first number: ");
        int firstNumQ13 = input.nextInt();

        System.out.print("Input second number: ");
        int secondNumQ13 = input.nextInt();

        System.out.print("Input third number: ");
        int thirdNumQ13 = input.nextInt();

        System.out.print("Input fourth number: ");
        int fourthNumQ13 = input.nextInt();

        if ( (firstNumQ13 == secondNumQ13) && (firstNumQ13 == thirdNumQ13) && (firstNumQ13 == fourthNumQ13) ) {
            System.out.println("Numbers are equal!");
        } else {
            System.out.println("Numbers are not equal!");
        }
    }

    // Solution for Q14
    public static void solution14(Scanner input) {
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 14");
        System.out.println("<=========================================>");

        try {
            System.out.print("Enter a number: ");
            int integerToCheckQ14 = input.nextInt();

            if (integerToCheckQ14 > 0) {
                System.out.println("Number is positive");
            } else if (integerToCheckQ14 < 0) {
                System.out.println("Number is negative");
            } else {
                System.out.println("Number is zero");
            }

        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");
            input.nextLine();

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();

        } finally{
            System.out.println("Closed section, try-catch ended here.");
        }
    }

    // Solution for Q15
    public static void solution15(Scanner input) {
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 15");
        System.out.println("<=========================================>");

        int positiveCounter = 0;
        int negativeCounter = 0;
        int zerosCounter = 0;

        boolean isEnough = false;

        try {
            while (!isEnough) {
                System.out.print("Enter a number (Type -1 to stop): ");
                int userInputQ15 = input.nextInt();

                if (userInputQ15 == -1) {
                    isEnough = true;
                    break;
                }

                if (userInputQ15 > 0) {
                    positiveCounter++;
                } else if (userInputQ15 < 0) {
                    negativeCounter--;
                } else {
                    zerosCounter++;
                }

            }
        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");
            input.nextLine();

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }

        System.out.println(positiveCounter + " Positives");
        System.out.println(zerosCounter + " Zeros");
        System.out.println(-1 * negativeCounter + " Negatives");
    }

    // Solution for Q16
    public static void solution16(Scanner input) {
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 16");
        System.out.println("<=========================================>");

        try {
            System.out.print("Enter an integer to reverse: ");
            int userInputQ16 = input.nextInt();
            String holder = "" + userInputQ16 + "";

            for (int i = holder.length() - 1; i >= 0; i--) {
                System.out.print(holder.charAt(i));
            }
        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");
            input.nextLine();

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();

        } finally {
            System.out.println();
            System.out.println("Closed section, try-catch ended here.");
        }
    }

    // Solution for Q17
    public static void solution17(Scanner input) throws Exception{
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 17");
        System.out.println("<=========================================>");

        boolean isEnoughQ17 = false;

        int largest = -2147483648;
        int smallest = 2147483647;

        System.out.print("Enter a number (Type stop to stop): ");
        String userInputQ15 = input.nextLine();


        while (!isEnoughQ17) {


            if (userInputQ15.trim().equalsIgnoreCase("stop")) {
                isEnoughQ17 = true;
                break;
            }

            if (Integer.parseInt(userInputQ15) > largest) {
                largest = Integer.parseInt(userInputQ15);
            } else if (Integer.parseInt(userInputQ15) < smallest) {
                smallest = Integer.parseInt(userInputQ15);
            }

            System.out.print("Enter a number (Type stop to stop): ");
            userInputQ15 = input.nextLine();
        }
        System.out.println("The largest number is: " + largest);
        System.out.println("The smallest number is: " + smallest);
    }

    // Solution for Q18
    public static void solution18(Scanner input) throws Exception{
        System.out.println("\n<=========================================>");
        System.out.println("\t\t\t\tSolution 18");
        System.out.println("<=========================================>");

        System.out.print("Enter a string: ");
        String userInputQ18 = input.nextLine();

        System.out.print("Enter a character to look for: ");
        char userInput2Q18 = input.nextLine().charAt(0);



        int letterCounter = 0;

        for (int i = 0; i < userInputQ18.length(); i++) {
            if (userInputQ18.charAt(i) == userInput2Q18)
                letterCounter++;
        }

        System.out.println("Number of " + userInput2Q18 + "'s: " + letterCounter);

    }

    // Start the program
    public static void startProgram(Scanner input) {
        solution1(input);

        try {
            solution2(input);
        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");
            input.nextLine();

        }catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }

        solution3(input);

        solution4(input);

        try {
            solution5(input);
        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");
            input.nextLine();

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }

        solution6(input);

        try {
            solution7(input);
        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");
            input.nextLine();

        } catch (Exception e) {
            System.out.println(e.getMessage());
            input.nextLine();

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }

        solution8(input);

        solution9(input);

        solution10(input);

        try {
            solution11(input);
        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");
            input.nextLine();

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }

        solution12(input);

        try {
            solution13(input);
        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");
            input.nextLine();

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }

        solution14(input);

        solution15(input);

        solution16(input);

        try {
            solution17(input);
        } catch (NumberFormatException e) {
            System.out.println("Cant parse non numbers inputs");

        } catch (InputMismatchException e) {
            System.out.println("Only integers allowed as inputs here");

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());

        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }

        try {
            solution18(input);

        } catch (Exception e) {
            System.out.println("Backend Error - Please handle it properly" +
                    "\nOriginal Exception message: " + e.getMessage());
            input.nextLine();
        } finally {
            System.out.println("Closed section, try-catch ended here.");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        startProgram(input);  // just to make the main looks clean

    }
}