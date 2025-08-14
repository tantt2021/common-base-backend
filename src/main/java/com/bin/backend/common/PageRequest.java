package com.bin.backend.common;

import lombok.Data;

/**
 * 通用的分页请求类
 * @Author: tantingjia
 * @Date: 2025/1/23 22:42
 **/
@Data
public class PageRequest {

    /**
     * 当前页号
     */
    private int current = 1;

    /**
     * 页面大小
     */
    private int pageSize = 10;

    /**
     * 排序字段
     */
    private String sortField;

    /**
     * 排序顺序（默认降序）
     */
    private String sortOrder = "descend";
}

