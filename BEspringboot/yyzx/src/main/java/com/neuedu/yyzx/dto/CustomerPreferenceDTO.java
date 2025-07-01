package com.neuedu.yyzx.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;


@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value="CustomerNurseItemDTO-顾客偏好查询条件", description="")
public class CustomerPreferenceDTO {
        @ApiModelProperty(value="喜好编号")
        private Integer customerPreferenceId;
        @ApiModelProperty(value = "顾客姓名")
        private String customerName;
        @ApiModelProperty(value = "页码")
        private Integer pageSize;
}
