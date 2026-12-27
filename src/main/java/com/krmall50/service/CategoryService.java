package com.krmall50.service;

import com.krmall50.model.Category;
import com.krmall50.model.Customer;
import com.krmall50.repository.CategoryRepository;
import com.krmall50.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category find(long id){
        return categoryRepository.find(id);
    }
    public Long save(Category category){
        if(category == null) return null;
        if(category.getName() == null) return null;
        return categoryRepository.save(category);
    }

    public Long remove(Category category){
        if(!exists(category)) return null;
        return categoryRepository.remove(category);
    }

    public Long update(Category category){
        if(!exists(category)) return null;
        return categoryRepository.update(category);
    }
    public List<Category> findAll(){
        return categoryRepository.findAll();
    }

    public boolean exists(Category category){
        if(category == null) return false;
        Category category1 = categoryRepository.find(category.getId());
        if (category1 == null) return false;
        return category1.getId() == category.getId();
    }
    @Deprecated
    public Long updateRollbackTest(Category category){
        if(!exists(category)) return null;
        categoryRepository.update(category);
        throw new RuntimeException("testing rollback");
    }
}
