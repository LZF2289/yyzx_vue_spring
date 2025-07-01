package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.dto.CustomerPreferenceDTO;
import com.neuedu.yyzx.pojo.Customerpreference;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.CustomerPreferenceVo;

public interface CustomerpreferenceService extends IService<Customerpreference> {
    ResultVo<Page<CustomerPreferenceVo>> ListCustomerPreferenceVoPage(CustomerPreferenceDTO customerPreferenceDTo) throws Exception;
}
