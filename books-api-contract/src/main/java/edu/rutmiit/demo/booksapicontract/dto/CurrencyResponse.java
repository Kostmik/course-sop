package edu.rutmiit.demo.booksapicontract.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Relation(collectionRelation = "currencies", itemRelation = "currency")
@Schema(description = "Валюта")
public class CurrencyResponse extends RepresentationModel<CurrencyResponse> {

    @Schema(description = "Буквенный код", example = "USD")
    private final String code;

    @Schema(description = "Наименование валюты", example = "Доллар США")
    private final String name;

    @Schema(description = "Число знаков после запятой", example = "2")
    private final Integer minorUnit;

    @Schema(description = "Доступна ли валюта для операций обмена", example = "true")
    private final Boolean exchangeAllowed;
}
