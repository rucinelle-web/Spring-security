package com.example.secure.service;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Collection;

public interface CustomUserDetailsService {
    UserDetails loadUserByUserName(String userName) throws UsernameNotFoundException;


}
