package com.education.kubelab_be.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Slf4j
public class DummyController {

  @GetMapping("/dummy")
  public ResponseEntity<String> dummy() {
    log.info("Dummy endpoint was called");
    return ResponseEntity.ok("This is a dummy endpoint for testing purposes.");
  }
}
