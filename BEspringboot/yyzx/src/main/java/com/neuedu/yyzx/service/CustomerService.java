package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.dto.KhxxDTO;
import com.neuedu.yyzx.pojo.Customer;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.KhxxCustomerVo;
import org.springframework.transaction.annotation.Transactional;

public interface CustomerService extends IService<Customer> {

    ResultVo addCustomer(Customer customer) throws Exception;

    ResultVo<Page<KhxxCustomerVo>> khxxFindCustomer(KhxxDTO khxxDTO) throws Exception;

    ResultVo removeCustomer(Integer id, Integer bedId) throws Exception;

    ResultVo editCustomer(Customer customer) throws Exception;
}
