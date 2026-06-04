package quick.pager.shop.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import quick.pager.shop.user.response.Response;


import java.io.Serializable;
import java.util.Collections;
import java.util.List;

public interface IService<T> {
    /**
     * 获取对应entity的BaseMapper
     */
    BaseMapper<T> getBaseMapper();

    /**
     * 根据ID查询
     */
    T getById(Serializable id);

    /**
     * 根据Wrapper查询一条数据
     */
    T getOne(Wrapper<T> queryWrapper);

    /**
     * 根据Wrapper条件，查询总记录数
     */
    Long count(Wrapper<T> queryWrapper);

    /**
     * 查询列表
     */
    List<T> list(Wrapper<T> queryWrapper);

    /**
     * 分页查询
     * @param page : 分页请求对象，包含了前端想要的分页信息。
     * @param queryWrapper :查询条件包装器，用来设置 WHERE 条件、排序、分组等 SQL 查询条件。
     */
    IPage<T> page(IPage<T> page,Wrapper<T> queryWrapper);

    /**
     * 分页处理service
     * default 是 Java 8 引入的接口默认方法关键字。允许在接口中直接写方法体（实现代码），而不需要实现类去重写这个方法。
     * false = 不查询总条数
     * page 表示要查第N页
     * pageSize 表示每页多少条
     */
    default Response<List<T>> toPage(int page, int pageSize, Wrapper<T> wrapper){
        Long total = this.count(wrapper); //根据查询条件查条数
        List<T> result = Collections.emptyList(); //创建一个空List用于存储数据
        if( total > 0){
            result = this.page(new Page<>(page,pageSize,false),wrapper).getRecords();
        }
        return Response.toResponse(result,total);
    }
}
