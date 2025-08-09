package edu.keara.sale_maketing.api.salesTeam.model;

import edu.keara.sale_maketing.api.salesman.model.Salesman;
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
@Table(name = "salesman_teams")
public class SalesmanTeam {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID salesmanTeamId;
    private String salesReferenceId;
    private String salesReference;

    @ManyToOne(fetch = FetchType.LAZY)
    private Salesman salesman;
    @ManyToOne(fetch = FetchType.LAZY)
    private SalesmanTeam  salesTeam;

    private LocalDateTime active_at;
    private LocalDateTime expire_at;
    private Integer operationStatus;
    private Integer enableStatus;
    private Integer deleteStatus; // 0|1
    private String deletedRemark;

    @CreationTimestamp
    private LocalDateTime rowCreationAt;

}
