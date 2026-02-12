package com.cdac.controller;

import com.cdac.dto.*;
import com.cdac.entity.User;
import com.cdac.repository.UserRepository;
import com.cdac.security.JwtUtils;
import com.cdac.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserRegistrationDto dto) {
        try {
            User user = userService.registerUser(dto);
            return ResponseEntity.ok(mapToDto(user));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Links vendor business details to existing user account
    @PostMapping("/vendor-register")
    public ResponseEntity<?> registerVendor(@RequestBody VendorDto vendorDto) {
        try {
            userService.registerVendor(vendorDto);
            return ResponseEntity.ok("Vendor details added successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Links shop details to existing user account
    @PostMapping("/shopkeeper-register")
    public ResponseEntity<?> registerShopkeeper(@RequestBody ShopkeeperDto shopkeeperDto) {
        try {
            userService.registerShopkeeper(shopkeeperDto);
            return ResponseEntity.ok("Shopkeeper details added successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Authenticates credentials and issues JWT token with user ID and role
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody UserLoginDto dto) {
        try {
            User user = userRepository.findByEmail(dto.getEmail())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            if (passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
                final String jwt = jwtUtils.generateToken(
                        new org.springframework.security.core.userdetails.User(
                                user.getEmail(), user.getPassword(),
                                java.util.Collections.singletonList(
                                        new org.springframework.security.core.authority.SimpleGrantedAuthority(
                                                "ROLE_" + user.getRole().name()))),
                        user.getId(),
                        user.getRole().name().toLowerCase());

                return ResponseEntity.ok(new JwtResponse(jwt, mapToDto(user)));
            } else {
                return ResponseEntity.status(401).body("Invalid password");
            }

        } catch (Exception e) {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
    }

    // Gets current user from JWT token
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(HttpServletRequest request) {
        try {
            String token = jwtUtils.extractTokenFromRequest(request);
            if (token != null) {
                String email = jwtUtils.extractUsername(token);
                User user = userService.findUserByEmail(email);
                return ResponseEntity.ok(mapToDto(user));
            }
            return ResponseEntity.status(401).body(Map.of("error", "No valid token found"));
        } catch (Exception e) {
            return ResponseEntity.status(401).body(Map.of("error", "Invalid token"));
        }
    }

    // Converts User entity to DTO with vendor/shopkeeper IDs if applicable
    private UserResponseDto mapToDto(User user) {
        UserResponseDto userDto = new UserResponseDto();
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        userDto.setPhone(user.getPhone());
        userDto.setAddress(user.getAddress());
        userDto.setRole(user.getRole());

        if (user.getShopkeeper() != null) {
            userDto.setShopkeeperId(user.getShopkeeper().getId());
        }
        if (user.getVendor() != null) {
            userDto.setVendorId(user.getVendor().getId());
        }
        return userDto;
    }

    @GetMapping("/vendors")
    public ResponseEntity<?> getAllVendors() {
        try {
            return ResponseEntity.ok(userService.getAllVendors());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/shopkeepers")
    public ResponseEntity<?> getAllShopkeepers() {
        try {
            return ResponseEntity.ok(userService.getAllShopkeepers());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/vendors/{id}")
    public ResponseEntity<?> deleteVendor(@PathVariable Long id) {
        try {
            userService.deleteVendor(id);
            return ResponseEntity.ok("Vendor deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/shopkeepers/{id}")
    public ResponseEntity<?> deleteShopkeeper(@PathVariable Long id) {
        try {
            userService.deleteShopkeeper(id);
            return ResponseEntity.ok("Shopkeeper deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody UserUpdateRequest request) {
        try {
            User user = userRepository.findById(Objects.requireNonNull(id, "User Id must not be null"))
                    .orElseThrow(() -> new RuntimeException("User not found"));

            user.setName(request.getName());
            user.setPhone(request.getPhone());
            user.setAddress(request.getAddress());

            userRepository.save(user);
            return ResponseEntity.ok(mapToDto(user));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
