package com.ethernos.prductService.Config;


import com.ethernos.prductService.Model.Seller;
import com.ethernos.prductService.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    UserRepository userRepository;



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Seller> credential = userRepository.findByEmail(username);

        Seller seller = credential.orElseThrow(() ->
                new UsernameNotFoundException("User not found with username: " + username)
        );

        return new CustomUserDetails(seller);
    }
}
