package org.example.qrcodeclub.repository;

import jakarta.persistence.LockModeType;
import org.example.qrcodeclub.entity.QrCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode, Long> {

    public Optional<QrCode> findByUuid(UUID uuid);

    boolean existsByUuid(UUID uuid);

    List<QrCode> findAllByMember_Id(Long memberId);


    @Query
            ("""
                    select q 
                    from QrCode q
                    join fetch q.member
                    where q.uuid = :uuid """)
    Optional<QrCode> findByUuidWithMember(@Param("uuid") UUID uuid);


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query
            ("""
                    select q 
                    from QrCode q
                    where q.uuid = :uuid""")
    Optional<QrCode> findByUuidForUpdate(@Param("uuid") UUID uuid);


}

