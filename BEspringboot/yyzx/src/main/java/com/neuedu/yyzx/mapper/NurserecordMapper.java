package com.neuedu.yyzx.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neuedu.yyzx.pojo.Nurserecord;
import com.neuedu.yyzx.vo.NurseRecordsVo;
import org.apache.ibatis.annotations.Param;

public interface NurserecordMapper extends BaseMapper<Nurserecord> {
    Page<NurseRecordsVo> selectNurseRecordsVo(@Param("page")Page<NurseRecordsVo> page,@Param("custormerId") Integer custormerId);
}
