package com.neuedu.yyzx.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author: wudagai
 */
@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value="NurseRecordDTO-客户护理记录查询条件", description="")
public class NurseRecordDTO {
    @ApiModelProperty(value = "客户编号")
    private Integer customerId;
    @ApiModelProperty(value = "页码")
    private Integer pageSize;
}