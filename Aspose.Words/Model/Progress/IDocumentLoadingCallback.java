// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 22/09/2021 by Dmitry Sokolov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Implement this interface if you want to have your own custom method called during loading a document.
 */
public interface IDocumentLoadingCallback
{
    /**
     * This is called to notify of document loading progress.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The primary uses for this interface is to allow application code to obtain progress status and abort loading process.
     * <p>
     * </p>
     * An exception should be threw from the progress callback for abortion and it should be caught in the consumer code.
     * <p>
     * </p>
     * </p>
     *
     * @see com.aspose.words.LoadOptions#getProgressCallback()
     * @see com.aspose.words.LoadOptions#setProgressCallback(com.aspose.words.IDocumentLoadingCallback)
     * @param args An argument of the event.
     */
    public void notify(DocumentLoadingArgs args);
}

