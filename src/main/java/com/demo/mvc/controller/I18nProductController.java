package com.demo.mvc.controller;

import com.demo.mvc.repository.ProductRepository;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class I18nProductController {

    private final ProductRepository productRepository;

    public I18nProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping({"/i18n-products"})
    public String i18nProducts(@RequestParam(defaultValue = "VI") String lang,
                               @RequestParam(name = "kw", required = false, defaultValue = "") String kw,
                               Model model) {

        String keyword = kw.trim();

        List<Object[]> rows;
        if (!keyword.isEmpty()) {
            // Có từ khóa -> lọc theo tên sản phẩm hoặc tên danh mục (theo ngôn ngữ lang)
            rows = this.productRepository.searchByLanguageAndKeyword(lang, keyword);
        } else {
            // Không có từ khóa -> trả toàn bộ theo ngôn ngữ lang
            rows = this.productRepository.findProductsByLanguage(lang);
        }

        model.addAttribute("lang", lang);
        model.addAttribute("kw", keyword);
        model.addAttribute("rows", rows);
        return "i18n_products";
    }
}
