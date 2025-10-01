package com.pluralsight;
import java.util.Scanner;

public class FullNameParser {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        //get users name
        System.out.print("What is your name?: ");
        String fullName = scanner.nextLine().trim();
        String[] arrayName = fullName.split("\\s+");
        String firstName = arrayName[0];
        String middleName;
        String lastName;

        if(arrayName.length == 2) {
            middleName = "";
            lastName = arrayName[1];
        }
        else{
            middleName = arrayName[1];
            lastName = arrayName[2];
        }

        System.out.printf("Your first name is: %s\nYour middle name is: %s\nYour last name is: %s", firstName, middleName, lastName);

    }
}
