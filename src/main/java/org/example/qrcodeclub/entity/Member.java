package org.example.qrcodeclub.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "members")
@Getter
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false, length = 100)
    @Setter
    private String firstName;

    @Setter
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Setter
    @Column(name = "patronymic", length = 100)
    private String patronymic;

    @Column (name ="created_at", nullable = false,updatable = false)
    private Instant createdAt;


    @OneToMany(fetch = FetchType.LAZY,
            mappedBy = "member",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<QrCode> qrCodes =new ArrayList<>();

    @PrePersist
    public void prePersist() {
        this.createdAt = Instant.now();
    }


    public void addQrCode(QrCode qrCode) {
        this.qrCodes.add(qrCode);
        qrCode.setMember(this);
    }

    public void removeQrCode(QrCode qrCode) {
          boolean removed = this.qrCodes.remove(qrCode);
          if (removed) {
              qrCode.setMember(null);
          }

    }
}
