package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.dto.MealDTO;
import com.neuedu.yyzx.mapper.MealMapper;
import com.neuedu.yyzx.pojo.Meal;
import com.neuedu.yyzx.service.MealService;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.MealVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class MealServiceImpl extends ServiceImpl<MealMapper, Meal> implements MealService {
    @Resource
    private MealMapper mealMapper;

    @Override
    public ResultVo<Page<MealVo>> listMealVoPage(MealDTO mealDTO) throws Exception {
        Page<MealVo> page = new Page<>(mealDTO.getPageSize(), 5);
        mealMapper.selectMealVo(page, mealDTO.getWeekDay(), mealDTO.getMealType());
        return ResultVo.ok(page);
    }
}