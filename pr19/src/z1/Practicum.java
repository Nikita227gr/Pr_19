package z1;

import java.io.Console;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class Practicum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Введите путь к файлу/директории: ");
            String enteredPath = scanner.nextLine();
            Path path = Paths.get(enteredPath); // создайте переменную пути
            if (!Files.exists(path)) { // проверьте, не ошибся ли пользователь
                System.out.println("Введённый путь не существует.");
                continue;
            }
            printMenu();
            String command = scanner.nextLine();
            switch (command) {
                case "exit":
                    System.out.println("Выход.");
                    System.exit(0); // пользователь хочет найти выход, выход есть всегда
                    break;
                case "ls":
                    try {
                        for (String element : path.toFile().list()) {
                            System.out.println(element);
                        }
                    } catch (Exception e) {
                        System.out.println("Произошла ошибка при запросе содержимого директории.");
                        e.printStackTrace();
                    }
                    break;

                case "mkdir":
                    try {
                        System.out.println("Введите название директории");
                        Files.createDirectory(path.resolve(scanner.nextLine()));
                        System.out.println("Директория успешно создана.");
                    } catch (IOException e) {
                        System.out.println("Произошла ошибка при создании директории.");
                        e.printStackTrace();
                    }
                    break;
                case "touch":
                    try {
                        System.out.println("Введите название файла");
                        Files.createFile(path.resolve(scanner.nextLine()));
                        System.out.println("Файл успешно создан.");
                    } catch (IOException e) {
                        System.out.println("Произошла ошибка при создании файла.");
                        e.printStackTrace();
                    }
                    break;
                case "rename":
                    System.out.println("Введите имя файла/директории: ");
                    Path oldPath = path.resolve(scanner.nextLine());
                    System.out.println("Введите новое имя файла/директории: ");
                    Path newPath = path.resolve(scanner.nextLine());
                    try {
                        Files.move(oldPath, newPath, StandardCopyOption.REPLACE_EXISTING);
                    } catch (IOException e) {
                        System.out.println("Произошла ошибка при переименовании файла/директории.");
                        e.printStackTrace();
                    }
                    break;
                case "rm_file":
                    System.out.println("Введите имя файла для удаления: ");
                    Path filePath = path.resolve(scanner.nextLine());
                    if (!Files.exists(filePath)) {
                        System.out.println("Файл с таким именем не существует.");
                        break;
                    }
                    try {
                        if (!Files.isDirectory(filePath)) {
                            Files.delete(filePath);
                            System.out.println("Файл успешно удален.");
                        } else {
                            System.out.println("С помощью этой команды можно удалить только файл!");
                        }
                    } catch (IOException e) {
                        System.out.println("Произошла ошибка при удалении файла.");
                        e.printStackTrace();
                    }
                    break;
                default:
                    System.out.println("Извините, такой команды пока нет.");
            }

        }
    }

    public static void printMenu() {
        System.out.println("Что вы хотите сделать? ");
        System.out.println("ls - посмотреть содержимое директории.");
        System.out.println("mkdir - создать директорию.");
        System.out.println("touch - создать файл.");
        System.out.println("rename - переименовать директорию/файл.");
        System.out.println("rm_file - удалить файл.");
        System.out.println("exit - выход.");
    }

}
