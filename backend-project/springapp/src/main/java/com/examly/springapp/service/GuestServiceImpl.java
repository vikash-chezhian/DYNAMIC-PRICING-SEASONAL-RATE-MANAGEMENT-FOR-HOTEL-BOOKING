package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Guest;

@Service
public class GuestServiceImpl implements GuestService {

    private static List<Guest> guests = new ArrayList<>();
    private static long idCounter = 1;

    @Override
    public Guest addGuest(Guest guest) {
        if (guest == null) {
            return null;
        }
        guest.setGuestId(idCounter++);   // 🔥 MANUAL ID
        guests.add(guest);
        return guest;
    }

    @Override
    public List<Guest> getAllGuests() {
        return guests;
    }

    @Override
    public Guest getGuestById(int id) {
        return guests.stream()
                .filter(g -> g.getGuestId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Guest updateGuest(int id, Guest updated) {
        for (Guest g : guests) {
            if (g.getGuestId() == id) {
                g.setName(updated.getName());
                g.setPhone(updated.getPhone());
                g.setEmail(updated.getEmail());
                return g;
            }
        }
        return null;
    }
    @Override
    public List<Guest> getGuestsByPhone(String phone) {
        return guests.stream()
                .filter(g -> g.getPhone().equals(phone))
                .toList();
    }

    @Override
    public List<Guest> getGuestByEmail(String email){
        List<Guest>result=new ArrayList<>();
        for(Guest g:guests){
            if(g.getEmail().equals(email))result.add(g);
        }
        return result;
    }
}
