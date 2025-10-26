

package com.demo.mvc.controller;

import com.demo.mvc.entity.Product;
import com.demo.mvc.entity.ProductCategory;
import com.demo.mvc.service.ProductCategoryService;
import com.demo.mvc.service.ProductService;
import java.math.BigDecimal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping({"/products"})
public class ProductController {
    private final ProductService productService;
    private final ProductCategoryService categoryService;

    public ProductController(ProductService productService, ProductCategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", this.productService.findAll());
        return "products";
    }

    @GetMapping({"/new"})
    public String form(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", this.categoryService.findAll());
        return "product_form";
    }

    @PostMapping({"/save"})
    public String save(@RequestParam BigDecimal Price, @RequestParam BigDecimal Weight, @RequestParam Integer ProductCategoryID) {
        Product p = new Product();
        p.setPrice(Price);
        p.setWeight(Weight);
        ProductCategory c = new ProductCategory();
        c.setProduct_category_id(ProductCategoryID);
        p.setCategory(c);
        this.productService.save(p);
        return "redirect:/products";
    }
}
