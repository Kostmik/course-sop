package edu.rutmiit.demo.demorest.graphql.types;

import java.time.LocalDate;

/**
 * Входной тип для создания клиента.
 * Соответствует input CreateClientInput в GraphQL-схеме.
 */
public record CreateClientInputGql(

        String firstName,
        String lastName,
        String email,
        String phone,
        LocalDate birthDate,
        String bankAccount

) {}