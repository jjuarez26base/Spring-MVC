package org.chips.chipsapi.chips;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table
public class Chip {
    @Id
    @SequenceGenerator(
            name = "chip_sequence",
            sequenceName = "chip_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "chip_sequence"
    )
    private Long id;
    private String chipName;
    private BigDecimal chipPrice;

    public Chip() {}

    public Chip(String chipName, BigDecimal chipPrice) {
        this.chipName = chipName;
        this.chipPrice = chipPrice;
    }
    public Long getId() {
        return id;
    }
    public String getChipName() {
        return chipName;
    }
    public BigDecimal getChipPrice() {
        return chipPrice;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public void setChipName(String chipName) {
        this.chipName = chipName;
    }
    public void setChipPrice(BigDecimal chipPrice) {
        this.chipPrice = chipPrice;
    }

    @Override
    public String toString() {
        return "Chip [id= " + id + ", chipName=" + chipName + ", chipPrice=" + chipPrice + "]";
    }
}
