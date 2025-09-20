package me.pruchafil.socnetwork.controller;

import me.pruchafil.socnetwork.model.dto.get.GetLoginTokenDto;
import me.pruchafil.socnetwork.model.dto.post.LoginDto;
import me.pruchafil.socnetwork.model.entity.User;
import me.pruchafil.socnetwork.provider.JwtProvider;
import me.pruchafil.socnetwork.service.RoleService;
import me.pruchafil.socnetwork.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private JwtProvider jwtProvider;

    @PostMapping
    public ResponseEntity<GetLoginTokenDto> login(@RequestBody LoginDto loginDto) {
        String email = loginDto.getEmail();
        Optional<User> optUser = userService.getUser(email);

        if (optUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User user = optUser.get();

        if (!user.getPassword().equals(loginDto.getPassword())) {
            return ResponseEntity.status(HttpStatusCode.valueOf(401)).build();
        }

        List<String> roles = roleService.get(user.getId());

        String token = jwtProvider.generateToken(loginDto.getEmail(), roles);
        return ResponseEntity.ok(new GetLoginTokenDto(user.getEmail(), token));
    }

}
