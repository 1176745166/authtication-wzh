package com.wzh.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Auther: wzh
 * @Date: 2025/12/24 - 12 - 24 - 16:37
 * @Description: com.wzh.dto
 * @version: 1.0
 */
@Data
public class ProductDTO {

    @NotBlank(message = "商品名称不能为空")
    private String productName;

    @Min(value = 0, message = "最小价格不能小于0")
    private BigDecimal minPrice;

    @Max(value = 1000000, message = "最大价格不能大于1000000")
    private BigDecimal maxPrice;

    @NotNull(message = "pageNum不能为空")
    @Schema(description = "页码",requiredMode = Schema.RequiredMode.REQUIRED)
    private Long pageNum = 1L;

    @NotNull(message = "pageSize不能为空")
    @Schema(description = "每页数量",requiredMode = Schema.RequiredMode.REQUIRED)
    private Long pageSize = 10L;

}
