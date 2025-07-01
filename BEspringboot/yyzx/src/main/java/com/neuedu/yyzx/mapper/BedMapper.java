package com.neuedu.yyzx.mapper;

import com.neuedu.yyzx.pojo.Bed;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neuedu.yyzx.vo.CwsyBedVo;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author wyh
 * @since 2023-11-06
 */
public interface BedMapper extends BaseMapper<Bed> {
    CwsyBedVo selectBedCount();
}
