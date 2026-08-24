package com.th4.edge.bim.pack.model;


import com.th4.edge.framework.core.annotation.Description;
import com.th4.edge.framework.core.annotation.MapNote;
import com.th4.edge.framework.core.annotation.Note;
import com.th4.edge.framework.core.annotation.Unit;
import com.th4.edge.framework.data.field.annotation.LogicField;
import com.th4.edge.framework.data.jackson.annotation.AllowProperties;
import com.th4.edge.framework.data.jackson.annotation.IgnoreProperties;
import com.th4.edge.framework.data.jackson.annotation.Properties;
import com.th4.edge.framework.data.jackson.annotation.ServiceProperties;
import com.th4.edge.framework.data.jpa.annotation.Model;
import com.th4.edge.framework.data.jpa.keyword.annotation.Keyword;
import com.th4.edge.framework.data.name.annotation.Name;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;




@ServiceProperties(
        uris = {"gift-pack-page","auth/gift-pack/*/page"},
        properties = @Properties(
                ignore = {
                        @IgnoreProperties(model = GiftPack.class,properties = {"items","measures","criterions","cost"})
                }
        )
)
@ServiceProperties(
        uris = {"auth/gift-pack/manage/page"},
        properties = @Properties(
                ignore = {
                        @IgnoreProperties(model = GiftPack.class,properties = {"items","measures","criterions"})
                }
        )
)
@ServiceProperties(
        uris = {"gift-pack-info","auth/gift-pack/*/info"},
        properties = @Properties(
                allow = {
                        @AllowProperties(model = GiftItem.class,properties = {"itemId","name","brand","spec","group","unit","quantity","criterions"}),
                        @AllowProperties(model = GiftGroup.class,properties = {"groupId","name","spaceTypes"})
                },
                ignore = {
                        @IgnoreProperties(model = GiftPack.class,properties = {"cost"})
                }
        )
)
@Note("装修套餐")
@Model
@Entity
@Table(name = "bim_pack_gift_pack")
public class GiftPack {

    @Note("套餐索引")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long giftId;


    @Note("套餐名称")
    @Name
    @Keyword
    @Column(length = 128,nullable = false)
    private String name;



    @Note("套餐面积")
    @Unit("m²")
    @Description("用于计算套餐价格的基础面积")
    @Column(nullable = false)
    private java.math.BigDecimal area;

    @Note("套餐价格")
    @Unit("元")
    @Description("折扣后一口价")
    @Column(nullable = false,precision = 10,scale = 2)
    private java.math.BigDecimal price;

    @Note("折扣率")
    @Column(nullable = false,precision = 10,scale = 2)
    private java.math.BigDecimal discount= BigDecimal.ONE;

    @Note("成本估算")
    @LogicField
    @Column(nullable = false,precision = 10,scale = 2)
    private java.math.BigDecimal cost=BigDecimal.ZERO;


    @Note("套餐分项")
    @ManyToMany
    @JoinTable(name = "bim_pack_gift_pack_items")
    private java.util.List<GiftItem> items;

    @Note("套餐差项")
    @MapNote(key = "计价差项",value = "计价差值")
    @ElementCollection
    @MapKeyJoinColumn(name = "item_id")
    @CollectionTable(name = "bim_pack_gift_pack_measures")
    @AttributeOverrides({
            @AttributeOverride(name = "value.price", column = @Column(name = "price")),
            @AttributeOverride(name = "value.standard", column = @Column(name = "standard")),
            @AttributeOverride(name = "value.remark", column = @Column(name = "remark"))
    })
    private java.util.Map<GiftPackItem,GiftFormula> measures;

    @Note("套餐描述")
    @ElementCollection
    @CollectionTable(name = "bim_pack_gift_pack_criterions")
    @Column(length = 256)
    private java.util.List<String> criterions;



    public GiftPack() {
        this.area=new java.math.BigDecimal(80);
    }

    public Long getGiftId() {
        return giftId;
    }

    public void setGiftId(Long giftId) {
        this.giftId = giftId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getArea() {
        return area;
    }

    public void setArea(BigDecimal area) {
        this.area = area;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public List<GiftItem> getItems() {
        return items;
    }

    public void setItems(List<GiftItem> items) {
        this.items = items;
    }

    public Map<GiftPackItem, GiftFormula> getMeasures() {
        return measures;
    }

    public void setMeasures(Map<GiftPackItem, GiftFormula> measures) {
        this.measures = measures;
    }

    public List<String> getCriterions() {
        return criterions;
    }

    public void setCriterions(List<String> criterions) {
        this.criterions = criterions;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }
}
