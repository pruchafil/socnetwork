package me.pruchafil.socnetwork.controller;

import me.pruchafil.socnetwork.model.Roles;
import me.pruchafil.socnetwork.model.dto.post.AddAdminBlockDto;
import me.pruchafil.socnetwork.model.dto.post.AddAdminUnblockDto;
import me.pruchafil.socnetwork.model.entity.Admin;
import me.pruchafil.socnetwork.model.entity.AdminBlock;
import me.pruchafil.socnetwork.model.entity.AdminUnblock;
import me.pruchafil.socnetwork.model.entity.User;
import me.pruchafil.socnetwork.provider.JwtProvider;
import me.pruchafil.socnetwork.service.AdminService;
import me.pruchafil.socnetwork.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminService adminService;
    @Autowired
    private UserService userService;

    @Autowired
    private JwtProvider jwtProvider;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<Admin> getAdmin(@PathVariable Integer id) {
        Optional<Admin> admin = adminService.get(id);

        return admin.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/block/{id}")
    public ResponseEntity<HttpStatusCode> blockUser(@PathVariable Integer id,
                                                    @RequestBody AddAdminBlockDto dto,
                                                    @RequestHeader("Authorization") String token,
                                                    UriComponentsBuilder builder) {
        Optional<User> optUser = userService.getUser(jwtProvider.getUsernameFromToken(token));

        if (optUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        AdminBlock block = new AdminBlock();
        block.setReason(dto.getReason());


        Optional<AdminBlock> newAdminBlock = adminService.createBlock(optUser.get().getAdmin().getId(), id, block);
        if (newAdminBlock.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        URI uri = builder.path("/block/{id}").buildAndExpand(newAdminBlock.get().getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/unblock/{id}")
    public ResponseEntity<HttpStatusCode> unblockUser(@PathVariable Integer id,
                                                    @RequestBody AddAdminUnblockDto dto,
                                                    @RequestHeader("Authorization") String token,
                                                    UriComponentsBuilder builder) {
        Optional<User> optUser = userService.getUser(jwtProvider.getUsernameFromToken(token));

        if (optUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        AdminUnblock block = new AdminUnblock();
        block.setReason(dto.getReason());


        Optional<AdminUnblock> newAdminBlock = adminService.createUnblock(optUser.get().getAdmin().getId(), id, block);
        if (newAdminBlock.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        URI uri = builder.path("/block/{id}").buildAndExpand(newAdminBlock.get().getId()).toUri();
        return ResponseEntity.created(uri).build();
    }
}
