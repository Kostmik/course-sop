package edu.rutmiit.demo.booksapicontract.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.time.LocalDate;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Relation(collectionRelation = "clients", itemRelation = "client")
@Schema(description = "Информация о клиенте")
public class ClientResponse extends RepresentationModel<ClientResponse> {

    @Schema(description = "Уникальный идентификатор клиента", example = "1")
    private final Long id;

    @Schema(description = "Имя клиента", example = "Иван")
    private final String firstName;

    @Schema(description = "Фамилия клиента", example = "Иванов")
    private final String lastName;

    @Schema(description = "Полное имя", example = "Иван Иванов")
    private final String fullName;

    @Schema(description = "Email клиента", example = "ivanov@example.com")
    private final String email;

    @Schema(description = "Телефон клиента", example = "+79991234567")
    private final String phone;

    @Schema(description = "Дата рождения клиента", example = "1990-01-01")
    private final LocalDate birthDate;

    @Schema(description = "Банковский аккаунт клиента", example = "1234567890")
    private final String bankAccount;
}