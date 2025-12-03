package com.example.basestation.mybatis;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;

/**
 * 通用service
 * @author gxs
 */
public abstract class BaseServiceImpl<M extends BaseMapper<T>, T extends BaseEntity> implements BaseService<T> {


    /**
     * 防止sql注入
     */
    private static final String FIELD_REGEX = "(?:')|(?:--)|(/\\*(?:.|[\\n\\r])*?\\*/)|"
            + "(\\b(select|update|union|and|or|delete|insert|trancate|char|into|substr|ascii|declare|exec|count|master|drop|execute)\\b)";

    private static final Pattern SQL_PATTERN = Pattern.compile(FIELD_REGEX, Pattern.CASE_INSENSITIVE);

    /**
     * 持久层对象
     */
    @SuppressWarnings("all")
    @Autowired
    protected M mapper;

    /**
     * 根据id获取单条数据
     */
    @Override
    public T get(String id) {
        return mapper.selectById(id);
    }

    /**
     * 查询列表数据
     */
    @Override
    public List<T> getList() {
        return mapper.selectList(null);
    }

    /**
     * 根据实体查询列表数据
     */
    @Override
    public List<T> getList(QueryWrapper queryWrapper) {
        return mapper.selectList(queryWrapper);
    }



    @Override
    public void update(T t) {
         mapper.updateById(t);
    }



    /**
     * 删除数据
     */
    @Transactional
    @Override
    public void remove(String id) {
        mapper.deleteById(id);
    }

    /**
     * 批量删除数据
     */
    @Transactional
    @Override
    public void removeBatch(String[] ids) {
        this.removeBatch(Arrays.asList(ids));
    }

    /**
     * 批量删除数据
     */
    @Transactional
    @Override
    public void removeBatch(Collection<? extends Serializable> ids) {
        mapper.deleteBatchIds(ids);
    }

}
