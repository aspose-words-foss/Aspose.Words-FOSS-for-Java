// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 30/10/2011 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.java.collections.StringSwitchMap;

/**
 * Implements the TA field.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-fields/">
 * Working with Fields
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * Defines the text and page number for a table of authorities entry, which is used by a TOA field.
 * </p>
 */
public class FieldTA extends Field implements IFieldCodeTokenInfoProvider
{
    /**
     * Gets whether to apply bold formatting to the page number for the entry.
     *
     * @return Whether to apply bold formatting to the page number for the entry.
     */
    public boolean isBold() { return getFieldCodeCache().hasSwitch(IS_BOLD_SWITCH); }
    /**
     * Sets whether to apply bold formatting to the page number for the entry.
     *
     * @param value Whether to apply bold formatting to the page number for the entry.
     */
    public void isBold(boolean value) throws Exception { getFieldCodeCache().setSwitch(IS_BOLD_SWITCH, value); }

    /**
     * Gets the integral entry category, which is a number that corresponds to the order of categories.
     *
     * @return The integral entry category, which is a number that corresponds to the order of categories.
     */
    public String getEntryCategory() { return getFieldCodeCache().getSwitchArgumentAsString(ENTRY_CATEGORY_SWITCH); }
    /**
     * Sets the integral entry category, which is a number that corresponds to the order of categories.
     *
     * @param value The integral entry category, which is a number that corresponds to the order of categories.
     */
    public void setEntryCategory(String value) throws Exception { getFieldCodeCache().setSwitchAsInt32(ENTRY_CATEGORY_SWITCH, value); }

    /**
     * Gets whether to apply italic formatting to the page number for the entry.
     *
     * @return Whether to apply italic formatting to the page number for the entry.
     */
    public boolean isItalic() { return getFieldCodeCache().hasSwitch(IS_ITALIC_SWITCH); }
    /**
     * Sets whether to apply italic formatting to the page number for the entry.
     *
     * @param value Whether to apply italic formatting to the page number for the entry.
     */
    public void isItalic(boolean value) throws Exception { getFieldCodeCache().setSwitch(IS_ITALIC_SWITCH, value); }

    /**
     * Gets the long citation for the entry.
     *
     * @return The long citation for the entry.
     */
    public String getLongCitation() { return getFieldCodeCache().getSwitchArgumentAsString(LONG_CITATION_SWITCH); }
    /**
     * Sets the long citation for the entry.
     *
     * @param value The long citation for the entry.
     */
    public void setLongCitation(String value) throws Exception { getFieldCodeCache().setSwitch(LONG_CITATION_SWITCH, value); }

    /**
     * Gets the name of the bookmark that marks a range of pages that is inserted as the entry's page number.
     *
     * @return The name of the bookmark that marks a range of pages that is inserted as the entry's page number.
     */
    public String getPageRangeBookmarkName() { return getFieldCodeCache().getSwitchArgumentAsString(PAGE_RANGE_BOOKMARK_NAME_SWITCH); }
    /**
     * Sets the name of the bookmark that marks a range of pages that is inserted as the entry's page number.
     *
     * @param value The name of the bookmark that marks a range of pages that is inserted as the entry's page number.
     */
    public void setPageRangeBookmarkName(String value) throws Exception { getFieldCodeCache().setSwitch(PAGE_RANGE_BOOKMARK_NAME_SWITCH, value); }

    boolean hasPageRangeBookmarkNameSwitch() { return getFieldCodeCache().hasSwitch(PAGE_RANGE_BOOKMARK_NAME_SWITCH); }

    /**
     * Gets the short citation for the entry.
     *
     * @return The short citation for the entry.
     */
    public String getShortCitation() { return getFieldCodeCache().getSwitchArgumentAsString(SHORT_CITATION_SWITCH); }
    /**
     * Sets the short citation for the entry.
     *
     * @param value The short citation for the entry.
     */
    public void setShortCitation(String value) throws Exception { getFieldCodeCache().setSwitch(SHORT_CITATION_SWITCH, value); }

    NodeRange getLongCitationRange() { return getFieldCodeCache().getSwitchArgumentRange(LONG_CITATION_SWITCH); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*FieldSwitchType*/int /*IFieldCodeTokenInfoProvider.*/getSwitchType(String switchName)
    {
        switch (gStringSwitchMap.of(switchName))
        {
            case /*IS_BOLD_SWITCH*/0:
            case /*IS_ITALIC_SWITCH*/1:
            {
                return FieldSwitchType.FLAG;
            }
            case /*ENTRY_CATEGORY_SWITCH*/2:
            case /*LONG_CITATION_SWITCH*/3:
            case /*PAGE_RANGE_BOOKMARK_NAME_SWITCH*/4:
            case /*SHORT_CITATION_SWITCH*/5:
            {
                return FieldSwitchType.HAS_ARGUMENT;
            }
            default:
            {
                return FieldSwitchType.UNKNOWN;
            }
        }
    }

    private static final String IS_BOLD_SWITCH = "\\b";
    private static final String ENTRY_CATEGORY_SWITCH = "\\c";
    private static final String IS_ITALIC_SWITCH = "\\i";
    static final String LONG_CITATION_SWITCH = "\\l";
    private static final String PAGE_RANGE_BOOKMARK_NAME_SWITCH = "\\r";
    private static final String SHORT_CITATION_SWITCH = "\\s";

	//JAVA-added for string switch emulation
	private static final StringSwitchMap gStringSwitchMap = new StringSwitchMap
	(
		"\\b",
		"\\i",
		"\\c",
		"\\l",
		"\\r",
		"\\s"
	);

}

