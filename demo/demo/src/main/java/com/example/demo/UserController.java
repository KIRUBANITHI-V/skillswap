package com.example.demo;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository repo;
    public UserController(UserRepository repo) { this.repo = repo; }

    @GetMapping
    public List<User> getAll() { return repo.findAll(); }

    // 👇 1. COUNT - Frontend la kaatum
    @GetMapping("/count")
    public long count() {
        return repo.count();
    }

    // 👇 2. REGISTER - Duplicate ah stop pannum!
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        // 👇 Same mail la already register irundha, save pannama return pannidu!
        if (repo.existsByEmail(user.getEmail())) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Email already registered da! Login pannu!");
            return ResponseEntity.badRequest().body(error);
        }
        // 👇 Pudhu user - Blocked false ah vechu save pannu
        user.setBlocked(false);
        user.setBlockReason(null);
        User saved = repo.save(user);
        return ResponseEntity.ok(saved);
    }

    // 👇 3. LOGIN - Block aana payyan login panna mudiyadhu!
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginReq) {
        User user = repo.findByEmail(loginReq.getEmail());
        if (user == null || !user.getPassword().equals(loginReq.getPassword())) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Email / Password thappu da!");
            return ResponseEntity.badRequest().body(error);
        }
        // 👇 Block check - Block aana, login ah vidamaatam!
        if (user.isBlocked()) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "You are blocked: " + user.getBlockReason());
            error.put("blocked", "true");
            return ResponseEntity.status(403).body(error);
        }
        return ResponseEntity.ok(user);
    }

    // 👇 4. BLOCK USER - Admin la irundhu block pannum
    @PutMapping("/{id}/block")
    public ResponseEntity<?> blockUser(@PathVariable Long id, @RequestBody Map<String,String> body) {
        User u = repo.findById(id).orElse(null);
        if (u == null) {
            return ResponseEntity.badRequest().body("User illa da!");
        }
        u.setBlocked(true);
        u.setBlockReason(body.get("reason"));
        return ResponseEntity.ok(repo.save(u));
    }

    // 👇 5. UNBLOCK USER - Thumba active pannum
    @PutMapping("/{id}/unblock")
    public ResponseEntity<?> unblockUser(@PathVariable Long id) {
        User u = repo.findById(id).orElse(null);
        if (u == null) {
            return ResponseEntity.badRequest().body("User illa da!");
        }
        u.setBlocked(false);
        u.setBlockReason(null);
        return ResponseEntity.ok(repo.save(u));
    }
}