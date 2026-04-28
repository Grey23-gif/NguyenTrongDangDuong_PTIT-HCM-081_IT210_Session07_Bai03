package com.re.bt3.controller;

import com.re.bt3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/food")
public class FoodController {

    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";
    private static final List<Food> foodList = new ArrayList<>();

    @ModelAttribute("categories")
    public List<String> loadCategories() {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        if (!model.containsAttribute("food")) {
            model.addAttribute("food", new Food());
        }
        return "food-add";
    }

    @PostMapping("/add")
    public String addFood(
            @ModelAttribute("food") Food food,
            @RequestParam("image") MultipartFile file,
            Model model,
            RedirectAttributes redirectAttributes
    ) throws IOException {

        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng đính kèm ảnh món ăn.");
            return "food-add";
        }

        String originalFileName = file.getOriginalFilename();

        if (originalFileName == null || originalFileName.trim().isEmpty()) {
            model.addAttribute("error", "Tên file không hợp lệ.");
            return "food-add";
        }

        String lowerFileName = originalFileName.toLowerCase();

        if (!(lowerFileName.endsWith(".jpg")
                || lowerFileName.endsWith(".jpeg")
                || lowerFileName.endsWith(".png"))) {
            model.addAttribute("error", "Chỉ chấp nhận file ảnh .jpg, .jpeg, .png.");
            return "food-add";
        }

        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá tiền phải lớn hơn hoặc bằng 0.");
            return "food-add";
        }

        File uploadFolder = new File(UPLOAD_DIR);
        if (!uploadFolder.exists()) {
            uploadFolder.mkdirs();
        }

        String savedFileName = System.currentTimeMillis() + "_" + originalFileName;
        File savedFile = new File(UPLOAD_DIR + savedFileName);

        file.transferTo(savedFile);

        food.setImageName(savedFileName);
        foodList.add(food);
        redirectAttributes.addFlashAttribute("success", "Thêm món ăn thành công!");

        return "redirect:/food/add";
    }
}