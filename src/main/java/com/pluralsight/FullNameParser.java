package com.pluralsight;
import java.util.Scanner;

public class FullNameParser {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        //get users name
        System.out.print("What is your name?: ");
        String fullName = scanner.nextLine().trim();
        String[] arrayName = fullName.split(" ");
        String firstName = arrayName[0];
        String middleName = arrayName[1];
        String lastName = arrayName[2];

        String fillPrintName = firstName;
        if(!middleName.isEmpty()){
            fillPrintName += " " + middleName;
        }
        if(!lastName.isEmpty()){
            fillPrintName += " " + lastName;
        }
        System.out.printf("Your first name is: %s\nYour middle name is: %s\nYour last name is: %s", firstName, middleName, lastName);

        //output
    }
}
