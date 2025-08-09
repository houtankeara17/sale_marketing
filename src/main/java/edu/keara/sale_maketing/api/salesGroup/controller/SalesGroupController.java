package edu.keara.sale_maketing.api.salesGroup.controller;

import edu.keara.sale_maketing.api.salesGroup.dto.*;
import edu.keara.sale_maketing.api.salesGroup.model.SalesGroup;
import edu.keara.sale_maketing.api.salesGroup.service.SalesGroupService;
import edu.keara.sale_maketing.api.salesGroup.util.SalesGroupUtil;
import edu.keara.sale_maketing.base.PayloadApi;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1/sales-groups")
@RequiredArgsConstructor
public class SalesGroupController {
    private final SalesGroupService salesGroupService;
    private final SalesGroupUtil salesGroupUtil;

    // SELECTION
    @PostMapping("/selection/list")
    public PayloadApi<?> getSelectionList(@RequestBody SalesGroupFilterDto filterDto){
        //Data generate: generate simple filter
        Map<String, Object> filter = salesGroupUtil.generateListingFilter(filterDto);

        // data execute
        List<SalesGroupSnippetResponseDto> salesGroup = salesGroupService.getSnippetList(filter);

        return PayloadApi.builder()
                .success(true)
                .code(200)
                .message("Success")
                .payload(salesGroup)
                .build();
    }

    // CREATE
    @PostMapping("/create")
    public PayloadApi<?> create(@RequestBody @Valid SalesGroupCreateDto salesGroupCreateDto){
        //Logincal validation
        salesGroupUtil.createValidation(salesGroupCreateDto);

        //Data mapping
        SalesGroup salesGroup = salesGroupUtil.salesGroupCreateDtoToSalesGroup(salesGroupCreateDto);

        //Data generate
        SalesGroup salesGroupsData = salesGroupUtil.data(salesGroup, 0);

        // Data execute
        UUID salesGroupId = salesGroupService.save(salesGroupsData);

        Map<String, Object> response = new HashMap<>();
        response.put("salesGroupId", salesGroupId);

        return PayloadApi.builder()
                .success(true)
                .code(200)
                .message("successfully")
                .payload(response)
                .build();
    }

    // Detail
    @PostMapping("/detail")
    public PayloadApi<?> getDetail(@RequestBody @Valid SalesGroupDetailRequestDto salesGroupDetailRequestDto){
        // Data execute
        SalesGroupResponseDto salesGroup = salesGroupService.getDetailBySalesGroupId(salesGroupDetailRequestDto.salesGroupId());
        return PayloadApi.builder()
                .success(true)
                .code(200)
                .message("SalesGroup created successfully")
                .payload(salesGroup)
                .build();
    }
}
