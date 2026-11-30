// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 23/07/2018 by Alexander Sevidov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Allows to specify additional options when loading {@link com.aspose.words.LoadFormat#RTF} document into a {@link com.aspose.words.Document} object.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/specify-load-options/">
 * Specify Load Options
 * </a>
 *  documentation article.
 * </p>
 */
public class RtfLoadOptions extends LoadOptions
{
    /**
     * Initializes a new instance of this class with default values.
     */
    public RtfLoadOptions()
    {
    }

    /// <summary>
    /// Initializes a new instance of this class with <see cref="LoadOptions"/> instance.
    /// </summary>
    RtfLoadOptions(LoadOptions loadOptions)
    {
    	super(loadOptions);
	
    }

    /*override*/ LoadOptions deepClone()
    {
        return new RtfLoadOptions(this);
    }

    /**
     * <p>
     *  When set to {@code true}, will try to detect UTF8 characters, they will be preserved during import.
     * </p>
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getRecognizeUtf8Text() { return mRecognizeUtf8Text; }
    /**
     * <p>
     *  When set to {@code true}, will try to detect UTF8 characters, they will be preserved during import.
     * </p>
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setRecognizeUtf8Text(boolean value) { mRecognizeUtf8Text = value; }

    private boolean mRecognizeUtf8Text;
}

