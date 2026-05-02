package com.re.bai5.controller;

import com.re.bai5.dto.TourDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/tour")
public class TourController {
    @GetMapping("/add")
    public String showTourForm(Model model){
        model.addAttribute("tour", new TourDto());

        return "create-tour";
    }

    @PostMapping("/add")
    public String createTour(
            @Valid @ModelAttribute("tour") TourDto tour,
            BindingResult bindingResult,
            Model model
    ){
        if(bindingResult.hasErrors()){
            return "create-tour";
        }

        model.addAttribute("success", "Thêm tour thành công !!!");

        return "redirect:/tour/add";
    }
}
