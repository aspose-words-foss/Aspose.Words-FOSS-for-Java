// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 25/08/2011 by Kamimura Andrey

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Implement this interface if you want to control how Aspose.Words loads external resource when importing a document and inserting images using {@link com.aspose.words.DocumentBuilder}.
 */
public interface IResourceLoadingCallback
{
    /**
     * Called when Aspose.Words loads any external resource.
     */
    public /*ResourceLoadingAction*/int resourceLoading(ResourceLoadingArgs args) throws Exception;
}

