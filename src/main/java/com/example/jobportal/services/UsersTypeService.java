package com.example.jobportal.services;

import java.util.List;

import com.example.jobportal.repository.UsersTypeRepository;
import com.example.jobportal.entity.UsersType;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersTypeService {

    private final UsersTypeRepository usersTypeRepository;

    public UsersTypeService(UsersTypeRepository usersTypeRepository) {
        this.usersTypeRepository = usersTypeRepository;
    }

    public List<UsersType> getAll() {
        return usersTypeRepository.findAll();
    }
}

