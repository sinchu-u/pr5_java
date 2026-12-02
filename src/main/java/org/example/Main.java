package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TestFinder testFinder = new TestFinder();
        Scanner input = new Scanner(System.in);

        System.out.println("Введіть рядок для аналізу: ");
        String str = input.nextLine();

        TestFinder.State state = testFinder.find(str);
        System.out.println("Результат для рядку \"" + str + "\" -> " + state);
    }
}
