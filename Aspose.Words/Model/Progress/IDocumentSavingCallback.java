// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 09/12/2021 by Dmitry Sokolov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Implement this interface if you want to have your own custom method called during saving a document.
 */
public interface IDocumentSavingCallback
{
    /**
     * This is called to notify of document saving progress.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The primary uses for this interface is to allow application code to obtain progress status and abort saving process.
     * <p>
     * </p>
     * An exception should be threw from the progress callback for abortion and it should be caught in the consumer code.
     * <p>
     * </p>
     * </p>
     *
     * @param args An argument of the event.
     */
    public void notify(DocumentSavingArgs args);
}

