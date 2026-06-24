package edu.rutmiit.demo.events;

import java.time.LocalDate;

/**
 * Семейство событий, связанных с авторами.
 *
 * Аналогично BookEvent — sealed interface гарантирует полный перечень вариантов.
 * Десериализация по eventType, а не через Jackson-аннотации.
 */
public sealed interface ClientEvent {

    /**
     * Автор создан. Содержит основные атрибуты нового автора.
     */
    record Created(
            Long clientId,
            String firstName,
            String lastName,
            String fullName,
            String email,
            String phone,
            LocalDate birthDate,
            String bankAccount
    ) implements ClientEvent {}

    /**
     * Автор удалён. В нашей системе удаление каскадное — вместе с книгами.
     */
    record Deleted(
            Long clientId,
            String fullName,
            int deletedExchangesCount
    ) implements ClientEvent {}
}
