/**
 * 
 */
package com.xj.mapper;

/**
 * 
 */


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.xj.entity.Document;

import java.util.List;

/**
 * Document Mapper
 */
@Mapper
public interface DocumentMapper {

    /**
     * 根据ID查询文档
     */
    Document selectById(@Param("id") String id);

    /**
     * 查询所有文档，按 sort_index 和 updated_at 排序
     */
    List<Document> selectAll();
    
    List<Document> sidebar();

    /**
     * 插入新文档
     */
    int insert(Document document);

    /**
     * 更新文档
     */
    int update(Document document);

    /**
     * 根据ID删除文档
     */
    int deleteById(@Param("id") String id);
}
