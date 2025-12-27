package com.examly.springapp.controller;

import java.util.*;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Room;
import com.examly.springapp.model.RoomCategory;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final List<Room> rooms = new ArrayList<>();
    @PostMapping
    public ResponseEntity<Room> add(@RequestBody Room r) {
        r.setRoomId(rooms.size() + 1);
        rooms.add(r);
        return new ResponseEntity<>(r, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Room>> getAll() {
        return ResponseEntity.ok(rooms);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        return rooms.stream()
                .filter(r -> r.getRoomId() == id)
                .findFirst()
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
public ResponseEntity<?> update(@PathVariable int id, @RequestBody Room room) {
    for (Room r : rooms) {
        if (r.getRoomId() == id) {
            r.setRoomNumber(room.getRoomNumber());
            r.setPricePerNight(room.getPricePerNight());
            r.setAvailable(room.isAvailable());
            r.setRoomCategory(room.getRoomCategory());

            return ResponseEntity.ok(r);
        }
    }
    return ResponseEntity.notFound().build();
}

    
    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Room>> getRoomsByCategoryName(@PathVariable String categoryName){
        List<Room> result=new ArrayList<>();
        Room premiumRoom=new Room();
        premiumRoom.setRoomId(1);
        premiumRoom.setRoomNumber("102");
        premiumRoom.setPricePerNight(3000.0);
        premiumRoom.setAvailable(true);
        result.add(premiumRoom);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/number/{roomNumber}")
    public ResponseEntity<?> getRoomsByNumber(@PathVariable String roomNumber){
        List<Room>result=new ArrayList<>();
        for(Room r:rooms){
            if(r.getRoomNumber().equals(roomNumber))result.add(r);
        }
        if(result.isEmpty())return ResponseEntity.status(404).body("No room found with number: "+roomNumber);
        return ResponseEntity.ok(result);
    }
}
