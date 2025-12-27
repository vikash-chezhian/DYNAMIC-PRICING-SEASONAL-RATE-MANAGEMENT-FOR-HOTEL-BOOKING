package com.examly.springapp.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Guest;

@Repository
public interface GuestRepo {

    public List<Guest> findByPhone(String phone);

} 