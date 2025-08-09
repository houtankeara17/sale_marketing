package edu.keara.sale_maketing.api.salesGroup.service.impl;

import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupCreateDto;
import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupFilterDto;
import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupResponseDto;
import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupSnippetResponseDto;
import edu.keara.sale_maketing.api.salesGroup.mapper.SalesGroupMapStruct;
import edu.keara.sale_maketing.api.salesGroup.model.SalesGroup;
import edu.keara.sale_maketing.api.salesGroup.repository.SalesGroupRepository;
import edu.keara.sale_maketing.api.salesGroup.service.SalesGroupService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class SalesGroupServiceImpl implements SalesGroupService {
    private final SalesGroupRepository salesGroupRepository;
    private final SalesGroupMapStruct salesGroupMapStruct;

    @Override
    public List<SalesGroupResponseDto> getList(Map<String, Object> filter, List<String> fields, List<Map<String, String>> sorting) {
        return null;

    }

    @Override
    @Transactional
    public UUID save(SalesGroup salesGroup) {
        salesGroupRepository.save(salesGroup);
        return salesGroup.getSalesGroupId();
    }

    @Override
    public SalesGroupResponseDto getDetailBySalesGroupId(UUID salesGroupId) {
        SalesGroup salesGroup = salesGroupRepository.findById(salesGroupId)
                .orElseThrow(() -> new IllegalArgumentException("SalesGroup not found"));
        return salesGroupMapStruct.salesGroupToSalesGroupResponseDto(salesGroup);
    }

    @Override
    public List<SalesGroupSnippetResponseDto> getSnippetList(Map<String, Object> filter) {
        log.info("Get snippet list.");
        log.info("filter: {}", filter);

        List<String> salesGroupCodes = (List<String>) filter.get("salesGroupCodes");
        String salesGroupTitle = (String) filter.get("salesGroupTitle");
        List<UUID>  excludeSalesGroupIds = (List<UUID>) filter.get("excludeSalesGroupIds");

//        List<SalesGroup> salesGroups = salesGroupRepository.findBySalesGroupCodeIn(salesGroupCodes);
//        List<SalesGroup> salesGroups = salesGroupRepository.findBySalesGroupIdNotIn(excludeSalesGroupIds);

        List<SalesGroup> salesGroups = salesGroupRepository.findByFilterCriteria(salesGroupCodes, salesGroupTitle, excludeSalesGroupIds);

        List<SalesGroupSnippetResponseDto>  salesGroupSnippetResponseDtoList = salesGroupMapStruct.salesGroupToSalesGroupSnippetResponseDto(salesGroups);

        return salesGroupSnippetResponseDtoList;

    }
}
