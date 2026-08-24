package com.th4.edge.bim.material.model;


import com.th4.edge.framework.core.annotation.Note;
import com.th4.edge.framework.data.jackson.annotation.AllowProperties;
import com.th4.edge.framework.data.jackson.annotation.IgnoreProperties;
import com.th4.edge.framework.data.jackson.annotation.Properties;
import com.th4.edge.framework.data.jackson.annotation.ServiceProperties;
import com.th4.edge.framework.data.jpa.annotation.Model;
import com.th4.edge.framework.data.jpa.keyword.annotation.Keyword;
import com.th4.edge.framework.data.name.annotation.Name;
import jakarta.persistence.*;

@ServiceProperties(
        uris = {"brand-page","auth/brand/*/page"},
        properties = @Properties(
                ignore = {
                        @IgnoreProperties(model = Brand.class,properties = {"criterions","tips"})
                },
                allow = {
                        @AllowProperties(model = Category.class,properties = {"catId","name","lossRate","icon"})
                }
        )
)

@Note("品牌名称")
@Model
@Entity
@Table(name = "bim_material_brand")
public class Brand {

    @Note("品牌索引")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long brandId;

    @Note("主材大类")
    @ManyToOne
    @JoinColumn(nullable = false)
    private Category category;

    @Keyword
    @Name
    @Note("品牌名称")
    @Column(length = 32, nullable = false)
    private String name;

    @Note("品牌图标")
    @Column(length = 128)
    private String icon;

//    @Note("规格")
//    @ElementCollection
//    @CollectionTable(name = "bim_material_brand_spec")
//    private java.util.List<Spec> specs;

    @Note("工艺说明")
    @ElementCollection
    @CollectionTable(name = "bim_material_brand_criterions")
    @Column(length = 256)
    private java.util.List<String> criterions;

    @Note("报价说明")
    @ElementCollection
    @CollectionTable(name = "bim_material_brand_tips")
    @Column(length = 256)
    private java.util.List<String> tips;

    @Note("优先级")
    @Column
    private Integer priority=0;

    public Long getBrandId() {
        return brandId;
    }

    public void setBrandId(Long brandId) {
        this.brandId = brandId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

//    public List<Spec> getSpecs() {
//        return specs;
//    }
//
//    public void setSpecs(List<Spec> specs) {
//        this.specs = specs;
//    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public java.util.List<String> getCriterions() {
        return criterions;
    }

    public void setCriterions(java.util.List<String> criterions) {
        this.criterions = criterions;
    }

    public java.util.List<String> getTips() {
        return tips;
    }

    public void setTips(java.util.List<String> tips) {
        this.tips = tips;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }
}
