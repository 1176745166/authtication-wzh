package com.wzh.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wzh.domain.Product;
import com.wzh.dto.ProductDTO;

import java.util.List;

/**
 * Product Service接口
 */
public interface IProductService extends IService<Product> {

    /**
     * 查询Product
     * @param productId Product主键
     * @return Product
     */
    Product selectProductById(Long productId);

    /**
     * 查询Product列表
     * @param product Product
     * @return Product集合
     */
    List<Product> selectProductList(Product product);

    /**
     * 新增Product
     * @param product Product
     * @return 结果
     */
    int insertProduct(Product product);

    /**
     * 修改Product
     * @param product Product
     * @return 结果
     */
    int updateProduct(Product product);

    /**
     * 批量删除Product
     * @param productIds 需要删除的Product主键集合
     * @return 结果
     */
    int deleteProductByIds(Long[] productIds);

    /**
     * 删除Product信息
     * @param productId Product主键
     * @return 结果
     */
    int deleteProductById(Long productId);

    /**
     * 分页查询Product信息
     * @param productDTO productDTO
     * @return 结果
     */
    IPage<Product> getProductPageList(ProductDTO productDTO);

    /**
     * 导出Product信息
     * @return 结果
     */
    void exportProductList();

}