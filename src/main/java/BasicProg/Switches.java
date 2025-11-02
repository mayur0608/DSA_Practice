package BasicProg;

import java.util.Scanner;

public class Switches {

    public static void main(String[] args) {
        System.out.println("Enter the fruit name");
        Scanner in = new Scanner(System.in);
        String fruit = in.next();
        switch (fruit) {
            case "mango":
                System.out.println("king of fruits");
                break;

            case "mangoes":
                System.out.println("king of fruits more");
                break;


            case "banana":
                System.out.println("Yellow");
                break;

            default:
                System.out.println("don't know");


        }
    }
}
