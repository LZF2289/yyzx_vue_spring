package com.neuedu.yyzx.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value="Backdown对象", description="")
public class Backdown implements Serializable {
    private static final long serialVersionUID = 1L;
    @ApiModelProperty(value = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    @ApiModelProperty(value = "备注")
    private String remarks;
    @ApiModelProperty(value = "逻辑删除标记（0:显示; 1:隐藏）")
    private Integer isDeleted;
    @ApiModelProperty(value = "客户ID")
    private Integer customerId;
    @ApiModelProperty(value = "退住时间")
    private Date retreattime;
    @ApiModelProperty(value = "退住类型θ-正常退住1-死亡退住2-保留床位")
    private Integer retreattype;
    @ApiModelProperty(value = "退住原因")
    private String retreatreason;
    @ApiModelProperty(value = "审批状态0-已提交1-同意2-拒绝")
    private Integer auditstatus;
    @ApiModelProperty(value = "审批人")
    private String auditperson;
    @ApiModelProperty(value = "审批时间")
    private Date audittime;

}
