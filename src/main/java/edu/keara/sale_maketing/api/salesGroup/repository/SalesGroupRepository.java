package edu.keara.sale_maketing.api.salesGroup.repository;

import edu.keara.sale_maketing.api.salesGroup.model.SalesGroup;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SalesGroupRepository extends JpaRepository<SalesGroup, UUID> {


    Optional<SalesGroup> findBySalesGroupCodeAndDeletedStatus(String salesGroupCode, Integer deletedStatus);

    Optional<SalesGroup> findBySalesGroupIdAndDeletedStatus( UUID uuid, Integer deletedStatus);

    //    @Query("""
//    SELECT sg FROM SalesGroup WHERE sg.deletedStatus = 0
//    AND :salesGroupCode IS NULL OR sg.salesGroupCode IN : salesGroupCode
//    """ )

//    @Query("SELECT sg FROM SalesGroup sg WHERE sg.deletedStatus = 0 " +
//            "AND (sg.salesGroupCode IN :salesGroupCodes)")



//    @Query("SELECT sg FROM SalesGroup sg WHERE sg.deletedStatus = 0 " +
//            "AND (:salesGroupCodes IS NULL OR sg.salesGroupCode IN :salesGroupCodes ) " +
//            "AND (:salesGroupTitle IS NULL OR LOWER(sg.salesGroupTitle) LIKE LOWER(CONCAT('%', :salesGroupTitle ,'%'))) " +
//            "AND (:excludeIds IS NULL OR sg.salesGroupId NOT IN :excludeIds )")


//    @Query("SELECT sg FROM SalesGroup sg WHERE sg.deletedStatus = 0 " +
//            "AND (:salesGroupCodes IS NULL OR sg.salesGroupCode IN :salesGroupCodes ) " +
//            "AND (NULLIF(:salesGroupTitle, '') IS NULL OR LOWER(COALESCE(sg.salesGroupTitle, '')) LIKE LOWER(CONCAT('%', :salesGroupTitle, '%'))) " +
//            "AND (:excludeIds IS NULL OR sg.salesGroupId NOT IN :excludeIds )")
//


    @Query("SELECT sg FROM SalesGroup sg WHERE sg.deletedStatus = 0 " +
            "AND (:salesGroupCodes IS NULL OR sg.salesGroupCode IN :salesGroupCodes ) " +
            "AND (NULLIF(:salesGroupTitle, '') IS NULL OR LOWER(sg.salesGroupTitle) LIKE LOWER(CONCAT('%', :salesGroupTitle ,'%'))) " +
            "AND (:excludeIds IS NULL OR sg.salesGroupId NOT IN :excludeIds )")
    List<SalesGroup> findByFilterCriteria(
            @Param("salesGroupCodes") List<String> salesGroupCodes,
            @Param("salesGroupTitle")  String salesGroupTitle,
            @Param("excludeIds") List<UUID> excludeIds
    );

    List<SalesGroup> findBySalesGroupCodeIn(List<String> salesGroupCodes);
    List<SalesGroup> findBySalesGroupIdNotIn(List<UUID> salesGroupIds);

}

