
package com.demo.mvc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.Generated;

@Entity
@Table(
        name = "products"
)
public class Product {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Integer product_id;
    @Column(
            nullable = false
    )
    private BigDecimal price;
    @Column(
            nullable = false
    )
    private BigDecimal weight;
    @ManyToOne
    @JoinColumn(
            name = "product_category_id"
    )
    private ProductCategory category;

    @Generated
    public Integer getProduct_id() {
        return this.product_id;
    }

    @Generated
    public BigDecimal getPrice() {
        return this.price;
    }

    @Generated
    public BigDecimal getWeight() {
        return this.weight;
    }

    @Generated
    public ProductCategory getCategory() {
        return this.category;
    }

    @Generated
    public void setProduct_id(final Integer product_id) {
        this.product_id = product_id;
    }

    @Generated
    public void setPrice(final BigDecimal price) {
        this.price = price;
    }

    @Generated
    public void setWeight(final BigDecimal weight) {
        this.weight = weight;
    }

    @Generated
    public void setCategory(final ProductCategory category) {
        this.category = category;
    }

    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof Product)) {
            return false;
        } else {
            Product other = (Product)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$product_id = this.getProduct_id();
                Object other$product_id = other.getProduct_id();
                if (this$product_id == null) {
                    if (other$product_id != null) {
                        return false;
                    }
                } else if (!this$product_id.equals(other$product_id)) {
                    return false;
                }

                Object this$price = this.getPrice();
                Object other$price = other.getPrice();
                if (this$price == null) {
                    if (other$price != null) {
                        return false;
                    }
                } else if (!this$price.equals(other$price)) {
                    return false;
                }

                Object this$weight = this.getWeight();
                Object other$weight = other.getWeight();
                if (this$weight == null) {
                    if (other$weight != null) {
                        return false;
                    }
                } else if (!this$weight.equals(other$weight)) {
                    return false;
                }

                Object this$category = this.getCategory();
                Object other$category = other.getCategory();
                if (this$category == null) {
                    if (other$category != null) {
                        return false;
                    }
                } else if (!this$category.equals(other$category)) {
                    return false;
                }

                return true;
            }
        }
    }

    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof Product;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $product_id = this.getProduct_id();
        result = result * 59 + ($product_id == null ? 43 : $product_id.hashCode());
        Object $price = this.getPrice();
        result = result * 59 + ($price == null ? 43 : $price.hashCode());
        Object $weight = this.getWeight();
        result = result * 59 + ($weight == null ? 43 : $weight.hashCode());
        Object $category = this.getCategory();
        result = result * 59 + ($category == null ? 43 : $category.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        Integer var10000 = this.getProduct_id();
        return "Product(product_id=" + var10000 + ", price=" + String.valueOf(this.getPrice()) + ", weight=" + String.valueOf(this.getWeight()) + ", category=" + String.valueOf(this.getCategory()) + ")";
    }
}
