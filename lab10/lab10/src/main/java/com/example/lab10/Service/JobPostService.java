package com.example.lab10.Service;

import com.example.lab10.Api.ApiException;
import com.example.lab10.Model.JobPost;
import com.example.lab10.Repository.JobPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostService {

    private final JobPostRepository jobPostRepository;

    public List<JobPost> getJobPost(){
        return jobPostRepository.findAll();
    }

    public void addJobPost(JobPost jobPost){
        jobPostRepository.save(jobPost);
    }


    public void updateJobPost(Integer id , JobPost jobPost){

        JobPost oldJobPost = jobPostRepository.findJopPostById(id);

        if(oldJobPost == null){
            throw new ApiException("Jop post not found");
        }

        oldJobPost.setTitle(jobPost.getTitle());
        oldJobPost.setDescription(jobPost.getDescription());
        oldJobPost.setPostingDate(jobPost.getPostingDate());

        jobPostRepository.save(oldJobPost);
    }


    public void deleteJobPost(Integer id){

        JobPost jobPost = jobPostRepository.findJopPostById(id);

        if(jobPost == null){
            throw new ApiException("Jop post not found");
        }

        jobPostRepository.delete(jobPost);
    }




}
