package com.wzh;

import com.wzh.domain.Product;
import com.wzh.mapper.ProductMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

/**
 * @Auther: wzh
 * @Date: 2025/12/24 - 12 - 24 - 15:35
 * @Description: com.wzh
 * @version: 1.0
 */
@SpringBootTest
public class SpringbootWebTest {

    @Autowired
    private ProductMapper  productMapper;

    @Test
    void test(){
        List<Product> products = productMapper.selectList(null);
        products.forEach(System.out::println);
    }
    }

