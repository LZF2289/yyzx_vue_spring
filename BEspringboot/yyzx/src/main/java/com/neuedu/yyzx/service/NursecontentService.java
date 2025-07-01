package com.neuedu.yyzx.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neuedu.yyzx.pojo.Nursecontent;
import com.neuedu.yyzx.utils.ResultVo;

import java.util.List;

public interface NursecontentService extends IService<Nursecontent> {

    ResultVo<List<Nursecontent>> ListNurseItemByLevel(Integer levelId) throws Exception;

    ResultVo updateNurseItem(Nursecontent nursecontent) throws Exception;

    ResultVo delNurseItem(Integer id) throws Exception;
}
