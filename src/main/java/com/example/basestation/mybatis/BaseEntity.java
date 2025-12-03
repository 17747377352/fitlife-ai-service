package com.example.basestation.mybatis;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * Entity基类
 * @author gxs
 */
@Data
public abstract class BaseEntity implements Serializable {

    private static final long serialVersionUID = -7378108674048898228L;



//    /**
//     * 创建人
//     */
//    @JsonInclude(JsonInclude.Include.NON_NULL)
//    protected Long createBy;
//
//    /**
//     * 创建时间
//     */
//
//    @JsonInclude(JsonInclude.Include.NON_NULL)
//    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
//    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    protected Date createTime;
//
//
//    /**
//     * 更新时间
//     */
//    @JsonInclude(JsonInclude.Include.NON_NULL)
//    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
//    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    protected Date updateTime;


    /**
     * 新增前初始化方法，需手动调
     */
    public void preInsert() {
//        this.createTime = new Date();
//        this.updateTime = this.createTime;
    }

    /**
     * 修改前初始化方法，需手动调
     */
    public void preUpDate() {
//        this.updateTime = new Date();
    }

}
