package com.neuedu.yyzx.controller;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.neuedu.yyzx.dto.BackdownDTO;
import com.neuedu.yyzx.dto.OutwardDTO;
import com.neuedu.yyzx.pojo.Backdown;
import com.neuedu.yyzx.pojo.Bed;
import com.neuedu.yyzx.pojo.Customer;
import com.neuedu.yyzx.pojo.Outward;
import com.neuedu.yyzx.service.BackdownService;
import com.neuedu.yyzx.service.BedService;
import com.neuedu.yyzx.service.CustomerService;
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
@Api(tags = "退住管理")
@CrossOrigin
public class BackdownController {
    @Autowired
    private BackdownService backdownService;
    @Autowired
    private BedService bedService;
    @Autowired
    private CustomerService customerservice;

    @PostMapping("/listBackdown")
    @ApiOperation("查询退住信息")
    public ResultVo listBackdown(BackdownDTO backdownDTO) throws Exception{
        return backdownService.listBackdownVo(backdownDTO);
    }

    @ApiOperation("添加退住审批")
    @PostMapping("/addBackdown")
    public ResultVo addBackdown(Backdown backdown) throws Exception {
        backdownService.save(backdown);
        return ResultVo.ok("添加成功");
    }

    @PostMapping("/examineBackdown")
    @ApiOperation("审批退住")
    public ResultVo examineBackdown(Backdown backdown) throws Exception {
        Backdown bd = backdownService.getById(backdown.getId());
//审批通过
        if (backdown.getAuditstatus() == 1) {
//修改床铺记录，对应床铺状态改为空闲
            Customer cs = customerservice.getById(bd.getCustomerId());
            Bed bed = new Bed();
            bed.setId(cs.getBedId());
            bed.setBedStatus(1);
            bedService.updateById(bed);
        }
        return backdownService.examineBackdown(backdown);
    }

    @ApiOperation("撒回退住申请")
    @PostMapping("/delBackdown")
    public ResultVo delBackdown(Integer id) throws Exception {
        UpdateWrapper<Backdown> updateWrapper = new UpdateWrapper();
        updateWrapper.eq("id", id);
        updateWrapper.set("is_deleted", 1);
        backdownService.update(updateWrapper);
        return ResultVo.ok("撒回成功");
    }


}
