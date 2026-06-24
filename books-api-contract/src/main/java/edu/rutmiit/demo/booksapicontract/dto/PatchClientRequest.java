package edu.rutmiit.demo.booksapicontract.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Schema(description = "Частичное обновление клиента (PATCH). Передайте только те поля, которые нужно изменить. "
        + "Непереданные поля остаются без изменений.")
public record PatchClientRequest(

        @Schema(description = "Новое имя клиента", example = "Иван")
        @Size(max = 100, message = "Имя не может превышать 100 символов")
        String firstName,

        @Schema(description = "Новая фамилия клиента", example = "Иванов")
        @Size(max = 100, message = "Фамилия не может превышать 100 символов")
        String lastName,

        @Schema(description = "Новый email клиента", example = "ivanov@example.com")
        @Email(message = "Некорректный email")
        @Size(max = 255)
        String email,

        @Schema(description = "Новый телефон клиента", example = "+79991234567")
        @Size(max = 15)
        String phone,

        @Schema(description = "Новая дата рождения клиента", example = "1990-01-01")
        @Past(message = "Дата должна быть в прошлом")
        LocalDate birthDate,

        @Schema(description = "Новый номер банковского аккаунта", example = "1234567890")
        @Size(max = 30)
        String bankAccount
) {}
