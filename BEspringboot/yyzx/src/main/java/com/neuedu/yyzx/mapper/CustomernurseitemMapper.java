package com.neuedu.yyzx.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neuedu.yyzx.pojo.Customernurseitem;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neuedu.yyzx.vo.CustomerNurseItemVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author wyh
 * @since 2023-11-15
 */
public interface CustomernurseitemMapper extends BaseMapper<Customernurseitem> {
    Page<CustomerNurseItemVo> selectCustomerItemVo(@Param("page")Page<CustomerNurseItemVo> page ,@Param("custormerId") Integer custormerId) throws Exception;
}
