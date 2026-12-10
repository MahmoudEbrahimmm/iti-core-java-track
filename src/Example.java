package src;

import java.util.Scanner;

public class Example {
public static void main(String[] args) {
    // int myChar = 65;
    // System.out.println(myChar);
    // System.out.println((char)myChar);

    // Ternary Operator
    // int myVar = 10;
    // String result = myVar <= 8 ? "Msh Wow" : "WoW";
    // System.out.println(result);

    // Scanner input = new  Scanner(System.in);
    // String names = input.next();

    // switch(names){
    //     case "Ali","Mosatafa","Ahmed" -> System.out.println("My name is :(");
    //     case "Mahmoud" -> System.out.println("He is: ");
    //     default -> System.out.println("Hamada");
    // }

    // for (int i = 0; i <= 6; i++) {
    //     System.out.println(i);
    // }

    // for loop
    // for (char myChar = 'A'; myChar < 'Z'; myChar++) {
    //     System.out.println(myChar);
    // }

    for (int i = 0; i < 6; i++) {
        if (i == 4) {
            System.out.println("WoW");
            //break;
            continue;
        }
        System.out.println("i: " + i);
    }
}

}