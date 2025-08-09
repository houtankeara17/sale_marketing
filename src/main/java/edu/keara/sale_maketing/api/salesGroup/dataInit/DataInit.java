package edu.keara.sale_maketing.api.salesGroup.dataInit;

import edu.keara.sale_maketing.api.salesGroup.model.SalesGroup;
import edu.keara.sale_maketing.api.salesGroup.repository.SalesGroupRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInit {

    private final SalesGroupRepository salesGroupRepository;

    @PostConstruct
    public void init() {

        log.info("Init data ...");
        initSalesGroups();
        log.info("Data init complete.");
    }

    private void initSalesGroups() {

        //Check if data already exists to prevent duplicates

        if (salesGroupRepository.count() > 0) {

            log.info("Sales groups have been initialized");
            return;
        }

        log.info("Initializing salesGroups");

        List<SalesGroup> salesGroups = new ArrayList<>();

        // 6. Field Sales Group
        SalesGroup salesGroupField = new SalesGroup();
        salesGroupField.setSalesGroupCode("FLD-SALES");
        salesGroupField.setSalesGroupTitle("Field Sales");
        salesGroupField.setActiveAt(LocalDateTime.now());
        salesGroupField.setExpireAt(LocalDateTime.now().plusYears(2));
        salesGroupField.setEnableStatus(1);
        salesGroups.add(salesGroupField);

        // 7. Corporate Accounts Group
        SalesGroup salesGroupCorporate = new SalesGroup();
        salesGroupCorporate.setSalesGroupCode("COR-SALES");
        salesGroupCorporate.setSalesGroupTitle("Corporate Accounts");
        salesGroupCorporate.setActiveAt(LocalDateTime.now());
        salesGroupCorporate.setExpireAt(LocalDateTime.now().plusYears(4));
        salesGroupCorporate.setEnableStatus(1);
        salesGroups.add(salesGroupCorporate);

        // 8. International Sales Group
        SalesGroup salesGroupInternational = new SalesGroup();
        salesGroupInternational.setSalesGroupCode("INT-SALES");
        salesGroupInternational.setSalesGroupTitle("International Sales");
        salesGroupInternational.setActiveAt(LocalDateTime.now());
        salesGroupInternational.setExpireAt(LocalDateTime.now().plusYears(5));
        salesGroupInternational.setEnableStatus(1);
        salesGroups.add(salesGroupInternational);

        // 9. Government Contracts Group
        SalesGroup salesGroupGovernment = new SalesGroup();
        salesGroupGovernment.setSalesGroupCode("GOV-SALES");
        salesGroupGovernment.setSalesGroupTitle("Government Contracts");
        salesGroupGovernment.setActiveAt(LocalDateTime.now());
        salesGroupGovernment.setExpireAt(LocalDateTime.now().plusYears(3));
        salesGroupGovernment.setEnableStatus(1);
        salesGroups.add(salesGroupGovernment);

        // 10. SMB Sales Group
        SalesGroup salesGroupSMB = new SalesGroup();
        salesGroupSMB.setSalesGroupCode("SMB-SALES");
        salesGroupSMB.setSalesGroupTitle("Small & Medium Business");
        salesGroupSMB.setActiveAt(LocalDateTime.now());
        salesGroupSMB.setExpireAt(LocalDateTime.now().plusYears(2));
        salesGroupSMB.setEnableStatus(1);
        salesGroups.add(salesGroupSMB);

        // 11. Wholesale Sales Group
        SalesGroup salesGroupWholesale = new SalesGroup();
        salesGroupWholesale.setSalesGroupCode("WHL-SALES");
        salesGroupWholesale.setSalesGroupTitle("Wholesale Sales");
        salesGroupWholesale.setActiveAt(LocalDateTime.now());
        salesGroupWholesale.setExpireAt(LocalDateTime.now().plusYears(3));
        salesGroupWholesale.setEnableStatus(1);
        salesGroups.add(salesGroupWholesale);

        // 12. Franchise Sales Group
        SalesGroup salesGroupFranchise = new SalesGroup();
        salesGroupFranchise.setSalesGroupCode("FRN-SALES");
        salesGroupFranchise.setSalesGroupTitle("Franchise Sales");
        salesGroupFranchise.setActiveAt(LocalDateTime.now());
        salesGroupFranchise.setExpireAt(LocalDateTime.now().plusYears(3));
        salesGroupFranchise.setEnableStatus(1);
        salesGroups.add(salesGroupFranchise);

        // 13. Product Launch Sales Group
        SalesGroup salesGroupProductLaunch = new SalesGroup();
        salesGroupProductLaunch.setSalesGroupCode("PLC-SALES");
        salesGroupProductLaunch.setSalesGroupTitle("Product Launch Sales");
        salesGroupProductLaunch.setActiveAt(LocalDateTime.now());
        salesGroupProductLaunch.setExpireAt(LocalDateTime.now().plusMonths(6));
        salesGroupProductLaunch.setEnableStatus(1);
        salesGroups.add(salesGroupProductLaunch);

        // 14. Key Accounts Group
        SalesGroup salesGroupKeyAccounts = new SalesGroup();
        salesGroupKeyAccounts.setSalesGroupCode("KEY-SALES");
        salesGroupKeyAccounts.setSalesGroupTitle("Key Accounts");
        salesGroupKeyAccounts.setActiveAt(LocalDateTime.now());
        salesGroupKeyAccounts.setExpireAt(LocalDateTime.now().plusYears(4));
        salesGroupKeyAccounts.setEnableStatus(1);
        salesGroups.add(salesGroupKeyAccounts);

        // 15. Telemarketing Sales Group
        SalesGroup salesGroupTelemarketing = new SalesGroup();
        salesGroupTelemarketing.setSalesGroupCode("TEL-SALES");
        salesGroupTelemarketing.setSalesGroupTitle("Telemarketing");
        salesGroupTelemarketing.setActiveAt(LocalDateTime.now());
        salesGroupTelemarketing.setExpireAt(LocalDateTime.now().plusYears(2));
        salesGroupTelemarketing.setEnableStatus(1);
        salesGroups.add(salesGroupTelemarketing);

        // 16. Partner Success Group
        SalesGroup salesGroupPartnerSuccess = new SalesGroup();
        salesGroupPartnerSuccess.setSalesGroupCode("PSU-SALES");
        salesGroupPartnerSuccess.setSalesGroupTitle("Partner Success");
        salesGroupPartnerSuccess.setActiveAt(LocalDateTime.now());
        salesGroupPartnerSuccess.setExpireAt(LocalDateTime.now().plusYears(3));
        salesGroupPartnerSuccess.setEnableStatus(1);
        salesGroups.add(salesGroupPartnerSuccess);

        // 17. Strategic Alliances Group
        SalesGroup salesGroupStrategicAlliances = new SalesGroup();
        salesGroupStrategicAlliances.setSalesGroupCode("STA-SALES");
        salesGroupStrategicAlliances.setSalesGroupTitle("Strategic Alliances");
        salesGroupStrategicAlliances.setActiveAt(LocalDateTime.now());
        salesGroupStrategicAlliances.setExpireAt(LocalDateTime.now().plusYears(4));
        salesGroupStrategicAlliances.setEnableStatus(1);
        salesGroups.add(salesGroupStrategicAlliances);

        // 18. Training & Development Sales Group
        SalesGroup salesGroupTraining = new SalesGroup();
        salesGroupTraining.setSalesGroupCode("TRN-SALES");
        salesGroupTraining.setSalesGroupTitle("Training & Development Sales");
        salesGroupTraining.setActiveAt(LocalDateTime.now());
        salesGroupTraining.setExpireAt(LocalDateTime.now().plusYears(1));
        salesGroupTraining.setEnableStatus(1);
        salesGroups.add(salesGroupTraining);

        // 19. Solutions Consulting Group
        SalesGroup salesGroupSolutions = new SalesGroup();
        salesGroupSolutions.setSalesGroupCode("SOL-SALES");
        salesGroupSolutions.setSalesGroupTitle("Solutions Consulting");
        salesGroupSolutions.setActiveAt(LocalDateTime.now());
        salesGroupSolutions.setExpireAt(LocalDateTime.now().plusYears(2));
        salesGroupSolutions.setEnableStatus(1);
        salesGroups.add(salesGroupSolutions);

        // 20. Customer Retention Sales Group
        SalesGroup salesGroupRetention = new SalesGroup();
        salesGroupRetention.setSalesGroupCode("RETN-SALES");
        salesGroupRetention.setSalesGroupTitle("Customer Retention");
        salesGroupRetention.setActiveAt(LocalDateTime.now());
        salesGroupRetention.setExpireAt(LocalDateTime.now().plusYears(3));
        salesGroupRetention.setEnableStatus(1);
        salesGroups.add(salesGroupRetention);

        // Save all sales group
        salesGroupRepository.saveAll(salesGroups);
    }

}
