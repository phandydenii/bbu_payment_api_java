package com.bbu.bbu_payment_api.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "DEGREE")
@Data                       // generates getters, setters, toString, equals, hashCode
@NoArgsConstructor          // generates a no-args constructor
@AllArgsConstructor         // generates a constructor with all fields
@Builder                    // enables builder pattern
public class Degrees {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DEGREE_ID")
    @Schema(defaultValue = "0")
    private int degreeId;
    @Schema(defaultValue = "Associate")
    @Column(name = "DEGREE")
    private String degreeName;
    @Schema(defaultValue = "បរិញ្ញាបត្ររង")
    @Column(name = "DEGREE_IN_KHMER")
    private String degreeNameKhmer;
}