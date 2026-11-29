package com.example.demo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
    private String teachSkill;

    // 👇 MISSING - Idhu Illana Learn Filter Work Aagadhu!
    private String learnSkill;

    // 👇 Availability ku
    private String avail;

    // 👇 Online / Offline ku - Backend la Venum na
    private boolean online = false;
    private LocalDateTime lastSeen;

    // 👇 Block ku
    private boolean blocked = false;
    private String blockReason;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getTeachSkill() { return teachSkill; }
    public void setTeachSkill(String teachSkill) { this.teachSkill = teachSkill; }

    public String getLearnSkill() { return learnSkill; }
    public void setLearnSkill(String learnSkill) { this.learnSkill = learnSkill; }

    public String getAvail() { return avail; }
    public void setAvail(String avail) { this.avail = avail; }

    public boolean isOnline() { return online; }
    public void setOnline(boolean online) { this.online = online; }

    public LocalDateTime getLastSeen() { return lastSeen; }
    public void setLastSeen(LocalDateTime lastSeen) { this.lastSeen = lastSeen; }

    public boolean isBlocked() { return blocked; }
    public void setBlocked(boolean blocked) { this.blocked = blocked; }

    public String getBlockReason() { return blockReason; }
    public void setBlockReason(String blockReason) { this.blockReason = blockReason; }
}