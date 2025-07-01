package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.dto.NurseRecordDTO;
import com.neuedu.yyzx.mapper.CustomernurseitemMapper;
import com.neuedu.yyzx.mapper.NurserecordMapper;
import com.neuedu.yyzx.pojo.Customernurseitem;
import com.neuedu.yyzx.pojo.Nurserecord;
import com.neuedu.yyzx.service.NurserecordService;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.NurseRecordsVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

@Service
public class NurserecordServiceImpl extends ServiceImpl<NurserecordMapper, Nurserecord> implements NurserecordService {
    @Resource
    private CustomernurseitemMapper customernurseitemMapper;
    @Resource
    private NurserecordMapper nurserecordMapper;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public ResultVo addNurseRecord(Nurserecord nurserecord) throws Exception{
// 生成护理记录
        nurserecord.setIsDeleted(0);//款认生效
        boolean temp=save(nurserecord);
        //查询当前用户的护理项目余量
        QueryWrapper qw=new QueryWrapper();
        qw.eq("custormer_id",nurserecord.getCustomerId());
        qw.eq("item_id",nurserecord.getItemId());
        qw.eq(  "is_deleted", 0);
        Customernurseitem customernurseitem=customernurseitemMapper.selectOne(qw);
        //修改用户护理项目数量
        UpdateWrapper uw=new UpdateWrapper();
        uw.set("nurse_number",customernurseitem.getNurseNumber()-nurserecord.getNursingcount());//余量-当前护理
        uw.eq("custormer_id",nurserecord.getCustomerId());
        uw.eq("item_id",nurserecord.getItemId());
        uw.eq(  "is_deleted", 0);
        int row=customernurseitemMapper.update(null,uw);
        if(!(temp && row>0)){
            throw new Exception("护理记录生成失败");
        }
        return ResultVo.ok("护理记录生成成功");
}

@Override
public ResultVo<Page<NurseRecordsVo>> queryNurseRecordsVo(NurseRecordDTO nurseRecordDTo) throws Exception{
    Page<NurseRecordsVo>page=new Page<>(nurseRecordDTo.getPageSize(),6);
    nurserecordMapper.selectNurseRecordsVo(page,nurseRecordDTo.getCustomerId());
    return ResultVo.ok(page);
}

}
