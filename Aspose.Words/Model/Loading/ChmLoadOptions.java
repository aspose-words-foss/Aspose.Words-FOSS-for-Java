// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 20/09/2021 by Artem Shabarshin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Allows to specify additional options when loading CHM document into a {@link com.aspose.words.Document} object.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/specify-load-options/">
 * Specify Load Options
 * </a>
 *  documentation article.
 * </p>
 */
public class ChmLoadOptions extends LoadOptions
{
    /**
     * Initializes a new instance of this class with default values.
     */
    public ChmLoadOptions()
    {
        // Empty constructor.
    }

    /// <summary>
    /// Initializes a new instance of this class with <see cref="LoadOptions"/> instance.
    /// </summary>
    ChmLoadOptions(LoadOptions loadOptions)
    {
    	super(loadOptions);
	
        // Empty constructor.
    }

    /// <summary>
    /// Copy constructor.
    /// </summary>
    ChmLoadOptions(ChmLoadOptions chmLoadOptions)
    {
    	super(chmLoadOptions);
	
        setOriginalFileName(chmLoadOptions.getOriginalFileName());
    }

    /*override*/ LoadOptions deepClone()
    {
        return new ChmLoadOptions(this);
    }

    HtmlReaderSettings getHtmlReaderSettings()
    {
        HtmlReaderSettings settings = new HtmlReaderSettings();
        settings.OriginalChmFileName = getOriginalFileName();

        // We keep unreferenced bookmarks created for HTML elements with "id" attributes, because these elements
        // may be referenced from other HTML files in this CHM document that will be loaded later.
        settings.KeepUnreferencedIdBookmarks = true;

        return settings;
    }

    /**
     * The name of the CHM file. Default value is {@code null}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * CHM documents may contain links that reference the same document by file name. Aspose.Words supports such links and normally uses {@link com.aspose.words.Document#getOriginalFileName()} to check whether the file referenced by a link is the file that is being loaded. If a document is loaded from a stream, its original file name should be specified explicitly via this property, since it cannot be determined automatically.
     * </p>
     * <p>
     * If a CHM document is loaded from a file and a non-null value for this property is specified, the value will take priority over the actual name of the file stored in {@link com.aspose.words.Document#getOriginalFileName()}.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getOriginalFileName() { return mOriginalFileName; };
    /**
     * The name of the CHM file. Default value is {@code null}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * CHM documents may contain links that reference the same document by file name. Aspose.Words supports such links and normally uses {@link com.aspose.words.Document#getOriginalFileName()} to check whether the file referenced by a link is the file that is being loaded. If a document is loaded from a stream, its original file name should be specified explicitly via this property, since it cannot be determined automatically.
     * </p>
     * <p>
     * If a CHM document is loaded from a file and a non-null value for this property is specified, the value will take priority over the actual name of the file stored in {@link com.aspose.words.Document#getOriginalFileName()}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setOriginalFileName(String value) { mOriginalFileName = value; };

    private String mOriginalFileName;
}

