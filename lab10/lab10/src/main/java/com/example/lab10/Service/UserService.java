package com.example.lab10.Service;

import com.example.lab10.Api.ApiException;
import com.example.lab10.Model.User;
import com.example.lab10.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository ;


    public List<User> getUser(){
        return userRepository.findAll();
    }


    public void addUser(User user){
        userRepository.save(user);
    }


    public void updateUser(Integer id , User user){
        User oldUser = userRepository.findUserById(id);

        if(oldUser == null){
            throw new ApiException("User not found");
        }

        oldUser.setName(user.getName());
        oldUser.setEmail(user.getEmail());
        oldUser.setPassword(user.getPassword());
        oldUser.setAge(user.getAge());
        oldUser.setRole(user.getRole());

        userRepository.save(oldUser);

    }


    public void deleteUser(Integer id){

        User deletedUser = userRepository.findUserById(id);

        if(deletedUser == null){
            throw new ApiException("User not found");
        }

        userRepository.delete(deletedUser);
    }

}
