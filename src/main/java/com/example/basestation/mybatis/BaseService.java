package com.example.basestation.mybatis;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * 基础service接口
 *
 * @author gxs
 */
public interface BaseService<T> {

    /**
     * 根据id获取单条数据
     */
    T get(String id);

    /**
     * 查询所有列表数据
     */
    List<T> getList();

    /**
     * 根据实体查询列表数据
     */
    List<T> getList(QueryWrapper queryWrapper);


    /**
     * 根据实体查询列表数据
     */
    void update(T t);

    /**
     * 删除数据
     */
    void remove(String id);

    /**
     * 批量删除数据
     */
    void removeBatch(String[] ids);

    /**
     * 批量删除数据
     */
    void removeBatch(Collection<? extends Serializable> ids);

}
