/**
 * 
 */
package com.xj.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.xj.entity.Document;
import com.xj.service.DocumentService;

/**
 * 
 */
@RestController
@RequestMapping("/api/docs")
public class DocumentController {
    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @GetMapping
    public List<Document> list() {
    	
    	
        return documentService.listAll();
    }
    
    @GetMapping("/sidebar")
    public List<Document> sidebar() {
        return documentService.sidebar();
    }

    @GetMapping("/{id}")
    public Document getById(@PathVariable String id) {
        return documentService.getById(id);
    }

    @PostMapping
    public Document create(@RequestBody Document doc) {
        documentService.create(doc);
        return doc;
    }

    @PutMapping("/{id}")
    public String update(@PathVariable String id, @RequestBody Document doc) {
        doc.setId(id);
        documentService.update(doc);
        return "Updated";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        documentService.delete(id);
        return "Deleted";
    }
}
