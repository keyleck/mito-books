package com.mitocode.mitobooks.service.impl;

import com.mitocode.mitobooks.model.Category;
import com.mitocode.mitobooks.repository.CategoryRep;
import com.mitocode.mitobooks.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRep repo;

    @Override
    public Category save(Category category) {
        return repo.save(category);
    }

    @Override
    public Category update(Integer id, Category category) {
        category.setIdCategory(id);
        return repo.save(category);
    }

    @Override
    public List<Category> findAll() {
        return repo.findAll();
    }

    @Override
    public Category findById(Integer id) {
        return repo.findById(id).orElse(new Category(999,"NO CATEGORY"));
    }

    @Override
    public void deleteById(Integer id) {
        repo.deleteById(id);
    }
}
