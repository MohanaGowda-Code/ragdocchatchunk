package com.aiworld.ragdocchatchunk.controller;


import com.aiworld.ragdocchatchunk.model.DocumentChunk;
import com.aiworld.ragdocchatchunk.service.ChunkingService;
import com.aiworld.ragdocchatchunk.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/rag")
public class RagController {

    @Autowired
    private DocumentService documentService;

    @Autowired
    private ChunkingService chunkingService;

    @PostMapping("/upload")
    public List<DocumentChunk> upload(@RequestParam("file") MultipartFile file) {
        String extractedText = documentService.extractText(file);
        System.out.println("Extracted text length: " + extractedText.length());
        return chunkingService.chunkText(extractedText);
    }

}
