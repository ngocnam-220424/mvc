package com.demo.mvc.repository;

import com.demo.mvc.entity.Product;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Trả toàn bộ sản phẩm theo ngôn ngữ (không lọc)
    @Query(value =
            "SELECT " +
                    "  p.product_id, " +
                    "  pt.product_name, " +
                    "  pct.category_name, " +
                    "  p.price, " +
                    "  p.weight " +
                    "FROM products p " +
                    "LEFT JOIN product_translation pt " +
                    "  ON p.product_id = pt.product_id AND pt.language_id = :lang " +
                    "LEFT JOIN product_category pc " +
                    "  ON p.product_category_id = pc.product_category_id " +
                    "LEFT JOIN product_category_translation pct " +
                    "  ON pc.product_category_id = pct.product_category_id AND pct.language_id = :lang " +
                    "ORDER BY p.product_id",
            nativeQuery = true)
    List<Object[]> findProductsByLanguage(@Param("lang") String lang);

    // Tìm kiếm theo tên sản phẩm hoặc tên danh mục (CHỈ trả về dòng khớp)
    @Query(value =
            "SELECT " +
                    "  p.product_id, " +
                    "  pt.product_name, " +
                    "  pct.category_name, " +
                    "  p.price, " +
                    "  p.weight " +
                    "FROM products p " +
                    "LEFT JOIN product_translation pt " +
                    "  ON p.product_id = pt.product_id AND pt.language_id = :lang " +
                    "LEFT JOIN product_category pc " +
                    "  ON p.product_category_id = pc.product_category_id " +
                    "LEFT JOIN product_category_translation pct " +
                    "  ON pc.product_category_id = pct.product_category_id AND pct.language_id = :lang " +
                    "WHERE (pt.product_name COLLATE utf8mb4_general_ci LIKE CONCAT('%', :kw, '%') " +
                    "    OR pct.category_name COLLATE utf8mb4_general_ci LIKE CONCAT('%', :kw, '%')) " +
                    "ORDER BY p.product_id",
            nativeQuery = true)
    List<Object[]> searchByLanguageAndKeyword(@Param("lang") String lang,
                                              @Param("kw") String kw);
}
