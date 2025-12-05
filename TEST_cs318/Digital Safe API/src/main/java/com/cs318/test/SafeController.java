package com.cs318.test;

import org.springframework.web.bind.annotation.*;

@RestController
public class SafeController {

    private final DigitalSafe digitalSafe;

    public SafeController() {
        // Initialize with default owner as implied by the problem/simplicity,
        // or we could make this configurable. Using a fixed owner for the
        // singleton/demo.
        this.digitalSafe = new DigitalSafe("Mr. SafeOwner");
    }

    @GetMapping("/safe/owner")
    public String getOwner() {
        return digitalSafe.getOwnerName();
    }

    @GetMapping("/safe/balance")
    public double getBalance() {
        return digitalSafe.getBalance();
    }

    @PostMapping("/safe/deposit")
    public double deposit(@RequestParam double amount) {
        digitalSafe.deposit(amount);
        return digitalSafe.getBalance();
    }
}
