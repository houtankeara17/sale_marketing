package edu.keara.sale_maketing.api.salesGroup.mapper;

import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupCreateDto;
import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupResponseDto;
import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupSnippetResponseDto;
import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupUpdateDto;
import edu.keara.sale_maketing.api.salesGroup.model.SalesGroup;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(
    componentModel = "spring"
)

public interface SalesGroupMapStruct {
    // Map from dto to Entity or
    // Map from Entity to dto

    // *** Map from SalesGroupCreateDto to SalesGroup ***
    SalesGroup salesGroupCreateDtoToSalseGroup(SalesGroupCreateDto salesGroupCreateDto);

    // *** Map from SalesGroupUpdateDto to SalesGroup ***
    SalesGroup salesGroupUpdateDtoToSalesGroup(SalesGroupUpdateDto salesGroupUpdateDto);

    // *** Map from SalesGroup to SalesGroupResponseDto ***
    SalesGroupResponseDto salesGroupToSalesGroupResponseDto(SalesGroup salesGroup);
    SalesGroupSnippetResponseDto salesGroupToSalesGroupSnippetResponseDto(SalesGroup salesGroup);

    // *** Map from SalesGroup List to SalesGroupResponseDto List ***
    List<SalesGroupResponseDto>  salesGroupToSalesGroupResponseDto(List<SalesGroup> salesGroups);
    List<SalesGroupSnippetResponseDto> salesGroupToSalesGroupSnippetResponseDto(List<SalesGroup> salesGroups);
}
