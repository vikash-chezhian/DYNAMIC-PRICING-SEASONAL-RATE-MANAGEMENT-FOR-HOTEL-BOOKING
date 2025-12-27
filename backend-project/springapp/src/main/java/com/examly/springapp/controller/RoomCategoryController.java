package com.examly.springapp.controller;

import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.RoomCategory;
import org.springframework.data.domain.*;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    private static List<RoomCategory> categories = new ArrayList<>();

    @PostMapping
    public ResponseEntity<RoomCategory> add(@RequestBody(required=false) RoomCategory c) {
        if (c == null || c.getCategoryName() == null)
            return ResponseEntity.badRequest().build();

        c.setCategoryId(categories.size() + 1);
        categories.add(c);
        return new ResponseEntity<>(c, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RoomCategory>> getAll() {
        if (categories.isEmpty())
            return ResponseEntity.noContent().build();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        return categories.stream()
                .filter(c -> c.getCategoryId() == id)
                .findFirst()
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Room category not found"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody RoomCategory rc) {
        for (RoomCategory c : categories) {
            if (c.getCategoryId() == id) {
                c.setCategoryName(rc.getCategoryName());
                return ResponseEntity.ok(c);
            }
        }
        return ResponseEntity.status(404).body("Room category not found");
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<RoomCategory>> paginate(
            @PathVariable int page,
            @PathVariable int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.unsorted());
        int start = page * size;
        int end = Math.min(start + size, categories.size());
        List<RoomCategory> subList = start >= categories.size() ? new ArrayList<>() : categories.subList(start, end);
        Page<RoomCategory> pg = new PageImpl<>(subList, pageable, categories.size());
        return ResponseEntity.ok(pg);
    }

    @DeleteMapping("/{id}")
    public void delete() {}
}
