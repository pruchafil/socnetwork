package me.pruchafil.socnetwork.service;

import me.pruchafil.socnetwork.model.entity.Admin;
import me.pruchafil.socnetwork.model.entity.AdminBlock;
import me.pruchafil.socnetwork.model.entity.AdminUnblock;

import java.util.Optional;

public interface AdminService {
    Optional<Admin> get(Integer adminId);
    Boolean remove(Integer adminId);
    Optional<AdminBlock> createBlock(Integer blockingAdmin, Integer blockedUser, AdminBlock adminBlock);
    Optional<AdminUnblock> createUnblock(Integer unblockingAdmin, Integer unblockedUser, AdminUnblock adminBlock);
}
