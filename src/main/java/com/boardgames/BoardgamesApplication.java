package com.boardgames;

import com.opencsv.CSVReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.nio.charset.StandardCharsets;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Додаток для редагування бази даних обліку бронювання настільних ігор та кількості гравців.
 *
 * @SpringBootApplication - анотація для позначення головного класу Spring Boot додатку.
 *
 * Клас реалізує CommandLineRunner для виконання коду після запуску додатку.
 *
 * Методи:
 * - main(String[] args): запускає додаток Spring Boot.
 * - run(String... args): метод, що виконується після запуску додатку. Виводить меню для користувача.
 * - addBookingsFromCsv(): додає бронювання ігор з CSV-файлу до бази даних.
 * - viewAllBookings(): виводить всі бронювання ігор з бази даних.
 * - dropAllBookings(): видаляє всі бронювання ігор з бази даних.
 *
 * Поля:
 * - gameBookingRepository: репозиторій для роботи з бронюваннями ігор.
 *
 * Використовує:
 * - Scanner для зчитування вводу користувача.
 * - CSVReader для зчитування даних з CSV-файлу.
 * - GameBooking для представлення документу бронювання гри.
 * - GameBookingRepository для взаємодії з базою даних.
 */
@SpringBootApplication
public class BoardgamesApplication implements CommandLineRunner {

    @Autowired
    private GameBookingRepository gameBookingRepository;

    public static void main(String[] args) {
        // Вивід українських символів у UTF-8 незалежно від кодування консолі Windows
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
        SpringApplication.run(BoardgamesApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        while (true) {
            System.out.println("1. Додати бронювання ігор з CSV-файлу");
            System.out.println("2. Подивитись бронювання ігор");
            System.out.println("3. Видалити бронювання ігор");
            System.out.println("4. Вихід");
            System.out.print("Введіть номер команди (1-4): ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            System.out.println(">>> Виконується команда " + choice);

            switch (choice) {
                case 1:
                    addBookingsFromCsv();
                    break;
                case 2:
                    viewAllBookings();
                    break;
                case 3:
                    dropAllBookings();
                    break;
                case 4:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Номер команди некоректний. Спробуй ще.");
            }
        }
    }

    private void addBookingsFromCsv() {
        try (CSVReader reader = new CSVReader(new InputStreamReader(getClass().getClassLoader().getResourceAsStream("bookings.csv"),
        StandardCharsets.UTF_8))) {
            List<String[]> records = reader.readAll();

            records.remove(0); // Видалити перший рядок з назвами стовпців

            List<GameBooking> bookingList = new ArrayList<>();
            for (String[] record : records) {
                GameBooking booking = new GameBooking(
                    record[0], // bookingNumber
                    record[1], // sessionDate
                    record[2], // visitor
                    record[3], // game
                    record[4], // minAge
                    record[5], // publisher
                    record[6], // publisherCity
                    record[7], // players
                    record[8]  // gameMechanics
                );

                bookingList.add(booking);
            }

            gameBookingRepository.saveAll(bookingList);
            System.out.println(bookingList.size() + " документів з рядками бронювання ігор завантажено з CSV.");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Не вдалось завантажити рядки бронювання ігор з CSV.");
        }
    }

    private void viewAllBookings() {
        List<GameBooking> bookings = gameBookingRepository.findAll();
        if (bookings.isEmpty()) {
            System.out.println("Документи з рядками бронювання ігор не знайдено.");
        } else {
            System.out.println("Знайдено " + bookings.size() + " документів бронювання ігор:");
            bookings.forEach(System.out::println);
        }
    }

    private void dropAllBookings() {
        gameBookingRepository.deleteAll();
        System.out.println("Бронювання ігор видалено.");
    }
}
