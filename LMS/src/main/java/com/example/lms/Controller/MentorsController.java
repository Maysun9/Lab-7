package com.example.lms.Controller;

import com.example.lms.Api.Api;
import com.example.lms.Model.Mentors;
import com.example.lms.Service.MentorsService;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/mentors")
@RequiredArgsConstructor
public class MentorsController {
    private final MentorsService mentorsService;

@GetMapping("/get")
    public ResponseEntity<?> getmentors(){
        return ResponseEntity.status(200).body(mentorsService.getmentors());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMentros(@RequestBody @Valid Mentors mentors, Errors errors){
        if(errors.hasErrors()){
            String message= errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        mentorsService.addMentros(mentors);
        return ResponseEntity.status(200).body(new Api("Mentor Added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMentors(@PathVariable  String id, @RequestBody @Valid  Mentors mentors, Errors errors){
        if(errors.hasErrors()){
            String message= errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean updated =  mentorsService.updateMentors(id, mentors);
        if(updated){
            return ResponseEntity.status(200).body(new Api("Mentor updated successfully"));
        }

        return ResponseEntity.status(404).body(new Api("Mentor not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletedMentors(@PathVariable String id){
        boolean isDeleted = mentorsService.deletedMentors(id);
        if(isDeleted){
            return ResponseEntity.status(200).body(new Api("deleted successful"));
        }
        return ResponseEntity.status(400).body(new Api("not found"));
    }

    @GetMapping("/byHours/{hours}")
    public ResponseEntity<?> byTotalHours
            (@PathVariable int hours) {
        ArrayList<Mentors> byTHours = mentorsService.byTotalHours(hours);
        if (byTHours.isEmpty()) {
            return ResponseEntity.status(400).body(new Api("not found"));
        }
        return ResponseEntity.status(200).body(byTHours);
    }

    @GetMapping("/byMoney/{money}")
    public ResponseEntity<?> byMoney(@PathVariable  double money){
        ArrayList<Mentors>  byMoney = mentorsService.byMoney(money);
        if(byMoney.isEmpty()){
            return ResponseEntity.status(400).body(new Api("not found"));
        }
        return ResponseEntity.status(200).body(byMoney);
    }





}
