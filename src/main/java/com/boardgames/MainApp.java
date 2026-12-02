package com.boardgames;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Головний клас програми — клієнта бази даних boardgames (пункт прокату настільних ігор).
 *
 * <p>Програма використовує ORM-фреймворк Hibernate (реалізацію Java Persistence API) і JDBC-драйвер PostgreSQL:
 * <ul>
 *   <li>під час створення фабрики сесій Hibernate видаляє й заново створює таблиці бази (hbm2ddl.auto = create);</li>
 *   <li>перша транзакція додає всі записи початкової таблиці до таблиць publisher, visitor, mechanic, game,
 *       game_mechanic, booking і booking_game;</li>
 *   <li>друга транзакція виконує HQL-запит і виводить рядки початкової таблиці в першій нормальній формі
 *       ({@link BookingInfoDTO}).</li>
 * </ul>
 *
 * <p>Пароль до бази даних береться зі змінної середовища DB_PASSWORD (ім'я користувача — з DB_USER, якщо задано),
 * щоб не зберігати його у файлі hibernate.cfg.xml у репозиторії.
 *
 * @see Publisher
 * @see Visitor
 * @see Mechanic
 * @see Game
 * @see GameMechanic
 * @see Booking
 * @see BookingGame
 * @see BookingInfoDTO
 */
public class MainApp {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public static void main(String[] args) {
        // Вивід українських символів у UTF-8 незалежно від кодування консолі Windows
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));

        // Створення фабрики сесій Hibernate
        Configuration configuration = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Publisher.class)
                .addAnnotatedClass(Visitor.class)
                .addAnnotatedClass(Mechanic.class)
                .addAnnotatedClass(Game.class)
                .addAnnotatedClass(GameMechanic.class)
                .addAnnotatedClass(Booking.class)
                .addAnnotatedClass(BookingGame.class);
        String dbUser = System.getenv("DB_USER");
        if (dbUser != null && !dbUser.isBlank()) {
            configuration.setProperty("hibernate.connection.username", dbUser);
        }
        String dbPassword = System.getenv("DB_PASSWORD");
        if (dbPassword != null && !dbPassword.isBlank()) {
            configuration.setProperty("hibernate.connection.password", dbPassword);
        }
        SessionFactory factory = configuration.buildSessionFactory();

        // Перша транзакція: додавання даних початкової таблиці
        try (Session session = factory.openSession()) {
            session.beginTransaction();

            // 1. Довідник видавців (на нього посилається game)
            Publisher cityGame = new Publisher(1, "Міська гра", "Львів");
            Publisher boardGameHouse = new Publisher(2, "Дім настільних ігор", "Київ");
            session.save(cityGame);
            session.save(boardGameHouse);

            // 2. Довідник відвідувачів (на нього посилається booking)
            Visitor daryna = new Visitor(1, "Дарина Коваль");
            Visitor ostap = new Visitor(2, "Остап Левченко");
            Visitor mariia = new Visitor(3, "Марія Руденко");
            session.save(daryna);
            session.save(ostap);
            session.save(mariia);

            // 3. Довідник механік (на нього посилається game_mechanic)
            Mechanic tilePlacement = new Mechanic(1, "Викладання плиток");
            Mechanic areaControl = new Mechanic(2, "Контроль території");
            Mechanic associations = new Mechanic(3, "Асоціації");
            Mechanic teamPlay = new Mechanic(4, "Командна гра");
            Mechanic routeBuilding = new Mechanic(5, "Побудова маршрутів");
            Mechanic setCollection = new Mechanic(6, "Збирання наборів");
            Mechanic deduction = new Mechanic(7, "Дедукція");
            Mechanic treasureHunt = new Mechanic(8, "Пошук скарбів");
            for (Mechanic m : List.of(tilePlacement, areaControl, associations, teamPlay,
                    routeBuilding, setCollection, deduction, treasureHunt)) {
                session.save(m);
            }

            // 4. Ігри (посилаються на видавця)
            Game carcassonne = new Game(1, "Каркассон", 7, cityGame);
            Game codenames = new Game(2, "Кодові імена", 10, boardGameHouse);
            Game ticketToRide = new Game(3, "Квиток на потяг", 8, cityGame);
            Game treasureIsland = new Game(4, "Острів скарбів", 8, boardGameHouse);
            session.save(carcassonne);
            session.save(codenames);
            session.save(ticketToRide);
            session.save(treasureIsland);

            // 5. Механіки ігор — зв'язок «багато до багатьох» (по одній механіці в записі, 1НФ)
            session.save(new GameMechanic(carcassonne, tilePlacement));
            session.save(new GameMechanic(carcassonne, areaControl));
            session.save(new GameMechanic(codenames, associations));
            session.save(new GameMechanic(codenames, teamPlay));
            session.save(new GameMechanic(ticketToRide, routeBuilding));
            session.save(new GameMechanic(ticketToRide, setCollection));
            session.save(new GameMechanic(treasureIsland, deduction));
            session.save(new GameMechanic(treasureIsland, treasureHunt));

            // 6. Бронювання (посилаються на відвідувача)
            Booking b501 = new Booking(501, LocalDate.of(2026, 9, 2), daryna);
            Booking b502 = new Booking(502, LocalDate.of(2026, 9, 3), ostap);
            Booking b503 = new Booking(503, LocalDate.of(2026, 9, 5), daryna);
            Booking b504 = new Booking(504, LocalDate.of(2026, 9, 7), mariia);
            Booking b505 = new Booking(505, LocalDate.of(2026, 9, 9), ostap);
            for (Booking b : List.of(b501, b502, b503, b504, b505)) {
                session.save(b);
            }

            // 7. Ігри в бронюваннях з кількістю гравців (посилаються на бронювання і гру)
            session.save(new BookingGame(b501, carcassonne, 4));
            session.save(new BookingGame(b501, codenames, 6));
            session.save(new BookingGame(b501, treasureIsland, 3));
            session.save(new BookingGame(b502, codenames, 3));
            session.save(new BookingGame(b502, ticketToRide, 4));
            session.save(new BookingGame(b503, carcassonne, 5));
            session.save(new BookingGame(b503, codenames, 4));
            session.save(new BookingGame(b503, treasureIsland, 4));
            session.save(new BookingGame(b504, ticketToRide, 6));
            session.save(new BookingGame(b504, treasureIsland, 3));
            session.save(new BookingGame(b505, carcassonne, 4));
            session.save(new BookingGame(b505, ticketToRide, 5));

            // Підтвердження транзакції
            session.getTransaction().commit();
            System.out.println("Дані успішно збережено!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Друга транзакція: отримання початкової таблиці в першій нормальній формі
        try (Session session = factory.openSession()) {
            session.beginTransaction();

            String hql = "SELECT new com.boardgames.BookingInfoDTO(" +
                    "b.bookingNumber, b.sessionDate, v.fullName, " +
                    "g.title, g.minAge, p.publisherName, p.city, " +
                    "bg.playersCount, m.mechanicName) " +
                    "FROM BookingGame bg " +
                    "JOIN bg.booking b " +
                    "JOIN b.visitor v " +
                    "JOIN bg.game g " +
                    "JOIN g.publisher p " +
                    "JOIN g.gameMechanics gm " +
                    "JOIN gm.mechanic m " +
                    "ORDER BY b.bookingNumber, g.title, m.mechanicId";

            List<BookingInfoDTO> results = session.createQuery(hql, BookingInfoDTO.class).getResultList();

            // Вивід рядків початкової таблиці в 1НФ
            for (BookingInfoDTO info : results) {
                System.out.println("Номер бронювання: " + info.getBookingNumber());
                System.out.println("Дата сеансу: " + info.getSessionDate().format(DATE_FORMAT));
                System.out.println("Відвідувач: " + info.getVisitorName());
                System.out.println("Гра: " + info.getGameTitle());
                System.out.println("Вік від, років: " + info.getMinAge());
                System.out.println("Видавець: " + info.getPublisherName());
                System.out.println("Місто видавця: " + info.getPublisherCity());
                System.out.println("Гравців: " + info.getPlayersCount());
                System.out.println("Механіка гри: " + info.getMechanicName());
                System.out.println("--------------------------------------------------");
            }
            System.out.println("Отримано рядків початкової таблиці в 1НФ: " + results.size());

            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            factory.close();
        }
    }
}
