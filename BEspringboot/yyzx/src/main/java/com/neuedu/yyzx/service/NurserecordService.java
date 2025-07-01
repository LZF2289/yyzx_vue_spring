package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.dto.NurseRecordDTO;
import com.neuedu.yyzx.pojo.Nurserecord;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.NurseRecordsVo;

public interface NurserecordService extends IService<Nurserecord> {

    ResultVo addNurseRecord(Nurserecord nurserecord) throws Exception;


    ResultVo<Page<NurseRecordsVo>> queryNurseRecordsVo(NurseRecordDTO nurseRecordDTo) throws Exception;
}