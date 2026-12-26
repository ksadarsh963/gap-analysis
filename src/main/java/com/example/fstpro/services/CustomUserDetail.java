package com.example.fstpro.services;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.fstpro.model.UserCredentials;

public class CustomUserDetail implements UserDetails{
    private final UserCredentials user;

    public CustomUserDetail(UserCredentials user){
        this.user=user;
    }

    

    public Collection<? extends GrantedAuthority> getAuthorities(){
        return List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()));
    }
    public String getPassword(){
        return user.getPassword();
    }
    public String getUsername(){
        return String.valueOf(user.getCpfNo());
    }

    public Long getCpfNo(){return user.getCpfNo();}
}
