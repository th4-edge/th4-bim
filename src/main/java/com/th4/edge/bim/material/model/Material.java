package com.th4.edge.bim.material.model;

import com.th4.edge.bim.configure.SpaceType;
import com.th4.edge.bim.configure.Unit;
import com.th4.edge.bim.cost.configure.PriceType;
import com.th4.edge.bim.cost.model.Price;
import com.th4.edge.bim.cost.model.Upgrade;
import com.th4.edge.framework.core.annotation.Description;
import com.th4.edge.framework.core.annotation.Note;
import com.th4.edge.framework.data.jackson.annotation.AllowProperties;
import com.th4.edge.framework.data.jackson.annotation.IgnoreProperties;
import com.th4.edge.framework.data.jackson.annotation.Properties;
import com.th4.edge.framework.data.jackson.annotation.ServiceProperties;
import com.th4.edge.framework.data.jpa.annotation.Model;


import com.th4.edge.framework.data.jpa.keyword.annotation.Keyword;
import com.th4.edge.framework.data.name.annotation.Name;
import jakarta.persistence.*;
import java.util.List;
import java.util.Set;





@ServiceProperties(
        uris = {"material-page","auth/material/*/page"},
        properties = @Properties(
                ignore = {
                        @IgnoreProperties(model = Material.class,properties = {"styles","constructions","upgrades","criterions","tips","images"}),
                        @IgnoreProperties(model = Upgrade.class,properties = {"cost"})
                },
                allow = {
                        @AllowProperties(model = Category.class,properties = {"catId","name"}),
                        @AllowProperties(model = Brand.class,properties = {"brandId","name"}),
                        @AllowProperties(model = Series.class,properties = {"serId","name"}),
                        @AllowProperties(model = Spec.class,properties = {"spec"}),
                        @AllowProperties(model = Price.class,properties = {"material","manual","total"})
                }
        )
)


@ServiceProperties(
        uris = {"material-info","auth/material/*/info"},
        properties = @Properties(
                ignore = {
                        @IgnoreProperties(model = Material.class,properties = {"constructions",}),
                        @IgnoreProperties(model = Upgrade.class,properties = {"cost"})
                },
                allow = {
                        @AllowProperties(model = Category.class,properties = {"catId","name"}),
                        @AllowProperties(model = Brand.class,properties = {"brandId","name"}),
                        @AllowProperties(model = Series.class,properties = {"serId","name"}),
                        @AllowProperties(model = Spec.class,properties = {"spec"}),
                        @AllowProperties(model = Price.class,properties = {"material","manual","total"})
                }
        )
)
@ServiceProperties(
        uris = {"auth/material/manage/info","auth/material/manage/page"},
        properties = @Properties(
                ignore = {
                        @IgnoreProperties(model = Material.class,properties = {"constructions",})
                },
                allow = {
                        @AllowProperties(model = Category.class,properties = {"catId","name"}),
                        @AllowProperties(model = Brand.class,properties = {"brandId","name"}),
                        @AllowProperties(model = Series.class,properties = {"serId","name"}),
                        @AllowProperties(model = Spec.class,properties = {"spec"}),
                        @AllowProperties(model = Price.class,properties = {"material","manual","cost","total"})
                }
        )
)

@Note("主材分项")
@Model
@Entity
@Table(name = "bim_material_material")
public class Material {

    @Note("主材索引")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long matId;

    @Keyword
    @Name
    @Note("主材名称")
    @Column(length = 128,nullable = false)
    private String name;

    @Note("主材大类")
    @Keyword
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Category category;

    @Note("品牌名称")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Brand brand;


    @Note("品牌系列")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Series series;

    @Note("主材规格")
    @Embedded
    private Spec spec;

    @Note("计价单位")
    @Enumerated(EnumType.STRING)
    @Column(length = 32,nullable = false)
    private Unit unit=Unit.Area;

    @Note("计价方式")
    @Enumerated(EnumType.STRING)
    @Column(length = 32,nullable = false)
    private PriceType priceType=PriceType.Part;

    @Note("工程价格")
    @Embedded
    private Price price;

    @Note("可选型号")
    @ElementCollection
    @CollectionTable(name = "bim_material_material_styles")
    @Column(length = 32)
    private java.util.List<String> styles;


    @Note("增值分项")
    @ElementCollection
    @CollectionTable(name = "bim_material_material_upgrades")
    private java.util.List<Upgrade> upgrades;

    @Note("限定空间")
    @Description("工程适用的房屋空间类型，如卫生间,为空则表示适用于所有空间类型")
    @ElementCollection
    @CollectionTable(name = "bim_material_material_space_types")
    private java.util.Set<SpaceType> spaceTypes;

    @Note("工艺说明")
    @ElementCollection
    @CollectionTable(name = "bim_material_material_criterions")
    @Column(length = 256)
    private java.util.List<String> criterions;

    @Note("报价说明")
    @ElementCollection
    @CollectionTable(name = "bim_material_material_tips")
    @Column(length = 256)
    private java.util.List<String> tips;

    @Note("实际效果")
    @ElementCollection
    @CollectionTable(name = "bim_material_material_images")
    @Column(length = 256)
    private java.util.List<String> images;

    public Long getMatId() {
        return matId;
    }

    public void setMatId(Long matId) {
        this.matId = matId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public Spec getSpec() {
        return spec;
    }

    public void setSpec(Spec spec) {
        this.spec = spec;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public PriceType getPriceType() {
        return priceType;
    }

    public void setPriceType(PriceType priceType) {
        this.priceType = priceType;
    }

    public Price getPrice() {
        return price;
    }

    public void setPrice(Price price) {
        this.price = price;
    }

    public List<Upgrade> getUpgrades() {
        return upgrades;
    }

    public void setUpgrades(List<Upgrade> upgrades) {
        this.upgrades = upgrades;
    }

    public Set<SpaceType> getSpaceTypes() {
        return spaceTypes;
    }

    public void setSpaceTypes(Set<SpaceType> spaceTypes) {
        this.spaceTypes = spaceTypes;
    }

    public List<String> getCriterions() {
        return criterions;
    }

    public void setCriterions(List<String> criterions) {
        this.criterions = criterions;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public List<String> getStyles() {
        return styles;
    }

    public void setStyles(List<String> styles) {
        this.styles = styles;
    }

    public List<String> getTips() {
        return tips;
    }

    public void setTips(List<String> tips) {
        this.tips = tips;
    }

    public Series getSeries() {
        return series;
    }

    public void setSeries(Series series) {
        this.series = series;
    }
}
