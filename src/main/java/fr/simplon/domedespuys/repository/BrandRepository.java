package fr.simplon.domedespuys.repository;

import fr.simplon.domedespuys.entity.Brand;
import fr.simplon.domedespuys.entity.SluggerInterface;
import fr.simplon.domedespuys.view.ProductView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Long> {

    // SELECT b.* FROM brand b WHERE b.slug = ?
//    Optional<Brand> findBySlug(String slug);
Page<Brand> findBySlug(SluggerInterface slug, Pageable pageable);
}
