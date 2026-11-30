// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 31/07/2010 by Viktor Sazhaev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Implement this interface if you want to receive notifications and control how Aspose.Words saves document parts when exporting a document to {@link com.aspose.words.SaveFormat#HTML} or {@link com.aspose.words.SaveFormat#EPUB} format.
 */
public interface IDocumentPartSavingCallback
{
    /**
     * Called when Aspose.Words is about to save a document part.
     */
    public void documentPartSaving(DocumentPartSavingArgs args) throws Exception;
}

