package uz.imaan;

import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);

        ArrayList <String> names = new ArrayList<>();

        System.out.println(" Ismlarni kiriting ");
        for (int i = 0; i < 5 ; i ++) {
            names.add(scanner.nextLine());
        }

        ArrayList < String > newName = new ArrayList<>();

        System.out.println(" qo'shmoqchi bolgan ismni kiriting : ");
        for (int i = 5; i < 6; i++) {
            newName.add(scanner.nextLine());
        }

        System.out.println(names);
        System.out.println(newName);



    }
}