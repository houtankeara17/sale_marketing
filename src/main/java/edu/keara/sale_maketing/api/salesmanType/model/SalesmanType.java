package edu.keara.sale_maketing.api.salesmanType.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "salesman_types")
public class SalesmanType {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID salesmanTypeId;
    private String salesmanTypeCode;
    private String salesmanTypeTitle;

    private LocalDateTime active_at;
    private LocalDateTime expire_at;
    private Integer operationStatus;
    private Integer enableStatus;
    private Integer deleteStatus; // 0|1
    private String deletedRemark;

    @CreationTimestamp
    private LocalDateTime rowCreationAt;
}
