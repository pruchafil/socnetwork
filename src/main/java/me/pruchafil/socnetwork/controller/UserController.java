package me.pruchafil.socnetwork.controller;

import jakarta.validation.Valid;
import me.pruchafil.socnetwork.model.dto.get.GetUserDetailedDto;
import me.pruchafil.socnetwork.model.dto.get.GetUserDto;
import me.pruchafil.socnetwork.model.dto.patch.PatchUserDto;
import me.pruchafil.socnetwork.model.dto.post.AddUserDto;
import me.pruchafil.socnetwork.model.dto.put.PutUserDto;
import me.pruchafil.socnetwork.model.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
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

    private HashMap<Integer, User> users = new HashMap<>();

    @GetMapping("/{id}")
    public ResponseEntity<GetUserDetailedDto> getUser(@PathVariable Integer id) {
        User u = users.getOrDefault(id, null);

        if (u == null) {
            return ResponseEntity.notFound().build();
        }

        GetUserDetailedDto dto = new GetUserDetailedDto(u.getId(), u.getUsername(), u.getEmail(), u.getPassword(), u.getCreated());
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<GetUserDto>> getUsers() {
        List<User> list = users.values().stream().toList();
        List<GetUserDto> dtos = list.stream().filter(u -> !u.getInactive()).map(
                (u) -> {
                    return new GetUserDto(u.getId(), u.getUsername(), u.getEmail());
        }).toList();

        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<HttpStatusCode> createUser(@RequestBody @Valid AddUserDto form, UriComponentsBuilder builder) {
        Optional<Integer> maxIdOpt = users.keySet().stream().max(Integer::compareTo);
        int newId = maxIdOpt.orElse(0) + 1;
        User newUser = new User(newId, form.getUsername(), form.getEmail(), form.getPassword(), LocalDateTime.now(), Boolean.FALSE);
        users.put(newId, newUser);
        URI uri = builder.path("/user/").buildAndExpand(newId).toUri();
        return ResponseEntity.created(uri).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<HttpStatusCode> putUser(@PathVariable Integer id, @RequestBody @Valid PutUserDto form, UriComponentsBuilder builder) {
        User u = users.getOrDefault(id, null);
        if (u == null) {
            return ResponseEntity.notFound().build();
        }

        User newUser = new User(id, form.getUsername(), form.getEmail(), form.getPassword(), u.getCreated(), form.getInactive());
        users.put(id, newUser);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<HttpStatusCode> patchUser(@PathVariable Integer id, @Valid @RequestBody PatchUserDto form, UriComponentsBuilder builder) {
        User u = users.getOrDefault(id, null);
        if (u == null) {
            return ResponseEntity.notFound().build();
        }

        User newUser = new User(id,
                form.getUsername() == null ? u.getUsername() : form.getUsername(),
                form.getEmail() == null ? u.getEmail() : form.getEmail(),
                form.getPassword()== null ? u.getPassword() : form.getPassword(),
                u.getCreated(),
                form.getInactive() == null ? u.getInactive() : form.getInactive()
        );

        users.put(id, newUser);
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
}
