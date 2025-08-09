package edu.keara.sale_maketing.api.salesGroup.service;

import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupCreateDto;
import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupFilterDto;
import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupResponseDto;
import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupSnippetResponseDto;
import edu.keara.sale_maketing.api.salesGroup.model.SalesGroup;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface SalesGroupService {
    List<SalesGroupResponseDto> getList(Map<String, Object> filter, List<String> fields, List<Map<String, String>> sorting);
    UUID save(SalesGroup salesGroup);
    SalesGroupResponseDto getDetailBySalesGroupId(UUID salesGroupId);

    List<SalesGroupSnippetResponseDto> getSnippetList(Map<String, Object> filter);
}
