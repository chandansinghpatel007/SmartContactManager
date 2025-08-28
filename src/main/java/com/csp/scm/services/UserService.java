package com.csp.scm.services;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.csp.scm.configurations.AppConstants;
import com.csp.scm.entities.User;
import com.csp.scm.exceptions.ResourceNotFoundException;
import com.csp.scm.payloads.UserForm;
import com.csp.scm.repositories.UserRepository;

@Service
public class UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, ModelMapper modelMapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
    }

    //Save
    public User saveUser(UserForm userForm){
        logger.info("User Saved");
        User user = modelMapper.map(userForm, User.class);
        //Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        //Set User Roles
        user.setRoleList(List.of(AppConstants.ROLE_ADMIN));
        //Set pic
        user.setProfilePic("xyz.png");
        return userRepository.save(user);
    }

    //Find by Id
    public User findUser(Integer userId){
        logger.info("User found");
        return userRepository.findById(userId)
            .orElseThrow(()-> new ResourceNotFoundException("User not found with id : "+userId));
    }

    //Find All
    public List<User> findAllUsers(){
        return userRepository.findAll();
    }

    //Update
    public User updateUser(User user,Integer userId){
        User findUser = userRepository.findById(userId)
        .orElseThrow(()-> new ResourceNotFoundException("User not found with id : "+userId));
        //Update the fields
        findUser.setName(user.getName());
        findUser.setEmail(user.getEmail());
        findUser.setPassword(user.getPassword());
        findUser.setPhoneNumber(user.getPhoneNumber());
        findUser.setProfilePic(user.getProfilePic());
        findUser.setAbout(user.getAbout());
        findUser.setEnabled(user.isEnabled());
        findUser.setEmailVerified(user.isEmailVerified());
        findUser.setPhoneVerified(user.isPhoneVerified());
        findUser.setProviderId(user.getProviderId());
        findUser.setProvider(user.getProvider());
        return userRepository.save(findUser);
    }

    //Delete
    public void saveUser(Integer userId){
        User user = userRepository.findById(userId)
        .orElseThrow(()-> new ResourceNotFoundException("User not found with id : "+userId));
         userRepository.delete(user);
    }

    //Delete
    public boolean isUserExist(Integer userId){
        User user = userRepository.findById(userId).orElse(null);
        return user != null;
    }

     //Delete
    public boolean isUserExistByEmail(String email){
        User user = userRepository.findByEmail(email).orElse(null);
        return user != null;
    }
}