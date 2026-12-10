package fr.simplon.domedespuys.service.interfaces.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ICollection<T> {

    Page<T> getCollection(Pageable pageable);

}
