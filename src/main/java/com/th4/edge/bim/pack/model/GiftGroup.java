package com.th4.edge.bim.pack.model;

import com.th4.edge.bim.configure.SpaceType;
import com.th4.edge.framework.core.annotation.Description;
import com.th4.edge.framework.core.annotation.Note;
import com.th4.edge.framework.data.jpa.annotation.Model;


import com.th4.edge.framework.data.jpa.keyword.annotation.Keyword;
import com.th4.edge.framework.data.name.annotation.Name;
import jakarta.persistence.*;
import java.util.List;



@Note("装修空间")
@Model
@Entity
@Table(name = "bim_pack_gift_group")
public class GiftGroup {

    @Note("空间索引")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long groupId;

    @Note("空间名称")
    @Name
    @Keyword
    @Column(length = 64,nullable = false)
    private String name;


    @Note("空间类型")
    @ElementCollection
    @CollectionTable(name = "bim_pack_gift_group_space_types")
    private java.util.List<SpaceType> spaceTypes;
    @Note("可删减数")
    @Description("用于套餐分项删除限制")
    @Column
    private Integer maxDeleteNum=1;

    @Note("优先级")
    @Column
    private Integer priority=0;

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<SpaceType> getSpaceTypes() {
        return spaceTypes;
    }

    public void setSpaceTypes(List<SpaceType> spaceTypes) {
        this.spaceTypes = spaceTypes;
    }

    public Integer getMaxDeleteNum() {
        return maxDeleteNum;
    }

    public void setMaxDeleteNum(Integer maxDeleteNum) {
        this.maxDeleteNum = maxDeleteNum;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }
}
