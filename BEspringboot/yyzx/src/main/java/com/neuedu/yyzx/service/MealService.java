package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.dto.MealDTO;
import com.neuedu.yyzx.pojo.Meal;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.MealVo;

public interface MealService extends IService<Meal> {
    ResultVo<Page<MealVo>> listMealVoPage(MealDTO mealDTO) throws Exception;
}
