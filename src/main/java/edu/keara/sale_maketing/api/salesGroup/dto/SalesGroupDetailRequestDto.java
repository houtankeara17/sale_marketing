package edu.keara.sale_maketing.api.salesGroup.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record SalesGroupDetailRequestDto(
        @NotNull
        UUID salesGroupId
) {
}
