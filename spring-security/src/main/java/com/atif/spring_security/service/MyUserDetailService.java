package com.atif.spring_security.service;

import com.atif.spring_security.model.User;
import com.atif.spring_security.model.UserPrincipal;
import com.atif.spring_security.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService {
    @Autowired
    UserRepository repository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User fetchedUser=repository.findByUsername(username);
        if(fetchedUser==null) throw new UsernameNotFoundException("User 404: not found");
        System.out.println(fetchedUser);
        return new UserPrincipal(fetchedUser);
    }
}
