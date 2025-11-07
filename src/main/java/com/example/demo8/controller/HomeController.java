package com.example.demo8.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Slf4j
@Controller
public class HomeController {

  @GetMapping("/")
  public String homeGet() {
    return "home";
  }

  @GetMapping("/guest/guestList")
  public String guestListGet(Model model, String mid) {
    System.out.println("=================>  mid : " + mid);
    model.addAttribute("mid", mid);
    return "guest/guestList";
  }

  @GetMapping("/board/boardList")
  public String boardListGet() {
    return "board/boardList";
  }

  @GetMapping("/pds/pdsList")
  public String pdsListGet() {
    return "pds/pdsList";
  }

}
