package com.th4.edge.bim.construct.model;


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
        uris = {"construction-info","auth/construction/*/info"},
        properties = @Properties(
                ignore = {
                        @IgnoreProperties(model = Upgrade.class,properties = {"cost"})
                },
                allow = {
                        @AllowProperties(model = Modular.class,properties = {"name"}),
                        @AllowProperties(model = Price.class,properties = {"material","manual","total"}),

                }
        )
)
@ServiceProperties(
        uris = {"construction-page","auth/construction/*/page"},
        properties = @Properties(
                ignore = {
                        @IgnoreProperties(model = Construction.class,properties = {"images","upgrades","criterions","tips"}),
                        @IgnoreProperties(model = Upgrade.class,properties = {"cost"})
                },
                allow = {
                        @AllowProperties(model = Modular.class,properties = {"name"}),
                        @AllowProperties(model = Price.class,properties = {"material","manual","total"})
                }
        )
)
@ServiceProperties(
        uris = {"auth/construction/manage/page","auth/construction/manage/info"},
        properties = @Properties(
                allow = {
                        @AllowProperties(model = Modular.class,properties = {"name"}),
                        @AllowProperties(model = Price.class,properties = {"material","manual","cost","total"})
                }
        )
)
@Note("工程")
@Model
@Entity
@Table(name = "bim_construct_construction")
public class Construction {

    @Note("工程索引")
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long constId;

    @Note("工程分类")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Modular modular;

    @Keyword
    @Note("工程代码")
    @Column(length = 64)
    private String code;

    @Keyword
    @Name
    @Note("工程名称")
    @Column(length = 128,nullable = false)
    private String name;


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


    @Note("增值分项")
    @ElementCollection
    @CollectionTable(name = "bim_construct_construction_upgrades")
    private java.util.List<Upgrade> upgrades;

    @Note("限定空间")
    @Description("工程适用的房屋空间类型，如卫生间,为空则表示适用于所有空间类型")
    @ElementCollection
    @CollectionTable(name = "bim_construct_construction_space_types")
    private java.util.Set<SpaceType> spaceTypes;

    @Note("工艺说明")
    @ElementCollection
    @CollectionTable(name = "bim_construct_construction_criterions")
    @Column(length = 256)
    private java.util.List<String> criterions;

    @Note("报价说明")
    @ElementCollection
    @CollectionTable(name = "bim_construct_construction_tips")
    @Column(length = 256)
    private java.util.List<String> tips;

    @Note("工艺照片")
    @ElementCollection
    @CollectionTable(name = "bim_construct_construction_images")
    @Column(length = 256)
    private java.util.List<String> images;


    public Long getConstId() {
        return constId;
    }

    public void setConstId(Long constId) {
        this.constId = constId;
    }

    public Modular getModular() {
        return modular;
    }

    public void setModular(Modular modular) {
        this.modular = modular;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public List<String> getTips() {
        return tips;
    }

    public void setTips(List<String> tips) {
        this.tips = tips;
    }
}
