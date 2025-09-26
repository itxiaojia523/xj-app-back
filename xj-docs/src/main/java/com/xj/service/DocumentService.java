/**
 * 
 */
package com.xj.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.xj.entity.Document;
import com.xj.mapper.DocumentMapper;

@Service
public class DocumentService {
    private final DocumentMapper documentMapper;

    public DocumentService(DocumentMapper documentMapper) {
        this.documentMapper = documentMapper;
    }

    public List<Document> listAll() {
        return documentMapper.selectAll();
    }
    
    public List<Document> sidebar() {
        return documentMapper.sidebar();
    }

    public Document getById(String id) {
        return documentMapper.selectById(id);
    }

    public int create(Document doc) {
        return documentMapper.insert(doc);
    }

    public int update(Document doc) {
        return documentMapper.update(doc);
    }

    public int delete(String id) {
        return documentMapper.deleteById(id);
    }
}
