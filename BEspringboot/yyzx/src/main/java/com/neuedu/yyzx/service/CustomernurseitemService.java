package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neuedu.yyzx.dto.CustomerNurseItemDTO;
import com.neuedu.yyzx.pojo.Customernurseitem;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Nursecontent;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.CustomerNurseItemVo;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author wyh
 * @since 2023-11-15
 */
public interface CustomernurseitemService extends IService<Customernurseitem> {
    ResultVo addItemToCustomer( List<Customernurseitem> customernurseitems) throws Exception;

    ResultVo removeCustomerLevelAndItem(Integer levelId, Integer customerId) throws Exception;

    ResultVo<Page<CustomerNurseItemVo>> listCustomerItem(CustomerNurseItemDTO customerNurseItemDTO) throws Exception;
}
