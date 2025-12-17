package bd.edu.seu.library.service;

import bd.edu.seu.library.dto.CategoryDTO;
import bd.edu.seu.library.model.Category;
import bd.edu.seu.library.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository repository;

    public List<CategoryDTO> getAllCategories() {
        return repository.findAll().stream().map(cat -> {
            CategoryDTO dto = new CategoryDTO();
            dto.setId(cat.getId());
            dto.setName(cat.getName());
            dto.setDescription(cat.getDescription());
            return dto;
        }).collect(Collectors.toList());
    }

    public long getTotalCategories() {
        return repository.count();
    }
    @Transactional
    public void saveCategory(CategoryDTO dto) {
        Category category = new Category();
        if (dto.getId() != 0) {
            category = repository.findById(dto.getId()).orElse(new Category());
        }
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        repository.save(category);
    }

    @Transactional
    public void deleteCategory(int id) {
        repository.deleteById(id);
    }
}