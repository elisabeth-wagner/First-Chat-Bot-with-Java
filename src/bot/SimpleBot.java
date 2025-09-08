package bot;

import java.util.Scanner;

public class SimpleBot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        bot.Functions.greening("Booty", 2025);
        bot.Functions.remindName();
        bot.Functions.guessAge();
        bot.Functions.count();
        bot.Functions.quizz();


    }
}
    	
    	/*
    	// teil 1
    	System.out.println("Hello! My name is Botty.");
    	System.out.println("I was created in 2025.");
    	
    	// teil 2
    	System.out.println("Please, remind me your name.");
    	String userName = scanner.nextLine();
    	System.out.printf("What a great name you have, %s!\n", userName);
    	
    	// teil 3, 4
    	System.out.println("Let me guess your age.");
    	System.out.println("Enter remainders of dividing your age by 3, 5 and 7.");
    	int remainder3 = scanner.nextInt();
    	int remainder5 = scanner.nextInt();
    	int remainder7 = scanner.nextInt();
    	int age =  (remainder3 * 70 + remainder5 * 21 + remainder7 * 15) % 105;
    	System.out.printf("Your age is %d; that's a good time to start programming!\n", age);
    	System.out.println("Now I will prove to you that I can count to any number you want.");
    	int number = scanner.nextInt();
    	
    	for (int i = 0; i <= number; i++) {
    	System.out.println(i + "!");
    	}
    	System.out.println("Completed, have a nice day!");
    	
    	// teil 5
    	System.out.println("Let's test your programming knowledge.");
    	String question1 = "Why do we use methods?\n"
				 + "1. To repeat a statement multiple times.\n"
				 + "2. To decompose a program into several small subroutines.\n"
				 + "3. To determine the execution time of a program.\n"
				 + "4. To interrupt the execution of a program.";
    	System.out.println(question1);
    	boolean quizz = true;
    	while (quizz) {
    	    	int answer1 = scanner.nextInt();
    	if (answer1 == 2) {
    			System.out.println("Congratulations, have a nice day!");
    			quizz = false;
    		} else {
    			System.out.println("Please, try again.");
    		}
    	}
    	
    }
    */
