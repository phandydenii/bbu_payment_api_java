package com.bbu.bbu_payment_api.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "PRODUCT_TBL")
@Data                       // generates getters, setters, toString, equals, hashCode
@NoArgsConstructor          // generates a no-args constructor
@AllArgsConstructor         // generates a constructor with all fields
@Builder                    // enables builder pattern
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PRODUCT_ID")
    private int productId;

    @Column(name = "PRODUCT_NAME")
    private String productName;

    @Column(name = "PRODUCT_NAME_IN_KHMER")
    private String productNameInKhmer;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "VAT")
    private int vat;

    @Column(name = "PRICE_KHR")
    private BigDecimal priceKhr;

    @Column(name = "PRICE")
    private BigDecimal price;

    @Column(name = "TYPE")
    private String type;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "TuitionFees")
    private Boolean tuitionFees;

    @Column(name = "DEGREEID")
    private String degreeId;

    @Column(name = "OrderID")
    private int orderId;

    @Column(name = "CARD_CERTIFICATE")
    private int cardCertificate;

    @Column(name = "CATEGORY_ID")
    private int categoryId;
}