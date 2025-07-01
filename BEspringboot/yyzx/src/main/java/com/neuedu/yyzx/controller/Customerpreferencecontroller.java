package com.neuedu.yyzx.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neuedu.yyzx.dto.CustomerPreferenceDTO;
import com.neuedu.yyzx.pojo.Customerpreference;
import com.neuedu.yyzx.service.CustomerpreferenceService;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.CustomerPreferenceVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/customerpreference")
@CrossOrigin
@Api(tags = "客户喜好管理")
public class Customerpreferencecontroller {
    @Resource
    private CustomerpreferenceService customerpreferenceService;

    @PostMapping("/addCustomerperference")
    @ApiOperation("为顾客单个添加喜好”")
    public ResultVo addcustomerperference(Customerpreference customerperference) throws Exception{
    customerpreferenceService.save(customerperference);
    return ResultVo.ok("添加颐客喜好");
    }

    @ApiOperation("更新颐客喜好")
    @PostMapping("/updateCustomerpreference")
    public ResultVo updatecustomerpreference(Customerpreference customerpreference) throws Exception{
        customerpreferenceService.updateById(customerpreference);
        return ResultVo.ok("更新顾客喜好");
    }

    @ApiOperation("删除顾客喜好")
    @GetMapping("/removeCustomerpreference")
    public ResultVo removecustomerpreference(Integer id) throws Exception{
        customerpreferenceService.removeById(id);
        return ResultVo.ok("删除顾客喜好");
    }

    @GetMapping("/listCustomerpreferencePage")
    @ApiOperation("顾客喜好查询（分页）/可以根据顾客姓名查询")
    public ResultVo <Page<CustomerPreferenceVo>> listCcustomerpreferencePage(CustomerPreferenceDTO customerPreferenceDTO) throws Exception{
    return customerpreferenceService.ListCustomerPreferenceVoPage(customerPreferenceDTO);
    }
}
