package edu.keara.sale_maketing.api.salesman.model;

import edu.keara.sale_maketing.api.salesmanType.model.SalesmanType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "salesmen")
public class Salesman {
    private String referenceId;
    private String referenceCode;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID salesmanId;
    private String salesmanCode;
    @ManyToOne(fetch = FetchType.LAZY)
    private SalesmanType salesmanType;
//        private UserAuth userAuth;
    private String accountNumber;

    private LocalDateTime active_at;
    private LocalDateTime expire_at;
    private Integer operationStatus;
    private Integer enableStatus;
    private Integer deleteStatus; // 0|1
    private String deletedRemark;

    @CreationTimestamp
    private LocalDateTime rowCreationAt;

}
