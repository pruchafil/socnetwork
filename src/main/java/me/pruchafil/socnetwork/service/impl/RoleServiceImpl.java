package me.pruchafil.socnetwork.service.impl;

import me.pruchafil.socnetwork.model.Roles;
import me.pruchafil.socnetwork.model.entity.User;
import me.pruchafil.socnetwork.repository.UserRepository;
import me.pruchafil.socnetwork.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public List<String> get(int userId) {
        List<String> list = new java.util.ArrayList<>(List.of());

        Optional<User> opt = userRepository.findById(userId);

        if (opt.isEmpty()) {
            return List.of();
        }

        list.add(Roles.ROLE_USER);

        if (opt.get().getAdmin() != null) {
            list.add(Roles.ROLE_ADMIN);
        }

        return list;
    }
}
