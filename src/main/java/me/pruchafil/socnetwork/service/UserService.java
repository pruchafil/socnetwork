package me.pruchafil.socnetwork.service;

import me.pruchafil.socnetwork.model.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UserService {
    User addUser(User user);
    Boolean updateUser(int id, User user);
    Optional<User> getUser(int id);
    Optional<User> getUser(String email);
    Page<User> getUsers(int page, int pageSize, Boolean ignoreInactive);
}
