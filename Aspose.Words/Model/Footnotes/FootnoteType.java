// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 22/04/2011 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Specifies whether this is a footnote or an endnote.
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * <p>
 * Both footnotes and endnotes are represented by objects by the {@link com.aspose.words.FootnoteType#FOOTNOTE} class. Use {@link com.aspose.words.Footnote#getFootnoteType()} to distinguish between footnotes and endnotes.
 * </p>
 * </p>
 *
 * @see com.aspose.words.FootnoteType#FOOTNOTE
 */
public /*enum*/ final class FootnoteType
{
    private FootnoteType(){}
    
    /**
     * The object is a footnote.
     */
    public static final int FOOTNOTE = 0;
    /**
     * The object is an endnote.
     */
    public static final int ENDNOTE = 1;
    
    /// <summary>
    /// Returns JAVA_STYLE string representation of integer FootnoteType value.
    /// </summary>
    public static String getName(/*FootnoteType*/int footnoteType)
    {
    	switch (footnoteType)
    	{
    		case FOOTNOTE: return "FOOTNOTE";
    		case ENDNOTE: return "ENDNOTE";
    		default: return "Unknown FootnoteType value.";
    	}
    }
    
    /// <summary>
    /// Returns DotNetStyle string representation of integer FootnoteType value.
    /// </summary>
    public static String toString(/*FootnoteType*/int footnoteType)
    {
    	switch (footnoteType)
    	{
    		case FOOTNOTE: return "Footnote";
    		case ENDNOTE: return "Endnote";
    		default: return "Unknown FootnoteType value.";
    	}
    }
    
    /// <summary>
    /// Returns integer representation by FootnoteType name.
    /// </summary>
    public static /*FootnoteType*/int fromName(String footnoteTypeName)
    {
    	if ("FOOTNOTE".equals(footnoteTypeName)) return FOOTNOTE;
    	if ("ENDNOTE".equals(footnoteTypeName)) return ENDNOTE;
    	throw new IllegalArgumentException("Unknown FootnoteType name.");
    }
    
    /// <summary>
    /// Returns array of FootnoteType values.
    /// </summary>
    public static int[] getValues()
    {
    	return new int[]
    	{
    		FOOTNOTE,
    		ENDNOTE,
    	};
    }

    public static final int length = 2;
}

