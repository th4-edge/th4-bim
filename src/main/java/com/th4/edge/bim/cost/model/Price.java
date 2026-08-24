package com.th4.edge.bim.cost.model;

import com.th4.edge.framework.core.annotation.Note;
import com.th4.edge.framework.core.annotation.Unit;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.math.BigDecimal;

@Embeddable
public class Price {

    @Note("材料基价")
    @Unit("元")
    @Column(precision = 10, scale = 2)
    private BigDecimal material;


    @Note("人工基价")
    @Unit("元")
    @Column(precision = 10, scale = 2)
    private BigDecimal manual;

    @Note("总包基价")
    @Unit("元")
    @Column(precision = 10, scale = 2)
    private BigDecimal total;

    @Note("成本价格")
    @Unit("元")
    @Column(nullable = false,precision = 10,scale = 2)
    private BigDecimal cost;

    public Price() {
        this.material = BigDecimal.ZERO;
        this.manual = BigDecimal.ZERO;
        this.total = BigDecimal.ZERO;
        this.cost=BigDecimal.ZERO;;
    }

    public BigDecimal getMaterial() {
        return material;
    }

    public void setMaterial(BigDecimal material) {
        this.material = material;
    }

    public BigDecimal getManual() {
        return manual;
    }

    public void setManual(BigDecimal manual) {
        this.manual = manual;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }
}
