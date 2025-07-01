package com.neuedu.yyzx.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neuedu.yyzx.dto.NurseRecordDTO;
import com.neuedu.yyzx.dto.OutwardDTO;
import com.neuedu.yyzx.pojo.Nurserecord;
import com.neuedu.yyzx.service.NurserecordService;
import com.neuedu.yyzx.service.OutwardService;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.NurseRecordsVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/nurserecord")
@CrossOrigin
@Api(tags = "护理记录管理")
public class NurserecordController {
    @Autowired
    private NurserecordService nurserecordService;
    @Autowired
    private OutwardService outwardservice;

    @ApiOperation("添加护理记录")
    @PostMapping("/addNurseRecord")
    public ResultVo addNurseRecord(Nurserecord nurserecord) throws Exception {
        return nurserecordService.addNurseRecord(nurserecord);
    }

    @GetMapping("/listNurseRecordsVo")
    @ApiOperation("客户护理记录信息动态查询（分页）")
    public ResultVo<Page<NurseRecordsVo>>listNurseRecordsVo(NurseRecordDTO nurseRecordDTO)throws Exception {
        return nurserecordService.queryNurseRecordsVo(nurseRecordDTO);
    }

    @GetMapping("/removeCpstomerRecord")
    @ApiOperation("移除护理记录")
    public ResultVo removeCustomerRecord(Integer id) throws Exception{
        Nurserecord nurseRecord=new Nurserecord();
        nurseRecord.setIsDeleted(1);
        nurseRecord.setId(id);
        nurserecordService.updateById(nurseRecord);
        return ResultVo.ok("移除成功");
    }

    @ApiOperation("查询外出记录")
    @PostMapping("/queryoutwardvo")
    public ResultVo queryOutwardVo(OutwardDTO outwardDTO) throws Exception{
            return outwardservice.queryOutwardVo(outwardDTO);
    }
}
