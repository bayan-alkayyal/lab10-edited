package com.example.lab10.Controller;

import com.example.lab10.Api.ApiResponse;
import com.example.lab10.Model.JobPost;
import com.example.lab10.Service.JobPostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/JopPost")
@RequiredArgsConstructor
public class JobPostController {

    private final JobPostService jobPostService;

    @GetMapping("/get")
    public ResponseEntity<?> getJopPost(){
        return ResponseEntity.status(200).body(jobPostService.getJobPost());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addJopPost(@RequestBody @Valid JobPost jobPost, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        jobPostService.addJobPost(jobPost);

        return ResponseEntity.status(200).body(new ApiResponse("Jop post added successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateJopPost(@PathVariable Integer id , @RequestBody @Valid JobPost jobPost, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        jobPostService.updateJobPost(id, jobPost);

        return ResponseEntity.status(200).body(new ApiResponse("Jop post updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteJopPost(@PathVariable Integer id){

        jobPostService.deleteJobPost(id);

        return ResponseEntity.status(200).body(new ApiResponse("Jop post deleted successfully"));
    }
}
