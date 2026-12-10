package fr.simplon.domedespuys.repository;

import fr.simplon.domedespuys.entity.Image;
import fr.simplon.domedespuys.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImageRepository extends JpaRepository<Image, Long> {
//    List<Image> findAllByProduct(Product product);
    Page<Image> findAllByProduct(Product product, Pageable pageable);
}
