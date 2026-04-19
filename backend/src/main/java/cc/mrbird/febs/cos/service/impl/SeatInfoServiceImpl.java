package cc.mrbird.febs.cos.service.impl;

import cc.mrbird.febs.cos.entity.SeatInfo;
import cc.mrbird.febs.cos.dao.SeatInfoMapper;
import cc.mrbird.febs.cos.service.ISeatInfoService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;

/**
 * @author FanK
 */
@Service
public class SeatInfoServiceImpl extends ServiceImpl<SeatInfoMapper, SeatInfo> implements ISeatInfoService {

    /**
     * 分页获取桌台信息
     *
     * @param page     分页对象
     * @param seatInfo 桌台信息
     * @return 结果
     */
    @Override
    public IPage<LinkedHashMap<String, Object>> queryPage(Page<SeatInfo> page, SeatInfo seatInfo) {
        return baseMapper.queryPage(page, seatInfo);
    }
}
