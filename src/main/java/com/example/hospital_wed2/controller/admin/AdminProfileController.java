package com.example.hospital_wed2.controller.admin;

import com.example.hospital_wed2.dto.profile.UserProfileResponse;
import com.example.hospital_wed2.service.profile.ProfileService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/profile")
public class AdminProfileController {

    private final ProfileService profileService;

    public AdminProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public String getAdminOwnProfile(Model model,
                                     HttpServletRequest request) {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        String username = auth.getName();

        try {
            UserProfileResponse response =
                    profileService.getMyProfile(username);

            model.addAttribute("profile", response);

        } catch (IllegalArgumentException e) {

            model.addAttribute("profile",
                    new UserProfileResponse());

            model.addAttribute("error",
                    e.getMessage());
        }

        // QUAN TRỌNG
        model.addAttribute("currentUri",
                request.getRequestURI());

        return "admin/profile";
    }
}