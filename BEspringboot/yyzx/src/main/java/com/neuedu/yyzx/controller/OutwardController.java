package com.neuedu.yyzx.controller;


import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.neuedu.yyzx.dto.OutwardDTO;
import com.neuedu.yyzx.pojo.Outward;
import com.neuedu.yyzx.service.OutwardService;
import com.neuedu.yyzx.utils.ResultVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/outward")
@Api(tags = "外出管理")
@CrossOrigin
public class OutwardController {
    @Autowired
    private OutwardService outwardService;

    @ApiOperation("查询外出记录")
    @PostMapping("/queryoutwardvo")
    public ResultVo queryOutwardVo(OutwardDTO outwardDTO) throws Exception{
        return outwardService.queryOutwardVo(outwardDTO);
    }

    @ApiOperation("添加外出审批")
    @PostMapping("/addoutward")
    public ResultVo addoutward(Outward outward) throws Exception{
        outwardService.save(outward);
        return ResultVo.ok("添加成功");
    }

    @ApiOperation("审批外出申请")
    @PostMapping("/examineOutward")
    public ResultVo examineoutward(Outward outward) throws Exception {
        return outwardService.examineOutward(outward);
    }

    @ApiOperation("撒回外出申请")
    @PostMapping("/delOutward")
    public ResultVo deloutward(Integer id) throws Exception {
        UpdateWrapper<Outward> updateWrapper = new UpdateWrapper();
        updateWrapper.eq("id", id);
        updateWrapper.set("is_deleted", 1);
        outwardService.update(updateWrapper);
        return ResultVo.ok("撒回成功");
    }


}
