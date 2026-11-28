package com.foodmap.restaurant.vo;

import lombok.Data;

import java.math.BigDecimal;

/** 公开店铺已确认坐标的范围，使用地图接口统一的GCJ-02口径。 */
@Data
public class RestaurantMapBoundsVo {
    private BigDecimal west;
    private BigDecimal east;
    private BigDecimal south;
    private BigDecimal north;
}
