package com.example.lab10.Service;

import com.example.lab10.Api.ApiException;
import com.example.lab10.Model.JobApplication;
import com.example.lab10.Model.JobPost;
import com.example.lab10.Model.User;
import com.example.lab10.Repository.JobApplicationRepository;
import com.example.lab10.Repository.JobPostRepository;
import com.example.lab10.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final UserRepository userRepository ;
    private final JobPostRepository jobPostRepository;

    public List<JobApplication> getJobApplication(){
        return jobApplicationRepository.findAll();
    }


    public void applyForJob(JobApplication jobApplication){

        User user = userRepository.findUserById(jobApplication.getUserId());

        if(user == null){
            throw new ApiException("User not found");
        }


        JobPost jobPost = jobPostRepository.findJopPostById(jobApplication.getJopPostId());

        if(jobPost == null){
            throw new ApiException("Jop post not found");
        }

        jobApplicationRepository.save(jobApplication);

    }


    public void withdrawJobApplication(Integer id){

        JobApplication jobApplication = jobApplicationRepository.findJopApplicationById(id);

        if(jobApplication == null){
            throw new ApiException("Jop application not found");
        }

        jobApplicationRepository.delete(jobApplication);
    }

}
