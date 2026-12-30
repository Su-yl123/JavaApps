/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part B
Wiki Content Management and Admin Console
*/
package com.bit235.wikiapp.service;

import com.bit235.wikiapp.model.Admin;
import com.bit235.wikiapp.repository.AdminRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

/**
 * Service for admin account authentication with BCrypt password hashing
 */
@Service
public class AdminService {
    private final AdminRepository adminRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    /**
     * Initialize assessment test account username:1 password:1 on application startup
     */
    @PostConstruct
    public void initTestAccount(){
        Optional<Admin> test = adminRepository.findByUsername("1");
        if(test.isEmpty()){
            Admin admin = new Admin();
            admin.setUsername("1");
            admin.setPasswordHash(encoder.encode("1"));
            adminRepository.save(admin);
        }
    }

    /**
     * Verify login credentials by comparing raw password against stored hash
     * @param username input username
     * @param rawPw plain text input password
     * @return true if password matches hash
     */
    public boolean verifyPassword(String username, String rawPw){
        Optional<Admin> opt = adminRepository.findByUsername(username);
        if(opt.isEmpty()) return false;
        return encoder.matches(rawPw, opt.get().getPasswordHash());
    }
}
