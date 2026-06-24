package edu.rutmiit.demo.booksapicontract.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Schema(description = "Запрос на создание или обновление клиента")
public record ClientRequest(

        @Schema(description = "Имя клиента", example = "Иван", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Имя не может быть пустым")
        @Size(max = 100, message = "Имя не может превышать 100 символов")
        String firstName,

        @Schema(description = "Фамилия клиента", example = "Иванов", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Фамилия не может быть пустой")
        @Size(max = 100, message = "Фамилия не может превышать 100 символов")
        String lastName,

        @Schema(description = "Email клиента", example = "ivanov@example.com")
        @Email(message = "Некорректный email")
        @Size(max = 255)
        String email,

        @Schema(description = "Телефон клиента", example = "+79991234567")
        @Size(max = 15)
        String phone,

        @Schema(description = "Дата рождения клиента", example = "1990-01-01")
        @Past(message = "Дата должна быть в прошлом")
        LocalDate birthDate,

        @Schema(description = "Номер банковского аккаунта", example = "1234567890")
        @Size(max = 30)
        String bankAccount

) {}