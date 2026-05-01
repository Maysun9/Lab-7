package com.example.lms.Controller;

import com.example.lms.Api.Api;
import com.example.lms.Model.Participation;
import com.example.lms.Service.ParticipationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/participation")
@RequiredArgsConstructor
public class ParticipationController {
    private final ParticipationService participationService;

    @GetMapping("/get")
    public ResponseEntity<?> getParticipations() {
        return ResponseEntity.status(200).body(participationService.getParticipations());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addParticipation(@RequestBody @Valid Participation participation, Errors errors) {
        if(errors.hasErrors()){
            String message= errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        participationService.addParticipation(participation);
        return ResponseEntity.status(200).body(new Api("participation Added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateParticipation(@PathVariable String id, @RequestBody @Valid Participation participation, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean update = participationService.updateParticipation(id, participation);
        if (update) {
            return ResponseEntity.status(200).body(new Api("Update it successfully"));
        }
        return ResponseEntity.status(400).body(new Api("not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletedParticipation(@PathVariable String id){
        boolean isDeleted = participationService.deletedParticipation(id);
        if(isDeleted){
            return ResponseEntity.status(200).body(new Api("deleted successful"));
        }
        return ResponseEntity.status(400).body(new Api("not found"));
    }

    @GetMapping("/completed/{isCompleted}")
    public ResponseEntity<?> getCompleted(@PathVariable boolean isCompleted){
       return ResponseEntity.status(200).body(participationService.getCompleted(isCompleted));
    }

    @GetMapping("/not-completed")
    public ResponseEntity<?> NotCompleted(){
        return ResponseEntity.status(200).body(participationService.NotCompleted());
    }

    @GetMapping("/hours/{completedHours}")
    public ResponseEntity<?> byHours(@PathVariable @Valid int completedHours){
        return ResponseEntity.status(200).body(participationService.byHours(completedHours));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> byStudent(@PathVariable String studentId){
        return ResponseEntity.status(200).body(participationService.byStudent(studentId));
    }

}