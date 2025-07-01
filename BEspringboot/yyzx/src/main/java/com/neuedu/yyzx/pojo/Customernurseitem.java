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
@ApiModel(value="Customernurseitem对象", description="")
public class Customernurseitem implements Serializable {
    private static final long serialversionuID = 1L;
    @ApiModelProperty(value = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    @ApiModelProperty(value = "护理项目编号")
    private Integer itemId;
    @ApiModelProperty(value = "客户编号")
    private Integer custormerId;
    @ApiModelProperty(value = "护理级别编号")
    private Integer levelId;
    @ApiModelProperty(value = "购买数里")
    private Integer nurseNumber;
    @ApiModelProperty(value = "逻辑删除标记（θ：显示; 1：隐華）")
    private Integer isDeleted;
    @ApiModelProperty(value = "服务购买日期")
    private Date buyTime;
    @ApiModelProperty(value = "服务到期日")
    private Date maturityTime;

}