package com.school.producer.controller;

import com.school.producer.model.Student;
import com.school.producer.service.MessagingService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/school")
@AllArgsConstructor
public class SchoolController {
    MessagingService service;
   @PostMapping("/student")
    public ResponseEntity<String> student(@RequestBody Student st){
       return service.send(st);
   }
}
