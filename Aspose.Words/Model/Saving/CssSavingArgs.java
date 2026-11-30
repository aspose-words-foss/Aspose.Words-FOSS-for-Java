// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 12/09/2012 by Alexey Butalov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.Debug;


/**
 * Provides data for the {@link com.aspose.words.ICssSavingCallback#cssSaving(com.aspose.words.CssSavingArgs)} event.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/save-a-document/">
 * Save a Document
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * <p>
 * By default, when Aspose.Words saves a document to HTML, it saves CSS information inline (as a value of the <b>style</b> attribute on every element).
 * </p>
 * <p>
 * {@link com.aspose.words.CssSavingArgs} allows to save CSS information into file by providing your own stream object.
 * </p>
 * <p>
 * To save CSS into stream, use the {@link com.aspose.words.CssSavingArgs#getCssStream()} / {@link com.aspose.words.CssSavingArgs#setCssStream(java.io.OutputStream)} property.
 * </p>
 * <p>
 * To suppress saving CSS into a file and embedding to HTML document use the {@link com.aspose.words.CssSavingArgs#isExportNeeded()} / {@link com.aspose.words.CssSavingArgs#isExportNeeded(boolean)} property.
 * </p>
 * </p>
 */
public class CssSavingArgs
{
    /// <summary>
    /// Ctor. Should be internal. Client code won't create this object.
    /// </summary>
    CssSavingArgs(Document document)
    {
        Debug.assertTrue(document != null);
        mDocument = document;
    }

    /**
     * Gets the document object that is currently being saved.
     *
     * @return The document object that is currently being saved.
     */
    public Document getDocument() { return mDocument; }

    /**
     * Specifies whether Aspose.Words should keep the stream open or close it after saving an CSS information.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default is {@code false} and Aspose.Words will close the stream you provided in the {@link com.aspose.words.CssSavingArgs#getCssStream()} / {@link com.aspose.words.CssSavingArgs#setCssStream(java.io.OutputStream)} property after writing an CSS information into it. Specify {@code true} to keep the stream open.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CssSavingArgs#getCssStream()
     * @see com.aspose.words.CssSavingArgs#setCssStream(java.io.OutputStream)
     * @return The corresponding {@code boolean} value.
     */
    public boolean getKeepCssStreamOpen() { return mKeepCssStreamOpen; }
    /**
     * Specifies whether Aspose.Words should keep the stream open or close it after saving an CSS information.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default is {@code false} and Aspose.Words will close the stream you provided in the {@link com.aspose.words.CssSavingArgs#getCssStream()} / {@link com.aspose.words.CssSavingArgs#setCssStream(java.io.OutputStream)} property after writing an CSS information into it. Specify {@code true} to keep the stream open.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CssSavingArgs#getCssStream()
     * @see com.aspose.words.CssSavingArgs#setCssStream(java.io.OutputStream)
     * @param value The corresponding {@code boolean} value.
     */
    public void setKeepCssStreamOpen(boolean value) { mKeepCssStreamOpen = value; }

    /**
     * Allows to specify the stream where the CSS information will be saved to.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property allows you to save CSS information to a stream.
     * </p>
     * <p>
     * The default value is {@code null}. This property doesn't suppress saving CSS information to a file or embedding to HTML document. To suppress exporting CSS use the {@link com.aspose.words.CssSavingArgs#isExportNeeded()} / {@link com.aspose.words.CssSavingArgs#isExportNeeded(boolean)} property.
     * </p>
     * <p>
     * Using {@link com.aspose.words.ICssSavingCallback} you cannot substitute CSS with another. It is intended only for saving CSS to a stream.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CssSavingArgs#getKeepCssStreamOpen()
     * @see com.aspose.words.CssSavingArgs#setKeepCssStreamOpen(boolean)
     * @return The corresponding {@link java.io.InputStream} value.
     */
    // Replaces the Stream with java.io.OutputStream in Java public API.
    public java.io.OutputStream getCssStream() { return mCssStream; }
    /**
     * Allows to specify the stream where the CSS information will be saved to.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property allows you to save CSS information to a stream.
     * </p>
     * <p>
     * The default value is {@code null}. This property doesn't suppress saving CSS information to a file or embedding to HTML document. To suppress exporting CSS use the {@link com.aspose.words.CssSavingArgs#isExportNeeded()} / {@link com.aspose.words.CssSavingArgs#isExportNeeded(boolean)} property.
     * </p>
     * <p>
     * Using {@link com.aspose.words.ICssSavingCallback} you cannot substitute CSS with another. It is intended only for saving CSS to a stream.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CssSavingArgs#getKeepCssStreamOpen()
     * @see com.aspose.words.CssSavingArgs#setKeepCssStreamOpen(boolean)
     * @param value The corresponding {@link java.io.InputStream} value.
     */
    public void setCssStream(java.io.OutputStream value) { mCssStream = value; }
    private java.io.OutputStream mCssStream;

    /**
     * Allows to specify whether the CSS will be exported to file and embedded to HTML document. Default is {@code true}. When this property is {@code false}, the CSS information will not be saved to a CSS file and will not be embedded to HTML document.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isExportNeeded() { return mIsExportNeeded; }
    /**
     * Allows to specify whether the CSS will be exported to file and embedded to HTML document. Default is {@code true}. When this property is {@code false}, the CSS information will not be saved to a CSS file and will not be embedded to HTML document.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void isExportNeeded(boolean value) { mIsExportNeeded = value; }

    /// <summary>
    /// Exists to make calling code autoportable.
    /// </summary>
    boolean hasUserStream() { return mCssStream != null; }

    /// <summary>
    /// Exists to make calling code autoportable.
    /// </summary>
    UserStreamWrapper createUserStreamWrapper()
    {
        return new UserStreamWrapper(mCssStream, mKeepCssStreamOpen);
    }

    private /*final*/ Document mDocument;
    private boolean mKeepCssStreamOpen;
    private boolean mIsExportNeeded = true;
}

