package edu.rutmiit.demo.demorest.graphql.types;

import java.time.LocalDate;

/**
 * Входной тип для обновления клиента.
 * Соответствует input UpdateClientInput в GraphQL-схеме.
 */
public record UpdateClientInputGql(

        String firstName,
        String lastName,
        String email,
        String phone,
        LocalDate birthDate,
        String bankAccount

) {}