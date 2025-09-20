package me.pruchafil.socnetwork.service.impl;

import me.pruchafil.socnetwork.model.entity.User;
import me.pruchafil.socnetwork.repository.UserRepository;
import me.pruchafil.socnetwork.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User addUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public Boolean updateUser(int id, User user) {
        Optional<User> opt = getUser(id);
        if (opt.isEmpty()) {
            return false;
        }

        User foundUser = opt.get();

        foundUser.setUsername(user.getUsername());
        foundUser.setEmail(user.getEmail());
        foundUser.setPassword(user.getPassword());
        foundUser.setInactive(user.getInactive());

        userRepository.save(foundUser);
        return true;
    }

    @Override
    public Optional<User> getUser(int id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<User> getUser(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public Page<User> getUsers(int page, int pageSize, Boolean ignoreInactive) {
        if (ignoreInactive) {
            return userRepository.findAllByInactive(false, PageRequest.of(page, pageSize));
        }

        return userRepository.findAll(PageRequest.of(page, pageSize));
    }
}
