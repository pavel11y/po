package org.example.pc.controller;

import org.example.pc.model.RoleEnum;
import org.example.pc.model.UserModel;
import org.example.pc.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasAnyAuthority('ADMIN')")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/users")
    public String userView(Model model) {
        model.addAttribute("user_list", userRepository.findAll());
        return "admin-users";
    }

    @GetMapping("/{id}")
    public String detailView(@PathVariable Long id, Model model) {
        model.addAttribute("user_object", userRepository.findById(id).orElseThrow());
        return "admin-info";
    }

    @GetMapping("/{id}/update")
    public String updateView(@PathVariable Long id, Model model) {
        model.addAttribute("user_object", userRepository.findById(id).orElseThrow());
        model.addAttribute("roles", RoleEnum.values());
        return "admin-update";
    }

    @PostMapping("/{id}/update")
    public String updateUser(@RequestParam String username,
                             @RequestParam(name = "roles[]", required = false) String[] roles,
                             @PathVariable Long id) {
        UserModel user = userRepository.findById(id).orElseThrow();
        user.setUsername(username);

        user.getRoles().clear();
        if (roles != null) {
            for (String role : roles) {
                user.getRoles().add(RoleEnum.valueOf(role));
            }
        }

        userRepository.save(user);
        return "redirect:/admin/" + id;
    }
}