package com.bin.backend.common;

import lombok.Data;

import java.io.Serializable;

/**
 * @Author: tantingjia
 * @Date: 2025/1/23 22:43
 **/
@Data
public class DeleteRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    private static final long serialVersionUID = 1L;
}
