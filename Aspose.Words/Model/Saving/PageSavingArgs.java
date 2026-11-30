// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 03/02/2016 by Andrey Noskov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.IO.Stream;


/**
 * Provides data for the {@link com.aspose.words.IPageSavingCallback#pageSaving(com.aspose.words.PageSavingArgs)} event.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/programming-with-documents/">
 * Programming with Documents
 * </a>
 *  documentation article.
 * </p>
 */
public class PageSavingArgs
{
    /// <summary>
    /// Set current page index.
    /// </summary>
    void setPageIndex(int pageIndex)
    {
        mPageIndex = pageIndex;
    }

    /// <summary>
    /// Exists to make calling code autoportable.
    /// </summary>
    UserStreamWrapper createUserStreamWrapper()
    {
        return new UserStreamWrapper(mPageStream, mKeepPageStreamOpen);
    }

    /// <summary>
    /// Allows to specify the stream where the document page will be saved to.
    /// </summary>
    /// <remarks>
    /// <para>This property allows you to save document pages to streams instead of files.</para>
    /// 
    /// <para>The default value is <c>null</c>. When this property is <c>null</c>, the document page 
    /// will be saved to a file specified in the <see cref="PageFileName"/> property.</para>
    /// <para>If both <see cref="PageStream"/> and <see cref="PageFileName"/> are set, then PageStream will be used.</para>
    /// <seealso cref="PageFileName"/>
    /// <seealso cref="KeepPageStreamOpen"/>
    /// </remarks>
    /// <javaName>PageStream(java.io.OutputStream)</javaName>
    //JAVA: property accessor is internalized
	
    Stream getPageStreamInternal() { return mPageStream; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Allows to specify the stream where the document page will be saved to.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * This property allows you to save document pages to streams instead of files.
	 * </p>
	 * <p>
	 * The default value is {@code null}. When this property is {@code null}, the document page will be saved to a file specified in the {@link com.aspose.words.PageSavingArgs#getPageFileName()} / {@link com.aspose.words.PageSavingArgs#setPageFileName(java.lang.String)} property.
	 * </p>
	 * <p>
	 * If both {@link com.aspose.words.PageSavingArgs#getPageStream()} / {@link com.aspose.words.PageSavingArgs#setPageStream(java.io.OutputStream)} and {@link com.aspose.words.PageSavingArgs#getPageFileName()} / {@link com.aspose.words.PageSavingArgs#setPageFileName(java.lang.String)} are set, then PageStream will be used.
	 * </p>
	 * </p>
	 *
	 * @see com.aspose.words.PageSavingArgs#getPageFileName()
	 * @see com.aspose.words.PageSavingArgs#setPageFileName(java.lang.String)
	 * @see com.aspose.words.PageSavingArgs#getKeepPageStreamOpen()
	 * @see com.aspose.words.PageSavingArgs#setKeepPageStreamOpen(boolean)
	 * @return The corresponding {@link java.io.InputStream} value.
	 */
	public java.io.OutputStream getPageStream() { return Stream.toJavaOutputStream(getPageStreamInternal()); }
    //JAVA: property accessor is internalized
	
    void setPageStreamInternal(Stream value) { mPageStream = value; }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Allows to specify the stream where the document page will be saved to.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * This property allows you to save document pages to streams instead of files.
	 * </p>
	 * <p>
	 * The default value is {@code null}. When this property is {@code null}, the document page will be saved to a file specified in the {@link com.aspose.words.PageSavingArgs#getPageFileName()} / {@link com.aspose.words.PageSavingArgs#setPageFileName(java.lang.String)} property.
	 * </p>
	 * <p>
	 * If both {@link com.aspose.words.PageSavingArgs#getPageStream()} / {@link com.aspose.words.PageSavingArgs#setPageStream(java.io.OutputStream)} and {@link com.aspose.words.PageSavingArgs#getPageFileName()} / {@link com.aspose.words.PageSavingArgs#setPageFileName(java.lang.String)} are set, then PageStream will be used.
	 * </p>
	 * </p>
	 *
	 * @see com.aspose.words.PageSavingArgs#getPageFileName()
	 * @see com.aspose.words.PageSavingArgs#setPageFileName(java.lang.String)
	 * @see com.aspose.words.PageSavingArgs#getKeepPageStreamOpen()
	 * @see com.aspose.words.PageSavingArgs#setKeepPageStreamOpen(boolean)
	 * @param value The corresponding {@link java.io.InputStream} value.
	 */
	public void setPageStream(java.io.OutputStream value) { setPageStreamInternal(Stream.fromJavaOutputStream(value)); }

    /**
     * Specifies whether Aspose.Words should keep the stream open or close it after saving a document page.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default is {@code false} and Aspose.Words will close the stream you provided in the {@link com.aspose.words.PageSavingArgs#getPageStream()} / {@link com.aspose.words.PageSavingArgs#setPageStream(java.io.OutputStream)} property after writing a document page into it. Specify {@code true} to keep the stream open.
     * </p>
     * </p>
     *
     * @see com.aspose.words.PageSavingArgs#getPageStream()
     * @see com.aspose.words.PageSavingArgs#setPageStream(java.io.OutputStream)
     * @return The corresponding {@code boolean} value.
     */
    public boolean getKeepPageStreamOpen() { return mKeepPageStreamOpen; }
    /**
     * Specifies whether Aspose.Words should keep the stream open or close it after saving a document page.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default is {@code false} and Aspose.Words will close the stream you provided in the {@link com.aspose.words.PageSavingArgs#getPageStream()} / {@link com.aspose.words.PageSavingArgs#setPageStream(java.io.OutputStream)} property after writing a document page into it. Specify {@code true} to keep the stream open.
     * </p>
     * </p>
     *
     * @see com.aspose.words.PageSavingArgs#getPageStream()
     * @see com.aspose.words.PageSavingArgs#setPageStream(java.io.OutputStream)
     * @param value The corresponding {@code boolean} value.
     */
    public void setKeepPageStreamOpen(boolean value) { mKeepPageStreamOpen = value; }

    /**
     * Gets the file name where the document page will be saved to.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If not specified then page file name and path will be generated automatically using original file name.
     * </p>
     *
     * @return The file name where the document page will be saved to.
     */
    public String getPageFileName() { return mPageFileName; }
    /**
     * Sets the file name where the document page will be saved to.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If not specified then page file name and path will be generated automatically using original file name.
     * </p>
     *
     * @param value The file name where the document page will be saved to.
     */
    public void setPageFileName(String value) { mPageFileName = value; }

    /**
     * Current page index.
     *
     * @return The corresponding {@code int} value.
     */
    public int getPageIndex() { return mPageIndex; }

    /// <summary>
    /// Exists to make calling code autoportable.
    /// </summary>
    boolean hasUserStream() { return mPageStream != null; }

    private Stream mPageStream;
    private String mPageFileName;
    private int mPageIndex;
    private boolean mKeepPageStreamOpen;
}

