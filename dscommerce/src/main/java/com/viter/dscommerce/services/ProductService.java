package com.viter.dscommerce.services;

import com.viter.dscommerce.dto.ProductDTO;
import com.viter.dscommerce.entities.Product;
import com.viter.dscommerce.repositories.ProductRepository;
import com.viter.dscommerce.services.exceptions.DataBaseException;
import com.viter.dscommerce.services.exceptions.ResourceNotFoudException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    @Transactional(readOnly = true)
    public ProductDTO findById(Long id){
        Product product = repository.findById(id).orElseThrow(
                () -> new ResourceNotFoudException("Recurso não encontrado"));
        return new ProductDTO(product);
    }

    @Transactional(readOnly = true)
    public Page<ProductDTO> findAll(String name, Pageable pageable){
        Page<Product> result = repository.searchByName(name, pageable);
        return result.map(x -> new ProductDTO(x));
    }

    @Transactional
    public ProductDTO insert(ProductDTO dto){
        Product entitty = new Product();
        copyDtoToEntity(dto, entitty);
        entitty = repository.save(entitty);
        return new ProductDTO(entitty);
    }

    @Transactional
    public ProductDTO update(Long id, ProductDTO dto) {
            Product entitty = repository.findById(id)
                            .orElseThrow(() -> new ResourceNotFoudException("Recurso não encontrado"));
            copyDtoToEntity(dto, entitty);
            entitty = repository.save(entitty);
            return new ProductDTO(entitty);
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoudException("Recurso não encontrado");
        }
        try {
            repository.deleteById(id);
        }
        catch (DataIntegrityViolationException e) {
            throw new  DataBaseException("Falha de integridade referencial");
        }
    }

    private void copyDtoToEntity(ProductDTO dto, Product entitty) {
        entitty.setName(dto.getName());
        entitty.setDescription(dto.getDescription());
        entitty.setPrice(dto.getPrice());
        entitty.setImgUrl(dto.getImgUrl());
    }
}
