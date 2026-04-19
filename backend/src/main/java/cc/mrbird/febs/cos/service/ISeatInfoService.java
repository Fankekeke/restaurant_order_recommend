package cc.mrbird.febs.cos.service;

import cc.mrbird.febs.cos.entity.SeatInfo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.apache.ibatis.annotations.Param;

import java.util.LinkedHashMap;

/**
 * @author FanK
 */
public interface ISeatInfoService extends IService<SeatInfo> {


    /**
     * 分页获取桌台信息
     *
     * @param page     分页对象
     * @param seatInfo 桌台信息
     * @return 结果
     */
    IPage<LinkedHashMap<String, Object>> queryPage(Page<SeatInfo> page, @Param("seatInfo") SeatInfo seatInfo);
}
