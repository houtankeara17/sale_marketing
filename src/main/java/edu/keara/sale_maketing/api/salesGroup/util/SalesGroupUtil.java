package edu.keara.sale_maketing.api.salesGroup.util;

import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupCreateDto;
import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupFilterDto;
import edu.keara.sale_maketing.api.salesGroup.dto.SalesGroupUpdateDto;
import edu.keara.sale_maketing.api.salesGroup.mapper.SalesGroupMapStruct;
import edu.keara.sale_maketing.api.salesGroup.model.SalesGroup;
import edu.keara.sale_maketing.api.salesGroup.repository.SalesGroupRepository;
import edu.keara.sale_maketing.exception.CustomBusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class SalesGroupUtil {
    private final SalesGroupMapStruct salesGroupMapStruct;
    private final SalesGroupRepository salesGroupRepository;

    public void createValidation(SalesGroupCreateDto createDto){
        // check if salesGroup already exist
        Optional<SalesGroup> existingSalesGroup = salesGroupRepository.findBySalesGroupCodeAndDeletedStatus(
                createDto.salesGroupCode(), 0
        );

        if(existingSalesGroup.isPresent()){
            throw new CustomBusinessException("SalesGroup already exist");
        }

        if (createDto.activeAt() != null && createDto.expireAt() != null){
            if(createDto.activeAt().isAfter(createDto.expireAt())){
                throw new CustomBusinessException("Active date cannot be after expire date");
            }
        }
    }

    public void updateValidation(SalesGroupUpdateDto updateDto){
        // check if salesGroup already exist
        Optional<SalesGroup> existingSalesGroup = salesGroupRepository.findBySalesGroupIdAndDeletedStatus(
                updateDto.salesGroupId(), 0
        );

        if(existingSalesGroup.isPresent()){
            throw new CustomBusinessException("SalesGroup not found");
        }

        if (updateDto.activeAt() != null && updateDto.expireAt() != null){
            if(updateDto.activeAt().isAfter(updateDto.expireAt())){
                throw new CustomBusinessException("Active date cannot be after expire date");
            }
        }
    }

    public SalesGroup salesGroupCreateDtoToSalesGroup(SalesGroupCreateDto salesGroupCreateDto){
        return salesGroupMapStruct.salesGroupCreateDtoToSalseGroup(salesGroupCreateDto);
    }

    public SalesGroup salesGroupUpdateDtoToSalesGroup(SalesGroupUpdateDto salesGroupUpdateDto){
        return salesGroupMapStruct.salesGroupUpdateDtoToSalesGroup(salesGroupUpdateDto);
    }

    // Generate data
    public SalesGroup data(SalesGroup salesGroup, int operation){
        // Initialize data variable
        SalesGroup data = null;
        if(operation == 0){
            data = new SalesGroup();

            // set default value for sales group
            data.setSalesGroupCode(salesGroup.getSalesGroupCode());

        }else{ //update operation
            // Keep existing data from the database
            SalesGroup existing = salesGroupRepository.findById(salesGroup.getSalesGroupId())
                    .orElseThrow(() -> new CustomBusinessException("SalesGroup not found"));

        }
        // set common fields new or update
        salesGroup.setSalesGroupTitle(salesGroup.getSalesGroupTitle());
        salesGroup.setEnableStatus(salesGroup.getEnableStatus());
        salesGroup.setActiveAt(salesGroup.getActiveAt());
        salesGroup.setExpireAt(salesGroup.getExpireAt());

        // set system fields
        salesGroup.setOperationStatus(1);
        salesGroup.setVisibleStatus(1);
        salesGroup.setDeletedStatus(0);
        return salesGroup;
    }

    public Map<String, Object> generateListingFilter(SalesGroupFilterDto filterDto) {

        Map<String, Object> listFilter = new HashMap<>();

        if (filterDto != null) {

            if (filterDto.search() != null && !filterDto.search().isEmpty()) {
                listFilter.put("search", filterDto.search());
            }

            if (filterDto.salesGroupCodes() != null && !filterDto.salesGroupCodes().isEmpty()) {
                listFilter.put("salesGroupCodes", filterDto.salesGroupCodes());
            }

            if (filterDto.salesGroupTitle() != null && !filterDto.salesGroupTitle().isEmpty()) {
                listFilter.put("salesGroupTitle", filterDto.salesGroupTitle());
            }

            if (filterDto.excludeSalesGroupIds()  != null && !filterDto.excludeSalesGroupIds().isEmpty()) {
                listFilter.put("excludeSalesGroupIds", filterDto.excludeSalesGroupIds());
            }
        }

        return listFilter;
    }

}
