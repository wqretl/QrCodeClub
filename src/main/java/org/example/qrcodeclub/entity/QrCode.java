package entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "qr_codes")
@Getter

public class QrCode {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(name = "uuid",unique = true,nullable = false)
    private UUID uuid;

    @Column(name = "created_at",nullable = false,updatable = false)
    private Instant cratedAt;

    @Column(name = "updated_at",nullable = false)
    private Instant updatedAt;

    @Setter
    @JoinColumn (name = "member_id",
            referencedColumnName = "id",
            nullable = false
            )
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Member member;

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        this.cratedAt = now;
        this.updatedAt = now;

        if  (this.uuid == null) {
            this.uuid = UUID.randomUUID();
        }
    }
    @PreUpdate
    public void preUpdate() {
        Instant now = Instant.now();
        this.updatedAt = now;
    }


}
