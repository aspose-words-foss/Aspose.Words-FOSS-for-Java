// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 27/01/2016 by Denis Darkin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.IO.Stream;
import com.aspose.SystemPal;


/**
 * Allows to extract plain-text representation of the document's content.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-text-document/">
 * Working with Text Document
 * </a>
 *  documentation article.
 * </p>
 */
public class PlainTextDocument
{
    /**
     * Creates a plain text document from a file. Automatically detects the file format.
     *
     * @throws com.aspose.words.UnsupportedFileFormatException The document format is not recognized or not supported.
     * @throws com.aspose.words.FileCorruptedException The document appears to be corrupted and cannot be loaded.
     * @throws java.lang.RuntimeException There is a problem with the document and it should be reported to Aspose.Words developers.
     * @throws java.io.IOException There is an input/output exception.
     * @throws com.aspose.words.IncorrectPasswordException The document is encrypted and requires a password to open, but you supplied an incorrect password.
     * @throws java.lang.IllegalArgumentException The name of the file cannot be null or empty string.
     * @param fileName Name of the file to extract the text from.
     */
    public PlainTextDocument(String fileName) throws Exception
    {
        LoadOptions options = new LoadOptions(LoadFormat.AUTO, "", "");
        options.setLoadMode(LoadMode.RAW_TEXT);

        Stream stream = SystemPal.openStreamFromHref(fileName);
        try /*JAVA: was using*/
    	{
            populateData(new Document(stream, options, true));
    	}
        finally { if (stream != null) stream.close(); }
    }

    /**
     * Creates a plain text document from a file. Allows to specify additional options such as an encryption password.
     *
     * @throws com.aspose.words.UnsupportedFileFormatException The document format is not recognized or not supported.
     * @throws com.aspose.words.FileCorruptedException The document appears to be corrupted and cannot be loaded.
     * @throws java.lang.RuntimeException There is a problem with the document and it should be reported to Aspose.Words developers.
     * @throws java.io.IOException There is an input/output exception.
     * @throws com.aspose.words.IncorrectPasswordException The document is encrypted and requires a password to open, but you supplied an incorrect password.
     * @throws java.lang.IllegalArgumentException The name of the file cannot be null or empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * </p>
     * @param fileName Name of the file to extract the text from.
     * @param loadOptions Additional options to use when loading a document. Can be {@code null}.
     */
    public PlainTextDocument(String fileName, LoadOptions loadOptions) throws Exception
    {
        LoadOptions options = (loadOptions == null)
            ? new LoadOptions()
            : loadOptions.deepClone();
        options.setLoadMode(LoadMode.RAW_TEXT);

        Stream stream = SystemPal.openStreamFromHref(fileName);
        try /*JAVA: was using*/
    	{
            populateData(new Document(stream, options, true));
    	}
        finally { if (stream != null) stream.close(); }
    }

    /// <summary>
    /// Creates a plain text document from a stream. Automatically detects the file format.
    /// </summary>
    /// <include file='..\Docs\Text.xml' path='Topics/Topic[@name="Document.OpenStreamCommon"]/*'/>
    /// <param name="stream">The stream where to extract the text from.</param>
    /// <include file='..\Docs\Text.xml' path='Topics/Topic[@name="Document.LoadStreamExceptions"]/*'/>
    /// 
    /// <javaName>PlainTextDocument(java.io.InputStream stream)</javaName>
    // JAVA: the first public api change map will be used: Stream -> java.io.InputStream
    // WORDSJAVA-25686 Loading from InputStream always load into memory first 
    //JAVA: ctor is internalized
	PlainTextDocument( Stream stream) throws Exception
    {
        LoadOptions options = new LoadOptions(LoadFormat.AUTO, "", "");
        options.setLoadMode(LoadMode.RAW_TEXT);
        populateData(new Document(stream, options, true));
    }

	//JAVA-added public wrapper for internalized ctor
	/**
	 * Creates a plain text document from a stream. Automatically detects the file format.
	 *
	 * @throws com.aspose.words.UnsupportedFileFormatException The document format is not recognized or not supported.
	 * @throws com.aspose.words.FileCorruptedException The document appears to be corrupted and cannot be loaded.
	 * @throws java.lang.RuntimeException There is a problem with the document and it should be reported to Aspose.Words developers.
	 * @throws java.io.IOException There is an input/output exception.
	 * @throws com.aspose.words.IncorrectPasswordException The document is encrypted and requires a password to open, but you supplied an incorrect password.
	 * @throws com.aspose.words.net.System.ArgumentNullException The stream cannot be null.
	 * @throws com.aspose.words.net.System.NotSupportedException The stream does not support reading or seeking.
	 * @throws com.aspose.words.net.System.ObjectDisposedException The stream is a disposed object.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 *  The document must be stored at the beginning of the stream.
	 * </p>
	 * </p>
	 * @param stream The stream where to extract the text from.
	 */
	public PlainTextDocument( java.io.InputStream stream) throws Exception
	{
		this(Stream.fromJavaInputStream(stream));
	}

    /// <summary>
    /// Creates a plain text document from a stream. Allows to specify additional options such as an encryption password.
    /// </summary>
    /// <include file='..\Docs\Text.xml' path='Topics/Topic[@name="Document.OpenStreamCommon"]/*'/>
    /// <param name="stream">The stream where to extract the text from.</param>
    /// <param name="loadOptions">Additional options to use when loading a document. Can be <c>null</c>.</param>
    /// <include file='..\Docs\Text.xml' path='Topics/Topic[@name="Document.LoadStreamExceptions"]/*'/>
    /// 
    /// <javaName>PlainTextDocument(java.io.InputStream stream, com.aspose.words.LoadOptions loadOptions)</javaName>
    // JAVA: the first public api change map will be used: Stream -> java.io.InputStream
    // WORDSJAVA-25686 Loading from InputStream always load into memory first 
    //JAVA: ctor is internalized
	PlainTextDocument( Stream stream, LoadOptions loadOptions) throws Exception
    {
        LoadOptions options = (loadOptions == null)
            ? new LoadOptions()
            : loadOptions.deepClone();
        options.setLoadMode(LoadMode.RAW_TEXT);
        populateData(new Document(stream, options, true));
    }

	//JAVA-added public wrapper for internalized ctor
	/**
	 * Creates a plain text document from a stream. Allows to specify additional options such as an encryption password.
	 *
	 * @throws com.aspose.words.UnsupportedFileFormatException The document format is not recognized or not supported.
	 * @throws com.aspose.words.FileCorruptedException The document appears to be corrupted and cannot be loaded.
	 * @throws java.lang.RuntimeException There is a problem with the document and it should be reported to Aspose.Words developers.
	 * @throws java.io.IOException There is an input/output exception.
	 * @throws com.aspose.words.IncorrectPasswordException The document is encrypted and requires a password to open, but you supplied an incorrect password.
	 * @throws com.aspose.words.net.System.ArgumentNullException The stream cannot be null.
	 * @throws com.aspose.words.net.System.NotSupportedException The stream does not support reading or seeking.
	 * @throws com.aspose.words.net.System.ObjectDisposedException The stream is a disposed object.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 *  The document must be stored at the beginning of the stream.
	 * </p>
	 * </p>
	 * @param stream The stream where to extract the text from.
	 * @param loadOptions Additional options to use when loading a document. Can be {@code null}.
	 */
	public PlainTextDocument( java.io.InputStream stream,LoadOptions loadOptions) throws Exception
	{
		this(Stream.fromJavaInputStream(stream), loadOptions);
	}

    private void populateData(Document container)
    {
        mText = container.getText();
        mBuiltInDocumentProperties = container.getBuiltInDocumentProperties();
        mCustomProperties = container.getCustomDocumentProperties();
    }

    /**
     * Gets textual content of the document concatenated as a string.
     *
     * @return Textual content of the document concatenated as a string.
     */
    public String getText() { return mText; }

    /**
     * Gets {@link com.aspose.words.PlainTextDocument#getBuiltInDocumentProperties()} of the document.
     *
     * @return {@link com.aspose.words.PlainTextDocument#getBuiltInDocumentProperties()} of the document.
     */
    public BuiltInDocumentProperties getBuiltInDocumentProperties() { return mBuiltInDocumentProperties; }

    /**
     * Gets {@link com.aspose.words.PlainTextDocument#getCustomDocumentProperties()} of the document.
     *
     * @return {@link com.aspose.words.PlainTextDocument#getCustomDocumentProperties()} of the document.
     */
    public CustomDocumentProperties getCustomDocumentProperties() { return mCustomProperties; }

    private String mText;
    private BuiltInDocumentProperties mBuiltInDocumentProperties;
    private CustomDocumentProperties mCustomProperties;
}

