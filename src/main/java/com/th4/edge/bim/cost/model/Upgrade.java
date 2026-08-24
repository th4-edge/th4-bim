package com.th4.edge.bim.cost.model;

import com.th4.edge.bim.cost.configure.UpgradeMethod;
import com.th4.edge.bim.cost.configure.UpgradeMode;
import com.th4.edge.bim.cost.configure.UpgradeType;
import com.th4.edge.framework.core.annotation.Note;
import com.th4.edge.framework.core.annotation.Unit;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.math.BigDecimal;

@Note("增值分项")
@Embeddable
public class Upgrade {

    @Note("增值名称")
    @Column(length = 128,nullable = false)
    private String name;

    @Note("增值标题")
    @Column(length = 128)
    private String title;

    @Note("增值价格")
    @Unit("元")
    @Column(nullable = false,precision = 10,scale = 2)
    private BigDecimal price=BigDecimal.ZERO;

    @Note("成本价格")
    @Unit("元")
    @Column(nullable = false,precision = 10,scale = 2)
    private BigDecimal cost=BigDecimal.ZERO;

    @Note("计价单位")
    @Enumerated(EnumType.STRING)
    @Column(length = 32,nullable = false)
    private com.th4.edge.bim.configure.Unit unit;

    @Note("计量方法")
    @Enumerated(EnumType.STRING)
    @Column(length = 32,nullable = false)
    private UpgradeMethod method = UpgradeMethod.Inherit;

    @Note("计价方式")
    @Enumerated(EnumType.STRING)
    @Column(length = 32,nullable = false)
    private UpgradeMode mode = UpgradeMode.UnitPrice;

    @Note("增值方式")
    @Enumerated(EnumType.STRING)
    @Column(length = 32,nullable = false)
    private UpgradeType type=UpgradeType.Optional;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public UpgradeMode getMode() {
        return mode;
    }

    public void setMode(UpgradeMode mode) {
        this.mode = mode;
    }

    public UpgradeType getType() {
        return type;
    }

    public void setType(UpgradeType type) {
        this.type = type;
    }

    public com.th4.edge.bim.configure.Unit getUnit() {
        return unit;
    }

    public void setUnit(com.th4.edge.bim.configure.Unit unit) {
        this.unit = unit;
    }

    public UpgradeMethod getMethod() {
        return method;
    }

    public void setMethod(UpgradeMethod method) {
        this.method = method;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }
}
