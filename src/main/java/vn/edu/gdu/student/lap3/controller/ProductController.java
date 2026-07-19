package vn.edu.gdu.student.lap3.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import vn.edu.gdu.student.lap3.model.Product;
import vn.edu.gdu.student.lap3.service.ProductService;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping
    public String products(Model model) {

        model.addAttribute("products", service.getAllProducts());

        return "products";
    }

    @GetMapping("/add")
    public String showForm(Model model) {

        model.addAttribute("product", new Product());

        return "add-product";
    }

    @PostMapping("/add")
    public String addProduct(
            @Valid @ModelAttribute Product product,
            BindingResult result
    ) {

        if (result.hasErrors()) {

            return "add-product";
        }

        service.addProduct(product);

        return "redirect:/products";

    }

    @GetMapping("/{id}")
    public String detail(
            @PathVariable int id,
            Model model
    ) {

        model.addAttribute("product", service.findById(id));

        return "product-detail";

    }

}