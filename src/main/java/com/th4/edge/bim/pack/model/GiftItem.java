package com.th4.edge.bim.pack.model;

import com.th4.edge.bim.cost.model.Price;
import com.th4.edge.bim.configure.Unit;
import com.th4.edge.bim.construct.model.Construction;
import com.th4.edge.bim.material.model.Material;
import com.th4.edge.framework.core.annotation.MapNote;
import com.th4.edge.framework.core.annotation.Note;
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
        uris = {"gift-item-page","auth/gift-item/*/page"},
        properties = @Properties(
                ignore = {
                        @IgnoreProperties(model = GiftItem.class,properties = {"constructions","materials","criterions"})
                },
                allow = {
                        @AllowProperties(model = GiftGroup.class,properties = {"groupId","name"}),
                        @AllowProperties(model = Material.class,properties = {"matId","name","spec","unit","priceType","price"}),
                        @AllowProperties(model = Construction.class,properties = {"matId","name","unit","priceType","price"}),
                        @AllowProperties(model = Price.class,properties = {"material","manual","total"}),
                }
        )
)
@ServiceProperties(
        uris = {"gift-item-info","auth/gift-item/*/info"},
        properties = @Properties(
                allow = {
                        @AllowProperties(model = GiftGroup.class,properties = {"groupId","name"}),
                        @AllowProperties(model = Material.class,properties = {"matId","name","spec","unit","priceType","price","criterions"}),
                        @AllowProperties(model = Construction.class,properties = {"constId","name","unit","priceType","price","criterions"}),
                        @AllowProperties(model = Price.class,properties = {"material","manual","total"}),
                }
        )
)


@Note("套餐分项")
@Model
@Entity
@Table(name = "bim_pack_gift_item")
public class GiftItem {

    @Note("分项索引")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;

    @Note("空间")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private GiftGroup group;

    @Note("施工项目")
    @Name
    @Keyword
    @Column(length = 128,nullable = false)
    private String name;

    @Note("品牌")
    @Column(length = 128,nullable = false)
    private String brand;

    @Note("规格")
    @Column(length = 128,nullable = false)
    private String spec;

    @Note("单位")
    @Enumerated(EnumType.STRING)
    @Column(length = 32,nullable = false)
    private Unit unit;

    @Note("数量")
    @Column(length = 256)
    private String quantity;

    @Note("施工信息")
    @com.th4.edge.framework.core.annotation.Unit("m²")
    @MapNote(key = "施工项目",value = "标准面积")
    @ElementCollection
    @MapKeyJoinColumn(name = "const_id")
    @CollectionTable(name = "bim_pack_gift_item_constructions")
    @Column(name = "measure",nullable = false,precision = 10,scale = 2)
    private java.util.Map<Construction, java.math.BigDecimal> constructions;

    @Note("主材分项")
    @MapNote(key = "主材名称",value = "标准面积")
    @com.th4.edge.framework.core.annotation.Unit("m²")
    @ElementCollection
    @MapKeyJoinColumn(name = "mat_id")
    @CollectionTable(name = "bim_pack_gift_item_materials")
    @Column(name = "measure",nullable = false,precision = 10,scale = 2)
    private java.util.Map<Material, java.math.BigDecimal> materials;

    @Note("分项说明")
    @ElementCollection
    @CollectionTable(name = "bim_pack_gift_item_criterions")
    @Column(length = 256)
    private java.util.List<String> criterions;



    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public GiftGroup getGroup() {
        return group;
    }

    public void setGroup(GiftGroup group) {
        this.group = group;
    }


    public Map<Material, java.math.BigDecimal> getMaterials() {
        return materials;
    }

    public void setMaterials(Map<Material, java.math.BigDecimal> materials) {
        this.materials = materials;
    }

    public List<String> getCriterions() {
        return criterions;
    }

    public void setCriterions(List<String> criterions) {
        this.criterions = criterions;
    }
    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public Map<Construction, BigDecimal> getConstructions() {
        return constructions;
    }

    public void setConstructions(Map<Construction, BigDecimal> constructions) {
        this.constructions = constructions;
    }
}
