package com.example.lab10.Controller;

import com.example.lab10.Api.ApiResponse;
import com.example.lab10.Model.JobApplication;
import com.example.lab10.Service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/JopApplication")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @GetMapping("/get")
    public ResponseEntity<?> getJopApplication(){
        return ResponseEntity.status(200).body(jobApplicationService.getJobApplication());
    }

    @PostMapping("/apply")
    public ResponseEntity<?> applyForJop(@RequestBody @Valid JobApplication jobApplication, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        jobApplicationService.applyForJob(jobApplication);

        return ResponseEntity.status(200).body(new ApiResponse("Successfully applied"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> withdrawJopApplication(@PathVariable Integer id){

        jobApplicationService.withdrawJobApplication(id);

        return ResponseEntity.status(200).body(new ApiResponse("Jop application deleted successfully"));
    }

}
