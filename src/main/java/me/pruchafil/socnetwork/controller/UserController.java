package me.pruchafil.socnetwork.controller;

import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Valid;
import me.pruchafil.socnetwork.model.Roles;
import me.pruchafil.socnetwork.model.dto.get.GetUserDetailedDto;
import me.pruchafil.socnetwork.model.dto.get.GetUserDto;
import me.pruchafil.socnetwork.model.dto.patch.PatchUserDto;
import me.pruchafil.socnetwork.model.dto.post.AddUserDto;
import me.pruchafil.socnetwork.model.dto.put.PutUserDto;
import me.pruchafil.socnetwork.model.entity.User;
import me.pruchafil.socnetwork.provider.JwtProvider;
import me.pruchafil.socnetwork.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private JwtProvider jwtProvider;

    @Autowired
    private UserService userService;

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/{id}")
    public ResponseEntity<GetUserDetailedDto> getUser(@PathVariable Integer id) {
        Optional<User> uOpt = userService.getUser(id);

        if (uOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User u = uOpt.get();

        GetUserDetailedDto dto = new GetUserDetailedDto(u.getId(), u.getUsername(), u.getEmail(), u.getPassword(), u.getCreated());
        return ResponseEntity.ok(dto);
    }

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping
    public ResponseEntity<Page<GetUserDto>> getUsers(@RequestParam(required = false, defaultValue = "0")
                                                         Integer page,
                                                     @RequestParam(required = false, defaultValue = "50")
                                                     Integer pageSize,
                                                     @RequestHeader("Authorization") String token) {
        List<String> roles = jwtProvider.getRolesFromToken(token);

        if (roles.contains(Roles.ROLE_ADMIN)) {
            return ResponseEntity.ok(
                    userService.getUsers(page, pageSize, false).map(u ->
                            new GetUserDto(u.getId(), u.getUsername(), u.getEmail())
                    )
            );
        } else {
            return ResponseEntity.ok(
                    userService.getUsers(page, pageSize, true).map(u ->
                            new GetUserDto(u.getId(), u.getUsername(), u.getEmail())
                    )
            );
        }


    }

    @PostMapping
    public ResponseEntity<HttpStatusCode> createUser(@RequestBody @Valid AddUserDto form, UriComponentsBuilder builder) {
        User newUser = new User(null, form.getUsername(), form.getEmail(), form.getPassword(), LocalDateTime.now(), Boolean.FALSE);
        User u = userService.addUser(newUser);

        URI uri = builder.path("/user/").buildAndExpand(u.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<HttpStatusCode> putUser(@PathVariable Integer id, @RequestBody @Valid PutUserDto form, UriComponentsBuilder builder) {
        User newUser = new User(id, form.getUsername(), form.getEmail(), form.getPassword(), LocalDateTime.now(), form.getInactive());
        Boolean ok = userService.updateUser(id, newUser);
        if (!ok) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<HttpStatusCode> patchUser(@PathVariable Integer id, @Valid @RequestBody PatchUserDto form, UriComponentsBuilder builder) {
        Optional<User> uOpt = userService.getUser(id);

        if (uOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User u = uOpt.get();

        User newUser = new User(id,
                form.getUsername() == null ? u.getUsername() : form.getUsername(),
                form.getEmail() == null ? u.getEmail() : form.getEmail(),
                form.getPassword()== null ? u.getPassword() : form.getPassword(),
                u.getCreated(),
                form.getInactive() == null ? u.getInactive() : form.getInactive()
        );

        userService.updateUser(id, newUser);
        return ResponseEntity.ok().build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public Map<String, String> handleUniqueExceptions(DataIntegrityViolationException ex) {
        Map<String, String> errors = new HashMap<>();
        int i = 0;
        for (Throwable t = ex.getCause(); t != null; t = t.getCause(), i++) {
            errors.put("cause " + i, t.getMessage());
        }
        return errors;
    }
}
