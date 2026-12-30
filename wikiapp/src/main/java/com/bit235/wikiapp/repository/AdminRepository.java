/*
Student Name: yang xinqi
Student ID: S1580542
BIT235 Assessment 2 Part B
Wiki Content Management and Admin Console
*/
package com.bit235.wikiapp.repository;

import com.bit235.wikiapp.model.Admin;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * In‑memory repository for admin data storage
 */
@Repository
public class AdminRepository {
    private final List<Admin> adminList = new ArrayList<>();
    private long nextId = 1;

    /**
     * Save or update admin entity
     * @param admin admin object
     * @return saved admin instance
     */
    public Admin save(Admin admin){
        if(admin.getId() == null){
            admin.setId(nextId++);
            adminList.add(admin);
        }else{
            adminList.removeIf(a->a.getId().equals(admin.getId()));
            adminList.add(admin);
        }
        return admin;
    }

    /**
     * Find admin record by username
     * @param username target username
     * @return Optional matched admin
     */
    public Optional<Admin> findByUsername(String username){
        return adminList.stream().filter(a->a.getUsername().equals(username)).findFirst();
    }

    /**
     * Get all admin accounts
     * @return copy of admin list
     */
    public List<Admin> findAll(){
        return new ArrayList<>(adminList);
    }
}
