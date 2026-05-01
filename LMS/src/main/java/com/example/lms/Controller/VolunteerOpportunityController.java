package com.example.lms.Controller;
import com.example.lms.Api.Api;
import com.example.lms.Model.VolunteerOpportunity;
import com.example.lms.Service.VolunteerOpportunityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/Volunteer-Opportunity")
@RequiredArgsConstructor
public class VolunteerOpportunityController {
    private final VolunteerOpportunityService volunteerOpportunityService;

    @GetMapping("/get")
    public ResponseEntity<?> getVolunteerOpportunities() {
        return ResponseEntity.status(200).body(volunteerOpportunityService.getVolunteerOpportunities());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addVolunteerOpportunities(@RequestBody @Valid VolunteerOpportunity volunteerOpportunity, Errors errors) {
        if(errors.hasErrors()){
            String message= errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        volunteerOpportunityService.addVolunteerOpportunities(volunteerOpportunity);
        return ResponseEntity.status(200).body(new Api("volunteer Opportunity Added successfully"));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateVolunteerOpportunities(@PathVariable String id, @RequestBody @Valid VolunteerOpportunity volunteerOpportunity, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean update = volunteerOpportunityService.updateVolunteerOpportunities(id, volunteerOpportunity);
        if (update) {
            return ResponseEntity.status(200).body(new Api("Update it successfully"));
        }
        return ResponseEntity.status(400).body(new Api("not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletedVolunteerOpportunities(@PathVariable String id){
        boolean isDeleted = volunteerOpportunityService.deletedVolunteerOpportunities(id);
        if(isDeleted){
            return ResponseEntity.status(200).body(new Api("deleted successful"));
        }
        return ResponseEntity.status(400).body(new Api("not found"));
    }

    @GetMapping("/closed")
    public ResponseEntity<?> getClosed(){
        return ResponseEntity.status(200).body(volunteerOpportunityService.getClosed());
    }

    @GetMapping("/open")
    public ResponseEntity<?> getOpen(){
        return ResponseEntity.status(200).body(volunteerOpportunityService.getOpen());
    }

    @GetMapping("/mentor/{mentorId}")
    public ResponseEntity<?> byMentor(@PathVariable String mentorId){
        return ResponseEntity.status(200).body(volunteerOpportunityService.byMentor(mentorId));
    }

    @GetMapping("/hours/{hours}")
    public ResponseEntity<?> byHours(@PathVariable int reqiredHours){
        return ResponseEntity.status(200).body(volunteerOpportunityService.byHours(reqiredHours));
    }


}
