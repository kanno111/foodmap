package com.foodmap.restaurant.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/** 独立选店条件，省略筛选字段时使用不限。 */
@Data
public class RestaurantPickerRequest {
    @Pattern(regexp = "ANY|QINGSHUIHE|SHAHE|USER")
    private String range;

    private Integer distanceMeters;

    @Pattern(regexp = "ANY|15|30|50|100")
    private String budget;

    /** 五分制最低综合口碑分。 */
    @Pattern(regexp = "ANY|3|3\\.5|4")
    private String minRating;

    @Pattern(regexp = "[A-Z][A-Z0-9_]{0,31}")
    private String category;

    @Pattern(regexp = "ANY|DINE_IN|DELIVERY")
    private String diningMode;

    @DecimalMin("-90")
    @DecimalMax("90")
    private BigDecimal latitude;

    @DecimalMin("-180")
    @DecimalMax("180")
    private BigDecimal longitude;

    /** 已展示与已预取ID均排除；设置请求体规模上限，不拼接SQL或传递分页参数。 */
    @NotNull
    @Size(max = 50000)
    private List<@NotNull @Pattern(regexp = "[1-9][0-9]{0,18}") String> excludeIds = List.of();

    /** 非空时只复核这批预取/历史店铺，按请求顺序返回仍符合条件项，不消耗新候选。 */
    @NotNull
    @Size(max = 5)
    private List<@NotNull @Pattern(regexp = "[1-9][0-9]{0,18}") String> checkIds = List.of();

    @AssertTrue(message = "距离只能选择1、3或5公里")
    public boolean isDistanceValid() {
        return distanceMeters == null || List.of(1000, 3000, 5000).contains(distanceMeters);
    }

    @AssertTrue(message = "指定距离需要选择出发位置")
    public boolean isDistanceOriginValid() {
        return distanceMeters == null || (range != null && !"ANY".equals(range));
    }

    /** 校区中心由服务端解析，选择用户位置时必须提供成对的GCJ-02坐标。 */
    @AssertTrue(message = "只有选择我的位置时才可传入一对有效坐标")
    public boolean isLocationValid() {
        return "USER".equals(range)
                ? latitude != null && longitude != null
                : latitude == null && longitude == null;
    }
}
