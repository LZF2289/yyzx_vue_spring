package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.dto.OutwardDTO;
import com.neuedu.yyzx.pojo.Outward;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.OutwardVo;
import org.springframework.transaction.annotation.Transactional;

public interface OutwardService extends IService<Outward> {
    @Transactional(rollbackFor = Exception.class)

    /**
     * 审批登记（护工申请）
     */
    ResultVo examineOutward(Outward outward) throws Exception;

    ResultVo<Page<OutwardVo>> queryOutwardVo(OutwardDTO outwardDTO)throws Exception;
}
