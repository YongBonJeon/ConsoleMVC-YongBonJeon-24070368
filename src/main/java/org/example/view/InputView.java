package org.example.view;

import java.util.Scanner;

public class InputView {
    private final Scanner scanner = new Scanner(System.in);

    public String readCommand() {
        System.out.print("> ");
        return scanner.nextLine().trim();
    }

    public String readTitle() {
        System.out.print("할일 제목: ");
        return scanner.nextLine().trim();
    }

    public int readId() {
        System.out.print("번호: ");
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
