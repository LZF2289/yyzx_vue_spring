package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.dto.CustomerPreferenceDTO;
import com.neuedu.yyzx.mapper.CustomerpreferenceMapper;
import com.neuedu.yyzx.pojo.Customerpreference;
import com.neuedu.yyzx.service.CustomerpreferenceService;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.CustomerPreferenceVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class CustomerpreferenceServiceImpl extends ServiceImpl<CustomerpreferenceMapper, Customerpreference> implements CustomerpreferenceService {

    @Resource
    private CustomerpreferenceMapper customerpreferenceMapper;

    @Override
    public ResultVo<Page<CustomerPreferenceVo>> ListCustomerPreferenceVoPage(CustomerPreferenceDTO customerPreferenceDTo) throws Exception {
        Page<CustomerPreferenceVo> page = new Page<>(customerPreferenceDTo.getPageSize(), 6);
        customerpreferenceMapper.selectCustomerPreferenceVo(page, customerPreferenceDTo.getCustomerName());
        return ResultVo.ok(page);
    }
}
