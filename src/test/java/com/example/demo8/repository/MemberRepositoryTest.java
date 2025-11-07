package com.example.demo8.repository;

import com.example.demo8.constant.Role;
import com.example.demo8.dto.MemberFormDto;
import com.example.demo8.entity.Member;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
//@Transactional
class MemberRepositoryTest {

  @Autowired
  PasswordEncoder passwordEncoder;

  @Autowired
  MemberRepository memberRepository;

  @Test
  public void createMemberTest() {
    Member member = createMember();

    System.out.println("전 : " + member);
    Member member1 = memberRepository.save(member);
    System.out.println("후 : " + member1);
  }

  private Member createMember() {
    MemberFormDto dto = MemberFormDto.builder()
            .name("관리자")
            .email("cjsk1126@naver.com")
            .password("1234")
            .address("경기도 안성시")
            .role(Role.ADMIN)
            .build();

    return Member.dtoToEntity(dto, passwordEncoder);
  }

}