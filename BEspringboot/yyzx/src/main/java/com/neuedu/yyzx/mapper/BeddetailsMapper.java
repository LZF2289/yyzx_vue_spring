package com.neuedu.yyzx.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neuedu.yyzx.dto.BedDetailsDTO;
import com.neuedu.yyzx.pojo.Beddetails;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neuedu.yyzx.vo.BedDetailsVo;
import com.neuedu.yyzx.vo.KhxxCustomerVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author wyh
 * @since 2023-11-06
 */
public interface BeddetailsMapper extends BaseMapper<Beddetails> {
    Page<BedDetailsVo> selectBedDetailsVo(@Param("page") Page<BedDetailsVo> page, @Param("detailsDTO") BedDetailsDTO detailsDTO);
}
