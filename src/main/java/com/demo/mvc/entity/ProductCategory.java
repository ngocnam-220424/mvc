

package com.demo.mvc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Generated;

@Entity
@Table(
        name = "product_category"
)
public class ProductCategory {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Integer product_category_id;
    @Column(
            nullable = false
    )
    private boolean can_be_shipped;

    @Generated
    public Integer getProduct_category_id() {
        return this.product_category_id;
    }

    @Generated
    public boolean isCan_be_shipped() {
        return this.can_be_shipped;
    }

    @Generated
    public void setProduct_category_id(final Integer product_category_id) {
        this.product_category_id = product_category_id;
    }

    @Generated
    public void setCan_be_shipped(final boolean can_be_shipped) {
        this.can_be_shipped = can_be_shipped;
    }

    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof ProductCategory)) {
            return false;
        } else {
            ProductCategory other = (ProductCategory)o;
            if (!other.canEqual(this)) {
                return false;
            } else if (this.isCan_be_shipped() != other.isCan_be_shipped()) {
                return false;
            } else {
                Object this$product_category_id = this.getProduct_category_id();
                Object other$product_category_id = other.getProduct_category_id();
                if (this$product_category_id == null) {
                    if (other$product_category_id != null) {
                        return false;
                    }
                } else if (!this$product_category_id.equals(other$product_category_id)) {
                    return false;
                }

                return true;
            }
        }
    }

    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof ProductCategory;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isCan_be_shipped() ? 79 : 97);
        Object $product_category_id = this.getProduct_category_id();
        result = result * 59 + ($product_category_id == null ? 43 : $product_category_id.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        Integer var10000 = this.getProduct_category_id();
        return "ProductCategory(product_category_id=" + var10000 + ", can_be_shipped=" + this.isCan_be_shipped() + ")";
    }
}
