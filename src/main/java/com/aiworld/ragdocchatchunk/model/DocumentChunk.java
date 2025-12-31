package com.aiworld.ragdocchatchunk.model;


public class DocumentChunk {

    private final int index;
    private final String content;

    public DocumentChunk(int index, String content) {
        this.index = index;
        this.content = content;
    }

    public int getIndex() {
        return index;
    }

    public String getContent() {
        return content;
    }
}

