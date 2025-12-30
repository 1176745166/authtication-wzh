package com.wzh.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wzh.domain.Product;
import org.apache.ibatis.annotations.Mapper;

/**
 * Product Mapper接口
 */
@Mapper
public interface ProductMapper extends BaseMapper<Product> {

}