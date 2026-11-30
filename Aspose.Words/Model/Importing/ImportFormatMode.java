// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 22/04/2011 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Specifies how formatting is merged when importing content from another document.
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * <p>
 * When you copy nodes from one document to another, this option specifies how formatting is resolved when both documents have a style with the same name, but different formatting.
 * </p>
 * <p>
 * The formatting is resolved as follows:
 * </p>
 * <ol>
 * <li>
 * Built-in styles are matched using their locale independent style identifier. User defined styles are matched using case-sensitive style name.
 * </li>
 * <li>
 * If a matching style is not found in the destination document, the style (and all styles referenced by it) are copied into the destination document and the imported nodes are updated to reference the new style.
 * </li>
 * <li>
 * If a matching style already exists in the destination document, what happens depends on the {@code importFormatMode} parameter passed to {@link com.aspose.words.DocumentBase#importNode(com.aspose.words.Node, boolean, int)} as described below.
 * </li>
 * </ol>
 * <p>
 * When using the {@link com.aspose.words.ImportFormatMode#USE_DESTINATION_STYLES} option, if a matching style already exists in the destination document, the style is not copied and the imported nodes are updated to reference the existing style.
 * </p>
 * <p>
 * The drawback of using {@link com.aspose.words.ImportFormatMode#USE_DESTINATION_STYLES} is that the imported text might look different in the destination document comparing to the source document. For example, the "Heading 1" style in the source document uses Arial 16pt font and the "Heading 1" style in the destination document uses Times New Roman 14pt font. When importing text of "Heading 1" style with no other direct formatting, it will appear as Times New Roman 14pt font in the destination document.
 * </p>
 * <p>
 * {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} option allows to make sure the imported content looks the same in the destination document like it looks in the source document. If a matching style already exists in the destination document, the source style formatting is expanded into direct Node attributes and the style is changed to Normal. If the style does not exist in the destination document, then the source style is imported into the destination document and applied to the imported node. Note, that it is not always possible to preserve the source style even if it does not exist in the destination document. In this case formatting of such style will be expanded into direct Node attributes in favor of preserving original Node formatting.
 * </p>
 * <p>
 * The drawback of using {@link com.aspose.words.ImportFormatMode#KEEP_SOURCE_FORMATTING} is that if you perform several imports, you could end up with many styles in the destination document and that could make using consistent style formatting in Microsoft Word difficult for this document.
 * </p>
 * <p>
 * Using {@link com.aspose.words.ImportFormatMode#KEEP_DIFFERENT_STYLES} option allows to reuse destination styles if the formatting they provide is identical to the styles in the source document. If the style in destination document is different from the source then it is imported.
 * </p>
 * </p>
 *
 * @see com.aspose.words.DocumentBase#importNode(com.aspose.words.Node, boolean, int)
 */
public /*enum*/ final class ImportFormatMode
{
    private ImportFormatMode(){}
    
    /**
     * Use the destination document styles and copy new styles. This is the default option.
     */
    public static final int USE_DESTINATION_STYLES = 0;

    /**
     * Copy all required styles to the destination document, generate unique style names if needed.
     */
    public static final int KEEP_SOURCE_FORMATTING = 1;

    /**
     * Only copy styles that are different from those in the source document.
     */
    public static final int KEEP_DIFFERENT_STYLES = 2;
    
    /// <summary>
    /// Returns JAVA_STYLE string representation of integer ImportFormatMode value.
    /// </summary>
    public static String getName(/*ImportFormatMode*/int importFormatMode)
    {
    	switch (importFormatMode)
    	{
    		case USE_DESTINATION_STYLES: return "USE_DESTINATION_STYLES";
    		case KEEP_SOURCE_FORMATTING: return "KEEP_SOURCE_FORMATTING";
    		case KEEP_DIFFERENT_STYLES: return "KEEP_DIFFERENT_STYLES";
    		default: return "Unknown ImportFormatMode value.";
    	}
    }
    
    /// <summary>
    /// Returns DotNetStyle string representation of integer ImportFormatMode value.
    /// </summary>
    public static String toString(/*ImportFormatMode*/int importFormatMode)
    {
    	switch (importFormatMode)
    	{
    		case USE_DESTINATION_STYLES: return "UseDestinationStyles";
    		case KEEP_SOURCE_FORMATTING: return "KeepSourceFormatting";
    		case KEEP_DIFFERENT_STYLES: return "KeepDifferentStyles";
    		default: return "Unknown ImportFormatMode value.";
    	}
    }
    
    /// <summary>
    /// Returns integer representation by ImportFormatMode name.
    /// </summary>
    public static /*ImportFormatMode*/int fromName(String importFormatModeName)
    {
    	if ("USE_DESTINATION_STYLES".equals(importFormatModeName)) return USE_DESTINATION_STYLES;
    	if ("KEEP_SOURCE_FORMATTING".equals(importFormatModeName)) return KEEP_SOURCE_FORMATTING;
    	if ("KEEP_DIFFERENT_STYLES".equals(importFormatModeName)) return KEEP_DIFFERENT_STYLES;
    	throw new IllegalArgumentException("Unknown ImportFormatMode name.");
    }
    
    /// <summary>
    /// Returns array of ImportFormatMode values.
    /// </summary>
    public static int[] getValues()
    {
    	return new int[]
    	{
    		USE_DESTINATION_STYLES,
    		KEEP_SOURCE_FORMATTING,
    		KEEP_DIFFERENT_STYLES,
    	};
    }

    public static final int length = 3;
}

