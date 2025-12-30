package com.wzh.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wzh.domain.Product;
import com.wzh.dto.ProductDTO;
import com.wzh.mapper.ProductMapper;
import com.wzh.service.IProductService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

/**
 * Product 服务实现类
 */
@Service
@AllArgsConstructor
@Slf4j
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements IProductService {

    /**
     * 查询Product
     *
     * @param productId Product主键
     * @return Product
     */
    @Override
    public Product selectProductById(Long productId) {
        return this.baseMapper.selectById(productId);
    }

    /**
     * 查询Product列表
     *
     * @param product Product
     * @return Product集合
     */
    @Override
    public List<Product> selectProductList(Product product) {

        return null;
    }

    /**
     * 新增Product
     *
     * @param product Product
     * @return 结果
     */
    @Override
    public int insertProduct(Product product) {
        return this.baseMapper.insert(product);
    }

    /**
     * 修改Product
     *
     * @param product Product
     * @return 结果
     */
    @Override
    public int updateProduct(Product product) {
        return this.baseMapper.updateById(product);
    }

    /**
     * 批量删除Product
     *
     * @param productIds 需要删除的Product主键集合
     * @return 结果
     */
    @Override
    public int deleteProductByIds(Long[] productIds) {
        return this.baseMapper.deleteBatchIds(Arrays.asList(productIds));
    }

    /**
     * 删除Product信息
     *
     * @param productId Product主键
     * @return 结果
     */
    @Override
    public int deleteProductById(Long productId) {
        return this.baseMapper.deleteById(productId);
    }

    @Override
    public IPage<Product> getProductPageList(ProductDTO productDTO) {

            //构建分页对象
            IPage<Product> page = new Page<>(productDTO.getPageNum(), productDTO.getPageSize());
            LambdaQueryWrapper<Product> queryWrapper = new LambdaQueryWrapper<>();
            //构建查询条件
            if (ObjectUtil.isNotEmpty(productDTO.getProductName())){
                queryWrapper.like(Product::getProductName, productDTO.getProductName());
            }
                        
            // 添加价格范围筛选条件
            if (productDTO.getMinPrice() != null) {
                queryWrapper.ge(Product::getCurrentPrice, productDTO.getMinPrice());
            }
            if (productDTO.getMaxPrice() != null) {
                queryWrapper.le(Product::getCurrentPrice, productDTO.getMaxPrice());
            }
                        
            // 直接返回查询结果，避免重新构造Page对象导致total丢失
            return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public void exportProductList() {
        List<Product> products = this.baseMapper.selectList(null);
    }
}