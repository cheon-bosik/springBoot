package com.example.demo8.controller;

import com.example.demo8.dto.MemberFormDto;
import com.example.demo8.entity.Member;
import com.example.demo8.service.MemberService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/member")
public class MemberController {

  private final MemberService memberService;

  @GetMapping("/memberLogin")
  public String memberLoginGet() {
    return "member/memberLogin";
  }

  @GetMapping("/login/error")
  public String errorGet(RedirectAttributes rttr) {
    rttr.addFlashAttribute("loginErrorMsg", "아이디 또는 비밀번호가 일치하지 않습니다.");
    return "redirect:/member/memberLogin";
  }

  @GetMapping("/memberLoginOk")
  public String memberLoginOkGet() {

    return "member/memberMain";
  }

  @GetMapping("/memberLogout")
  public String memberLogoutGet(HttpServletRequest request, HttpServletResponse response) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if(authentication != null) {
      new SecurityContextLogoutHandler().logout(request, response, authentication);
    }

    return "redirect:/";
  }

  @GetMapping("/memberJoin")
  public String memberJoinGet(Model model) {
    model.addAttribute("memberFormDto", new MemberFormDto());
    return "member/memberJoin";
  }

  @PostMapping("/memberJoin")
  public String memberJoinPost(Model model,
                                RedirectAttributes rttr,
                                @Valid MemberFormDto dto,
                                BindingResult bindingResult) {
    //log.info("=========> dto : " + dto);
    if(bindingResult.hasErrors()) {
      return "member/memberJoin";
    }

    memberService.setMemberJoin(dto, rttr);
    //log.info("=========> member : " + member);
    return "redirect:/";
  }

  @GetMapping("/memberMain")
  public String memberMainGet() {
    return "member/memberMain";
  }

}
