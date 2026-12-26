package com.example.fstpro.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.fstpro.model.UserCredentials;
import com.example.fstpro.repository.UserRepository;

@Service 
public class CustomUserDetailService implements UserDetailsService {
    @Autowired 
    private UserRepository userRepository;

    @Override 
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        try{
        Long cpfNo = Long.parseLong(username);
        System.out.println("DEBUG: Attempting to find user -> " + cpfNo);
        UserCredentials logUser = userRepository.findById(cpfNo).orElse(null);
        if(logUser==null){
            throw new UsernameNotFoundException("User not found");
        }
        return new CustomUserDetail(logUser);
    }catch (NumberFormatException e) {
       throw new UsernameNotFoundException("Invalid CPF No.");
}
}
}
