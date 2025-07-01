package com.neuedu.yyzx.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neuedu.yyzx.mapper.BedMapper;
import com.neuedu.yyzx.mapper.RoomMapper;
import com.neuedu.yyzx.pojo.Room;
import com.neuedu.yyzx.service.RoomService;
import com.neuedu.yyzx.utils.ResultVo;
import com.neuedu.yyzx.vo.CwsyBedVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class RoomServiceImpl extends ServiceImpl<RoomMapper,Room> implements RoomService {

    @Resource
    private BedMapper bedMapper;
    @Resource
    private RoomMapper roonMapper;
    @Override
    public ResultVo<CwsyBedVo> findCwsyBedVo(String floor) throws Exception{
        //统计床
        CwsyBedVo cwsyBedVo=bedMapper.selectBedCount();
        QueryWrapper qwRoomList=new QueryWrapper();
        qwRoomList.eq("room_floor",floor);
        //查陶所有房间
        List<Room> rooms=list(qwRoomList);
        for(Room room:rooms) {
            //查询每个房间的床位信息
            QueryWrapper qwBedList = new QueryWrapper();
            qwBedList.eq("room_no", room.getRoomNo());
            room.setBedList(bedMapper.selectList(qwBedList));
        }
        cwsyBedVo.setRoomList(rooms);

        return ResultVo.ok(cwsyBedVo);
    }
}