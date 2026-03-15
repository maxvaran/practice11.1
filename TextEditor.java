import java.io.*;
import java.util.Scanner;

public class TextEditor {

    static Scanner scanner = new Scanner(System.in);
    static String fileName = "text.txt";

    public static void main(String[] args) {

        while (true) {
            menu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.println("Запис до файлу:");
                writeFile();
            } else if (choice == 2) {
                System.out.println("Вміст файлу:");
                readFile();
            } else if (choice == 3) {
                System.out.println("Вихід");
                break;
            } else {
                System.out.println("Невірний вибір");
            }
        }
    }

    static void menu() {
        System.out.println();
        System.out.println("1. Записати до файлу");
        System.out.println("2. Прочитати файл");
        System.out.println("3. Вийти");
        System.out.print("Ваш вибір: ");
    }

    static void writeFile() {
        try {
            FileWriter writer = new FileWriter(fileName, true);
            String text = scanner.nextLine();
            writer.write(text + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Помилка запису");
        }
    }

    static void readFile() {
        try {
            File file = new File(fileName);
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                System.out.println(line);
            }

            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Файл не знайдено");
        }
    }
}