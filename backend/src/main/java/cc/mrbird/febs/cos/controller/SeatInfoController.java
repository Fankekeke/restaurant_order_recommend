package cc.mrbird.febs.cos.controller;


import cc.mrbird.febs.common.utils.R;
import cc.mrbird.febs.cos.entity.MerchantInfo;
import cc.mrbird.febs.cos.entity.SeatInfo;
import cc.mrbird.febs.cos.service.IMerchantInfoService;
import cc.mrbird.febs.cos.service.ISeatInfoService;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * @author FanK
 */
@RestController
@RequestMapping("/cos/seat-info")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class SeatInfoController {

    private final ISeatInfoService seatInfoService;

    private final IMerchantInfoService merchantInfoService;

    /**
     * 分页获取桌台信息
     *
     * @param page     分页对象
     * @param seatInfo 桌台信息
     * @return 结果
     */
    @GetMapping("/page")
    public R page(Page<SeatInfo> page, SeatInfo seatInfo) {
        return R.ok(seatInfoService.queryPage(page, seatInfo));
    }

    /**
     * 获取所有桌台信息
     *
     * @return 结果
     */
    @GetMapping("/list")
    public R queryAllSeatInfo() {
        return R.ok(seatInfoService.list());
    }

    /**
     * 获取ID获取桌台详情
     *
     * @param id 主键
     * @return 结果
     */
    @GetMapping("/{id}")
    public R detail(@PathVariable("id") Integer id) {
        return R.ok(seatInfoService.getById(id));
    }

    /**
     * 获取桌台信息列表
     *
     * @return 结果
     */
    @GetMapping("/list")
    public R list() {
        return R.ok(seatInfoService.list());
    }

    /**
     * 新增桌台信息
     *
     * @param seatInfo 桌台信息
     * @return 结果
     */
    @PostMapping
    public R save(SeatInfo seatInfo) {
        MerchantInfo merchantInfo = merchantInfoService.getOne(Wrappers.<MerchantInfo>lambdaQuery().eq(MerchantInfo::getId, seatInfo.getMerchantId()));
        seatInfo.setMerchantId(merchantInfo.getId());
        seatInfo.setCreateDate(DateUtil.formatDateTime(new Date()));
        seatInfo.setStatus("空闲");
        return R.ok(seatInfoService.save(seatInfo));
    }

    /**
     * 修改桌台信息
     *
     * @param seatInfo 桌台信息
     * @return 结果
     */
    @PutMapping
    public R edit(SeatInfo seatInfo) {
        return R.ok(seatInfoService.updateById(seatInfo));
    }

    /**
     * 删除桌台信息
     *
     * @param ids ids
     * @return 桌台信息
     */
    @DeleteMapping("/{ids}")
    public R deleteByIds(@PathVariable("ids") List<Integer> ids) {
        return R.ok(seatInfoService.removeByIds(ids));
    }
}
