package org.example.qrcodeclub.repository;

import org.example.qrcodeclub.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MemberRepository extends JpaRepository<Member,Long> {
}
