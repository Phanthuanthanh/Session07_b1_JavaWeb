package com.restaurant.b1.controller;

import com.restaurant.b1.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/merchant")
public class RestaurantController {

    @GetMapping("/update-profile")
    public String showForm(Model model) {
        // Kiểm tra xem model đã có object chưa, nếu chưa mới thêm mới
        if (!model.containsAttribute("restaurantProfile")) {
            model.addAttribute("restaurantProfile", new RestaurantProfile());
        }
        return "profile";
    }

    @PostMapping("/update-profile")
    public String updateProfile(@ModelAttribute("restaurantProfile") RestaurantProfile profile) {
        // In ra console để bạn kiểm tra dữ liệu đã chuẩn chưa
        System.out.println("Binding Success!");
        System.out.println("Tên nhà hàng: " + profile.getName());
        System.out.println("Trạng thái mở cửa: " + profile.isActive());

        return "redirect:/merchant/update-profile";
    }
}