package com.boardgames;

import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * Репозиторій Spring Data MongoDB для документів {@link GameBooking} колекції "boardgames".
 * Методи saveAll(), findAll(), deleteAll() та інші успадковано від MongoRepository.
 */
public interface GameBookingRepository extends MongoRepository<GameBooking, String> {
}
