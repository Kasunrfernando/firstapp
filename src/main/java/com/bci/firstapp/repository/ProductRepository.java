package com.bci.firstapp.repository;

import com.bci.firstapp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Barcode එක මගින් Product එක සොයා ගැනීමට අවශ්‍ය නම් මෙහි query එකක් ලිවිය හැක
}