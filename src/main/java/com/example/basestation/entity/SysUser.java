package com.example.basestation.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.example.basestation.mybatis.BaseEntity;
import lombok.Data;

/**
 *
 */
@Data
@TableName("user")
public class SysUser extends BaseEntity {

    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     *
     */
    private String userId;

}

