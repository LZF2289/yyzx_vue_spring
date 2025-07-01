package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.dto.BackdownDTO;
import com.neuedu.yyzx.mapper.BackdownMapper;
import com.neuedu.yyzx.pojo.Backdown;
import com.neuedu.yyzx.service.BackdownService;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.BackdownVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class BackdownServiceImpl extends ServiceImpl<BackdownMapper, Backdown> implements BackdownService {
    @Resource
    private BackdownMapper backdownMapper;

    @Override
    public ResultVo<Page<BackdownVo>> listBackdownVo(BackdownDTO backdownDTO) throws Exception{
        Page<BackdownVo> page=new Page<>(backdownDTO.getPageSize(),  6);
        backdownMapper.selectBackdownVo(page,backdownDTO.getUserId());
        return ResultVo.ok(page);
    }

    @Override
    public ResultVo examineBackdown(Backdown backdown) throws Exception{
        UpdateWrapper<Backdown> updateWrapper = new UpdateWrapper();
        updateWrapper.eq("id", backdown.getId());
        updateWrapper.set("auditstatus",backdown.getAuditstatus());
        updateWrapper.set("audittime",backdown.getAudittime());
        updateWrapper.set("auditperson",backdown.getAuditperson());
        backdownMapper.update(backdown,updateWrapper);
        return ResultVo.ok("审批成功");
    }
}
