package me.pruchafil.socnetwork.service.impl;

import me.pruchafil.socnetwork.model.entity.Admin;
import me.pruchafil.socnetwork.model.entity.AdminBlock;
import me.pruchafil.socnetwork.model.entity.AdminUnblock;
import me.pruchafil.socnetwork.model.entity.User;
import me.pruchafil.socnetwork.repository.AdminBlockRepository;
import me.pruchafil.socnetwork.repository.AdminRepository;
import me.pruchafil.socnetwork.repository.AdminUnblockRepository;
import me.pruchafil.socnetwork.service.AdminService;
import me.pruchafil.socnetwork.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService {
    @Autowired private AdminBlockRepository adminBlockRepository;
    @Autowired private AdminUnblockRepository adminUnblockRepository;
    @Autowired private AdminRepository adminRepository;
    @Autowired private UserService userService;

    @Override
    public Optional<Admin> get(Integer adminId) {
        return adminRepository.findById(adminId);
    }

    @Override
    public Boolean remove(Integer adminId) {
        Optional<Admin> optAdmin = get(adminId);

        if (optAdmin.isEmpty()) {
            return false;
        }

        adminRepository.delete(optAdmin.get());
        return true;
    }

    @Override
    public Optional<AdminBlock> createBlock(Integer blockingAdmin, Integer blockedUser, AdminBlock adminBlock) {
        Optional<User> user = userService.getUser(blockedUser);
        if (user.isEmpty()) {
            return Optional.empty();
        }

        Optional<Admin> admin = adminRepository.findById(blockingAdmin);

        if (admin.isEmpty()) {
            return Optional.empty();
        }

        adminBlock.setAdmin(admin.get());
        adminBlock.setUser(user.get());

        return Optional.of(adminBlockRepository.save(adminBlock));
    }

    @Override
    public Optional<AdminUnblock> createUnblock(Integer unblockingAdmin, Integer unblockedUser, AdminUnblock adminUnblock) {
        Optional<User> user = userService.getUser(unblockedUser);
        if (user.isEmpty()) {
            return Optional.empty();
        }

        Optional<Admin> admin = adminRepository.findById(unblockingAdmin);

        if (admin.isEmpty()) {
            return Optional.empty();
        }

        adminUnblock.setAdmin(admin.get());
        adminUnblock.setUser(user.get());

        return Optional.of(adminUnblockRepository.save(adminUnblock));
    }
}
