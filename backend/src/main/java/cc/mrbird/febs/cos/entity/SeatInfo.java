package cc.mrbird.febs.cos.entity;

import java.time.LocalDateTime;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 桌台管理
 *
 * @author FanK
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class SeatInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 桌台编号
     */
    private String code;

    /**
     * 桌台名称
     */
    private String name;

    /**
     * 座位数量
     */
    private Integer seatNum;

    /**
     * 当前状态（空闲 就餐中）
     */
    private String status;

    /**
     * 图片
     */
    private String images;

    /**
     * 类型（普通 小包间 大包间）
     */
    private String type;

    /**
     * 创建时间
     */
    private String createDate;

    /**
     * 所属
     */
    private Integer merchantId;


}
