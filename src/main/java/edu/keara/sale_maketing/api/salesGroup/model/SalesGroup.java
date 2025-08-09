package edu.keara.sale_maketing.api.salesGroup.model;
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
@Table(name = "sales_groups")
public class SalesGroup {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID salesGroupId;
    @Column(name = "code", nullable = false, unique = true, length = 64)
    private String salesGroupCode;
    @Column(name = "title", nullable = false)
    private String salesGroupTitle;

    @Column(nullable = false)
    private LocalDateTime activeAt;
    private LocalDateTime expireAt;
    private Integer operationStatus;
    private Integer visibleStatus;
    @Column(nullable = false)
    private Integer enableStatus;
    private Integer deletedStatus = 0; // 0|1
    private String deletedRemark;

    @CreationTimestamp
    private LocalDateTime rowCreationAt;

}
