package com.example.lms.Controller;

import com.example.lms.Api.Api;
import com.example.lms.Model.Reward;
import com.example.lms.Service.RewordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/reward")
@RequiredArgsConstructor
public class RewardController {
    private final RewordService rewordService;

    @GetMapping("/get")
    public ResponseEntity<?> getReward() {
        return ResponseEntity.status(200).body(rewordService.getReward());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addReward(@RequestBody @Valid Reward reward , Errors errors) {
        if(errors.hasErrors()){
            String message= errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        rewordService.addReward(reward);
        return ResponseEntity.status(200).body(new Api("reward Added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateReward(@PathVariable String id, @RequestBody @Valid Reward reward, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean update = rewordService.updateReward(id, reward);
        if (update) {
            return ResponseEntity.status(200).body(new Api("Update it successfully"));
        }
        return ResponseEntity.status(400).body(new Api("not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteReward(@PathVariable String id){
        boolean isDeleted = rewordService.deleteReward(id);
        if(isDeleted){
            return ResponseEntity.status(200).body(new Api("deleted successful"));
        }
        return ResponseEntity.status(400).body(new Api("not found"));
    }

    @GetMapping("/mentor/{mentorId}")
    public ResponseEntity<?> getByMentor(@PathVariable @Valid String mentorId){
        return ResponseEntity.status(200).body(rewordService.getByMentor(mentorId));
    }

    @GetMapping("/hours/{totalHours}")
    public ResponseEntity<?> getByHours(@PathVariable int totalHours){
        return ResponseEntity.status(200).body(rewordService.getByHours(totalHours));
    }
    @GetMapping("/amount/{rewardAmount}")
    public ResponseEntity<?> byAmount(@PathVariable double rewardAmount){
        return ResponseEntity.status(200).body(rewordService.byAmount(rewardAmount));
    }
    @GetMapping("/total/{mentorId}")
    public ResponseEntity<?> totalReward(@PathVariable String mentorId){
        double total = rewordService.totalRewardByMentor(mentorId);
        return ResponseEntity.status(200).body(rewordService.getReward());
    }

}
