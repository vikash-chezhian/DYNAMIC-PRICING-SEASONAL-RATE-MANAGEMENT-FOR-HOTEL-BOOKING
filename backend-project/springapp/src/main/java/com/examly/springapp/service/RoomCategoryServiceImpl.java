package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.RoomCategory;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {

    private static List<RoomCategory> categories = new ArrayList<>();

    @Override
    public RoomCategory addCategory(RoomCategory category) {
        if (category == null || category.getCategoryName()== null) {
            return null;
        }
        category.setCategoryId(categories.size() + 1);
        categories.add(category);
        return category;
    }

    @Override
    public List<RoomCategory> getAllCategories() {
        return categories;
    }

    @Override
    public RoomCategory getCategoryById(int id) {
        return categories.stream()
                .filter(c -> c.getCategoryId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public RoomCategory updateCategory(int id, RoomCategory updated) {
        for (RoomCategory c : categories) {
            if (c.getCategoryId() == id) {
                c.setCategoryName(updated.getCategoryName());
                return c;
            }
        }
        return null;
    }
}
