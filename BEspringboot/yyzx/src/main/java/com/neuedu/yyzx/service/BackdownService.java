package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.dto.BackdownDTO;
import com.neuedu.yyzx.pojo.Backdown;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.BackdownVo;

public interface BackdownService  extends IService<Backdown> {
    ResultVo<Page<BackdownVo>> listBackdownVo(BackdownDTO backdownDTO) throws Exception;

    ResultVo examineBackdown(Backdown backdown) throws Exception;
}
