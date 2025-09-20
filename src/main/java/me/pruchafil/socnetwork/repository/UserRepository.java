package me.pruchafil.socnetwork.repository;

import me.pruchafil.socnetwork.model.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Integer>, PagingAndSortingRepository<User, Integer> {
    Page<User> findAllByInactive(Boolean inactive, Pageable pageable);
    Optional<User> findByEmail(String email);
}
