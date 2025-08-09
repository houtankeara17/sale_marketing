package edu.keara.sale_maketing.api.salesGroup.dto;
import java.util.UUID;
public record SalesGroupSnippetResponseDto(
        UUID salesGroupId,
        String salesGroupCode,
        String salesGroupTitle
) {
}
