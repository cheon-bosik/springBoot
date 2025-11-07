package com.example.demo8.entity;

import com.example.demo8.constant.Role;
import com.example.demo8.dto.MemberFormDto;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@Entity
@Table(name="member1")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Member {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "member_id")
  private Long id;

  @Column(nullable = false, length = 20)
  private String name;

  @Column(unique = true, nullable = false, length = 60)
  private String email;

  @Column(nullable = false, length = 100)
  private String password;

  @Column(nullable = false, length = 50)
  private String address;

  @Enumerated(EnumType.STRING)
  private Role role;

  public static Member dtoToEntity(MemberFormDto memberFormDto, PasswordEncoder passwordEncoder) {
    Member member = Member.builder()
            .name(memberFormDto.getName())
            .email(memberFormDto.getEmail())
            .password(passwordEncoder.encode(memberFormDto.getPassword()))
            .address(memberFormDto.getAddress())
            .role(Role.USER)
            .name(memberFormDto.getName())
            .build();

//    String password = memberFormDto.getPassword();
//    password = passwordEncoder.encode(password);
//    passwordEncoder.encode(password) ;

    return member;
  }

}
