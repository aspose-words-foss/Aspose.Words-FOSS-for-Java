// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 30/10/2011 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.java.collections.StringSwitchMap;

/**
 * Implements the BARCODE field.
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
 * Inserts a postal barcode in a machine-readable form of address used by the U.S. Postal Service.
 * </p>
 */
public class FieldBarcode extends Field implements IFieldCodeTokenInfoProvider
{
    private BarcodeParameters getBarcodeParameters()
    {
        BarcodeParameters parameters = new BarcodeParameters();
        parameters.setPostalAddress(getPostalAddress());
        parameters.isBookmark(isBookmark());
        parameters.setFacingIdentificationMark(getFacingIdentificationMark());
        parameters.isUSPostalAddress(isUSPostalAddress());
        return parameters;
    }

    /*override*/ NodeRange getFakeResult() throws Exception
    {
        return FieldBarcodeUtil.getFakeResult(getType(), fetchDocument(), getBarcodeParameters());
    }

    /**
     * Gets the postal address used for generating a barcode or the name of the bookmark that refers to it.
     *
     * @return The postal address used for generating a barcode or the name of the bookmark that refers to it.
     */
    public String getPostalAddress() { return getFieldCodeCache().getArgumentAsString(POSTAL_ADDRESS_ARGUMENT_INDEX); }
    /**
     * Sets the postal address used for generating a barcode or the name of the bookmark that refers to it.
     *
     * @param value The postal address used for generating a barcode or the name of the bookmark that refers to it.
     */
    public void setPostalAddress(String value) throws Exception { getFieldCodeCache().setArgument(POSTAL_ADDRESS_ARGUMENT_INDEX, value); }

    /**
     * Gets whether {@link com.aspose.words.FieldBarcode#getPostalAddress()} / {@link com.aspose.words.FieldBarcode#setPostalAddress(java.lang.String)} is the name of a bookmark.
     *
     * @return Whether {@link com.aspose.words.FieldBarcode#getPostalAddress()} / {@link com.aspose.words.FieldBarcode#setPostalAddress(java.lang.String)} is the name of a bookmark.
     */
    public boolean isBookmark() { return getFieldCodeCache().hasSwitch(IS_BOOKMARK_SWITCH); }
    /**
     * Sets whether {@link com.aspose.words.FieldBarcode#getPostalAddress()} / {@link com.aspose.words.FieldBarcode#setPostalAddress(java.lang.String)} is the name of a bookmark.
     *
     * @param value Whether {@link com.aspose.words.FieldBarcode#getPostalAddress()} / {@link com.aspose.words.FieldBarcode#setPostalAddress(java.lang.String)} is the name of a bookmark.
     */
    public void isBookmark(boolean value) throws Exception { getFieldCodeCache().setSwitch(IS_BOOKMARK_SWITCH, value); }

    /**
     * Gets the type of a Facing Identification Mark (FIM) to insert.
     *
     * @return The type of a Facing Identification Mark (FIM) to insert.
     */
    public String getFacingIdentificationMark() { return getFieldCodeCache().getSwitchArgumentAsString(FACING_IDENTIFICATION_MARK_SWITCH); }
    /**
     * Sets the type of a Facing Identification Mark (FIM) to insert.
     *
     * @param value The type of a Facing Identification Mark (FIM) to insert.
     */
    public void setFacingIdentificationMark(String value) throws Exception { getFieldCodeCache().setSwitch(FACING_IDENTIFICATION_MARK_SWITCH, value); }

    /**
     * Gets whether {@link com.aspose.words.FieldBarcode#getPostalAddress()} / {@link com.aspose.words.FieldBarcode#setPostalAddress(java.lang.String)} is a U.S. postal address.
     *
     * @return Whether {@link com.aspose.words.FieldBarcode#getPostalAddress()} / {@link com.aspose.words.FieldBarcode#setPostalAddress(java.lang.String)} is a U.S.
     */
    public boolean isUSPostalAddress() { return getFieldCodeCache().hasSwitch(IS_US_POSTAL_ADDRESS_SWITCH); }
    /**
     * Sets whether {@link com.aspose.words.FieldBarcode#getPostalAddress()} / {@link com.aspose.words.FieldBarcode#setPostalAddress(java.lang.String)} is a U.S. postal address.
     *
     * @param value Whether {@link com.aspose.words.FieldBarcode#getPostalAddress()} / {@link com.aspose.words.FieldBarcode#setPostalAddress(java.lang.String)} is a U.S.
     */
    public void isUSPostalAddress(boolean value) throws Exception { getFieldCodeCache().setSwitch(IS_US_POSTAL_ADDRESS_SWITCH, value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*FieldSwitchType*/int /*IFieldCodeTokenInfoProvider.*/getSwitchType(String switchName)
    {
        switch (gStringSwitchMap.of(switchName))
        {
            case /*IS_BOOKMARK_SWITCH*/0:
            case /*IS_US_POSTAL_ADDRESS_SWITCH*/1:
                return FieldSwitchType.FLAG;
            case /*FACING_IDENTIFICATION_MARK_SWITCH*/2:
                return FieldSwitchType.HAS_ARGUMENT;
            default:
                return FieldSwitchType.UNKNOWN;
        }
    }

    private static final int POSTAL_ADDRESS_ARGUMENT_INDEX = 0;

    private static final String IS_BOOKMARK_SWITCH = "\\b";
    private static final String FACING_IDENTIFICATION_MARK_SWITCH = "\\f";
    private static final String IS_US_POSTAL_ADDRESS_SWITCH = "\\u";

	//JAVA-added for string switch emulation
	private static final StringSwitchMap gStringSwitchMap = new StringSwitchMap
	(
		"\\b",
		"\\u",
		"\\f"
	);

}

