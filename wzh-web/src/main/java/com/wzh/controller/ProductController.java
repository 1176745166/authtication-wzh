package com.wzh.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.wzh.domain.Product;
import com.wzh.dto.ProductDTO;
import com.wzh.service.IProductService;
import com.wzh.vo.ResponseVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Auther: wzh
 * @Date: 2025/12/24 - 12 - 24 - 16:34
 * @Description: com.wzh.controller
 * @version: 1.0
 */
@Slf4j
@RestController
@RequestMapping("/api/product")
@AllArgsConstructor
@Tag(name = "商品接口", description = "商品接口")
public class ProductController {

    private final IProductService productService;


    @RequestMapping("/get-product-list")
    @Operation(summary = "分页查询商品列表", description = "分页查询商品列表")
    public ResponseVO<IPage<Product>> getProductList(@RequestBody @Validated ProductDTO productDTO) {
        long start = System.currentTimeMillis();
        IPage<Product> productPageList =  productService.getProductPageList(productDTO);
        log.info("分页查询商品列表耗时：{}ms", System.currentTimeMillis() - start);
        return ResponseVO.success(productPageList);
    }

    @RequestMapping("/export-product-list")
    @Operation(summary = "导出商品列表", description = "导出商品列表")
    public ResponseVO<?> exportProductList() {
        long start = System.currentTimeMillis();
        productService.exportProductList();
        return ResponseVO.success("导出成功");
    }
}
