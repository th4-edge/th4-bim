package com.th4.edge.bim.construct.model;

import com.th4.edge.framework.core.annotation.Note;
import com.th4.edge.framework.data.jackson.annotation.IgnoreProperties;
import com.th4.edge.framework.data.jackson.annotation.Properties;
import com.th4.edge.framework.data.jackson.annotation.ServiceProperties;
import com.th4.edge.framework.data.jpa.annotation.Model;

import com.th4.edge.framework.data.jpa.keyword.annotation.Keyword;
import com.th4.edge.framework.data.name.annotation.Name;
import jakarta.persistence.*;
import java.util.List;

@ServiceProperties(
        uris = {"modular-page","auth/modular/*/page"},
        properties = @Properties(
                ignore = {
                        @IgnoreProperties(model = Modular.class,properties = {"criterions","tips"})
                }
        )
)

@Note("工程分类")
@Model
@Entity
@Table(name = "bim_construct_modular")
public class Modular {

    @Note("分类索引")
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long modId;


    @Keyword
    @Name
    @Note("分类名称")
    @Column(length = 32, nullable = false)
    private String name;


    @Keyword
    @Note("分类说明")
    @Column(length = 128)
    private String title;


    @Note("分类图标")
    @Column(length = 128)
    private String icon;

    @Note("工艺说明")
    @ElementCollection
    @CollectionTable(name = "bim_construct_modular_criterions")
    @Column(length = 256)
    private java.util.List<String> criterions;

    @Note("报价说明")
    @ElementCollection
    @CollectionTable(name = "bim_construct_modular_tips")
    @Column(length = 256)
    private java.util.List<String> tips;

    @Note("优先级")
    @Column
    private Integer priority=0;

    public Long getModId() {
        return modId;
    }

    public void setModId(Long modId) {
        this.modId = modId;
    }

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

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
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
