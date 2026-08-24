package com.th4.edge.bim.material.model;

import com.th4.edge.framework.core.annotation.Note;
import com.th4.edge.framework.data.jackson.annotation.IgnoreProperties;
import com.th4.edge.framework.data.jackson.annotation.Properties;
import com.th4.edge.framework.data.jackson.annotation.ServiceProperties;
import com.th4.edge.framework.data.jpa.annotation.Model;
import com.th4.edge.framework.data.jpa.keyword.annotation.Keyword;
import com.th4.edge.framework.data.name.annotation.Name;
import jakarta.persistence.*;


@ServiceProperties(
        uris = {"category-page","auth/category/*/page"},
        properties = @Properties(
                ignore = {
                        @IgnoreProperties(model = Category.class,properties = {"criterions","tips"})
                }
        )
)

@Note("主材大类")
@Model
@Entity
@Table(name = "bim_material_category")
public class Category {

    @Note("大类索引")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long catId;

    @Keyword
    @Name
    @Note("大类名称")
    @Column(length = 32, nullable = false)
    private String name;

    @Note("损耗率")
    @Column(precision = 10, scale = 2)
    private java.math.BigDecimal lossRate;

    @Note("大类图标")
    @Column(length = 128)
    private String icon;

    @Note("工艺说明")
    @ElementCollection
    @CollectionTable(name = "bim_material_category_criterions")
    @Column(length = 256)
    private java.util.List<String> criterions;

    @Note("报价说明")
    @ElementCollection
    @CollectionTable(name = "bim_material_category_tips")
    @Column(length = 256)
    private java.util.List<String> tips;

    @Note("优先级")
    @Column
    private Integer priority=0;

    public Category() {
        lossRate = java.math.BigDecimal.ZERO;
    }

    public Long getCatId() {
        return catId;
    }

    public void setCatId(Long catId) {
        this.catId = catId;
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

    public java.math.BigDecimal getLossRate() {
        return lossRate;
    }

    public void setLossRate(java.math.BigDecimal lossRate) {
        this.lossRate = lossRate;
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
