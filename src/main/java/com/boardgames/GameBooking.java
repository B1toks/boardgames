package com.boardgames;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/*
  Колекція, в якій зберігається документ бази даних MongoDB, що представляє рядок таблиці
  «Облік бронювання ігор та кількості гравців» пункту прокату настільних ігор.
  Поля класу відповідають заголовкам CSV-файлу bookings.csv.
*/
@Document(collection = "boardgames")
public class GameBooking {
    @Id
    private String id;
    private String bookingNumber;
    private String sessionDate;
    private String visitor;
    private String game;
    private String minAge;
    private String publisher;
    private String publisherCity;
    private String players;
    private String gameMechanics;

    public GameBooking(String bookingNumber, String sessionDate, String visitor, String game, String minAge,
                       String publisher, String publisherCity, String players, String gameMechanics) {
        this.bookingNumber = bookingNumber;
        this.sessionDate = sessionDate;
        this.visitor = visitor;
        this.game = game;
        this.minAge = minAge;
        this.publisher = publisher;
        this.publisherCity = publisherCity;
        this.players = players;
        this.gameMechanics = gameMechanics;
    }

    public String toString() {
        return "GameBooking {" +
                " id=\"" + id + "\"\n" +
                " bookingNumber=\"" + bookingNumber + "\"\n" +
                " sessionDate=\"" + sessionDate + "\"\n" +
                " visitor=\"" + visitor + "\"\n" +
                " game=\"" + game + "\"\n" +
                " minAge=\"" + minAge + "\"\n" +
                " publisher=\"" + publisher + "\"\n" +
                " publisherCity=\"" + publisherCity + "\"\n" +
                " players=\"" + players + "\"\n" +
                " gameMechanics=\"" + gameMechanics + "\"\n" +
                "}";
    }
}
