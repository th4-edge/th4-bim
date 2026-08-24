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
import java.util.List;


@ServiceProperties(
        uris = {"series-page","auth/series/*/page"},
        properties = @Properties(
                ignore = {
                        @IgnoreProperties(model = Series.class,properties = {"criterions","tips"})
                },
                allow = {
                        @AllowProperties(model = Category.class,properties = {"catId","name"}),
                        @AllowProperties(model = Brand.class,properties = {"brandId","name"})
                }
        )
)
@Note("品牌系列")
@Model
@Entity
@Table(name = "bim_material_series")
public class Series {

    @Note("系列索引")
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long serId;

    @Note("主材大类")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Category category;

    @Note("品牌名称")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Brand brand;

    @Note("系列名称")
    @Name
    @Keyword
    @Column(length = 128,nullable = false)
    private String name;


    @Note("规格")
    @ElementCollection
    @CollectionTable(name = "bim_material_series_spec")
    private java.util.List<Spec> specs;

    @Note("工艺说明")
    @ElementCollection
    @CollectionTable(name = "bim_material_series_criterions")
    @Column(length = 256)
    private java.util.List<String> criterions;

    @Note("报价说明")
    @ElementCollection
    @CollectionTable(name = "bim_material_series_tips")
    @Column(length = 256)
    private java.util.List<String> tips;


    @Note("优先级")
    @Column
    private Integer priority=0;

    public Long getSerId() {
        return serId;
    }

    public void setSerId(Long serId) {
        this.serId = serId;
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

    public List<Spec> getSpecs() {
        return specs;
    }

    public void setSpecs(List<Spec> specs) {
        this.specs = specs;
    }

    public List<String> getCriterions() {
        return criterions;
    }

    public void setCriterions(List<String> criterions) {
        this.criterions = criterions;
    }

    public List<String> getTips() {
        return tips;
    }

    public void setTips(List<String> tips) {
        this.tips = tips;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }
}
