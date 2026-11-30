// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 23/03/2022 by Vadim Saltykov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.awt.Color;


/**
 * Interface to define a common data for {@link com.aspose.words.StructuredDocumentTag} and {@link com.aspose.words.StructuredDocumentTagRangeStart}.
 */
public interface IStructuredDocumentTag
{
    /**
     * Removes just this SDT node itself, but keeps the content of it inside the document tree.
     */
    public void removeSelfOnly() throws Exception;

    /**
     * Returns a live collection of child nodes that match the specified types.
     */
    public NodeCollection getChildNodes(/*NodeType*/int nodeType, boolean isDeep);

    /**
     * Returns true if this instance is a ranged (multi-section) structured document tag.
     *
     * @return True if this instance is a ranged (multi-section) structured document tag.
     */
    public boolean isMultiSection();

    /**
     * Returns Node object that implements this interface.
     *
     * @return Node object that implements this interface.
     */
    public Node getNode();

    /**
     * <p>
     * Specifies a unique read-only persistent numerical Id for this <b>SDT</b>.
     * </p>
     *
     * @return The corresponding {@code int} value.
     */
    public int getId();

    /**
     * Specifies a tag associated with the current SDT node. Can not be null.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getTag();
    /**
     * Specifies a tag associated with the current SDT node. Can not be null.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setTag(String value);

    /**
     * Specifies the friendly name associated with this <b>SDT</b>. Can not be null.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getTitle();
    /**
     * Specifies the friendly name associated with this <b>SDT</b>. Can not be null.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setTitle(String value);

    /**
     * Gets the {@link com.aspose.words.BuildingBlock} containing placeholder text which should be displayed when this SDT run contents are empty, the associated mapped XML element is empty as specified via the {@link com.aspose.words.IStructuredDocumentTag#getXmlMapping()} element or the {@link com.aspose.words.IStructuredDocumentTag#isShowingPlaceholderText()} / {@link com.aspose.words.IStructuredDocumentTag#isShowingPlaceholderText(boolean)} element is true.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Can be null, meaning that the placeholder is not applicable for this Sdt.
     * </p>
     *
     * @return The {@link com.aspose.words.BuildingBlock} containing placeholder text which should be displayed when this SDT run contents are empty, the associated mapped XML element is empty as specified via the {@link com.aspose.words.IStructuredDocumentTag#getXmlMapping()} element or the {@link com.aspose.words.IStructuredDocumentTag#isShowingPlaceholderText()} / {@link com.aspose.words.IStructuredDocumentTag#isShowingPlaceholderText(boolean)} element is true.
     */
    public BuildingBlock getPlaceholder();

    /**
     * <p>
     * Gets or sets Name of the {@link com.aspose.words.BuildingBlock} containing placeholder text.
     * </p>
     *
     * @throws java.lang.IllegalStateException Throw if BuildingBlock with this name {@link com.aspose.words.BuildingBlock#getName()} / {@link com.aspose.words.BuildingBlock#setName(java.lang.String)} is not present in {@link com.aspose.words.Document#getGlossaryDocument()} / {@link com.aspose.words.Document#setGlossaryDocument(com.aspose.words.GlossaryDocument)}.
     * @return The corresponding {@link java.lang.String} value.
     */
    public 
    /**
     * <p>
     * Gets or sets Name of the {@link com.aspose.words.BuildingBlock} containing placeholder text.
     * </p>
     *
     * @throws java.lang.IllegalStateException Throw if BuildingBlock with this name {@link com.aspose.words.BuildingBlock#getName()} / {@link com.aspose.words.BuildingBlock#setName(java.lang.String)} is not present in {@link com.aspose.words.Document#getGlossaryDocument()} / {@link com.aspose.words.Document#setGlossaryDocument(com.aspose.words.GlossaryDocument)}.
     * @param value The corresponding {@link java.lang.String} value.
     */
    String getPlaceholderName() throws Exception; public void setPlaceholderName(String value) throws Exception;

    /**
     * Gets the appearance of the structured document tag.
     *
     * @return The appearance of the structured document tag. The returned value is one of {@link com.aspose.words.SdtAppearance} constants.
     */
    public /*SdtAppearance*/int getAppearance();
    /**
     * Sets the appearance of the structured document tag.
     *
     * @param value The appearance of the structured document tag. The value must be one of {@link com.aspose.words.SdtAppearance} constants.
     */
    public void setAppearance(/*SdtAppearance*/int value);

    /**
     * <p>
     * Specifies whether the content of this <b>SDT</b> shall be interpreted to contain placeholder text (as opposed to regular text contents within the SDT).
     * </p>
     * <p>
     * if set to true, this state shall be resumed (showing placeholder text) upon opening this document.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isShowingPlaceholderText();
    /**
     * <p>
     * Specifies whether the content of this <b>SDT</b> shall be interpreted to contain placeholder text (as opposed to regular text contents within the SDT).
     * </p>
     * <p>
     * if set to true, this state shall be resumed (showing placeholder text) upon opening this document.
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void isShowingPlaceholderText(boolean value);

    /**
     * Gets the level at which this <b>SDT</b> occurs in the document tree.
     *
     * @return The level at which this <b>SDT</b> occurs in the document tree. The returned value is one of {@link com.aspose.words.MarkupLevel} constants.
     */
    public /*MarkupLevel*/int getLevel();

    /**
     * Gets type of this <b>Structured document tag</b>.
     *
     * @return Type of this <b>Structured document tag</b>. The returned value is one of {@link com.aspose.words.SdtType} constants.
     */
    public /*SdtType*/int getSdtType();

    /**
     * When set to true, this property will prohibit a user from deleting this <b>SDT</b>.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getLockContentControl();
    /**
     * When set to true, this property will prohibit a user from deleting this <b>SDT</b>.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setLockContentControl(boolean value);

    /**
     * When set to true, this property will prohibit a user from editing the contents of this <b>SDT</b>.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getLockContents();
    /**
     * When set to true, this property will prohibit a user from editing the contents of this <b>SDT</b>.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setLockContents(boolean value);

    /**
     * Gets the color of the structured document tag.
     *
     * @return The color of the structured document tag.
     */
    public Color getColor();
    /**
     * Sets the color of the structured document tag.
     *
     * @param value The color of the structured document tag.
     */
    public void setColor(Color value);

    /**
     * Gets an object that represents the mapping of this structured document tag to XML data in a custom XML part of the current document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * You can use the {@link com.aspose.words.XmlMapping#setMapping(com.aspose.words.CustomXmlPart, java.lang.String, java.lang.String)} method of this object to map a structured document tag to XML data.
     * </p>
     *
     * @return An object that represents the mapping of this structured document tag to XML data in a custom XML part of the current document.
     */
    public XmlMapping getXmlMapping();

    /**
     * Gets a string that represents the XML contained within the node in the {@link com.aspose.words.SaveFormat#FLAT_OPC} format.
     *
     * @return A string that represents the XML contained within the node in the {@link com.aspose.words.SaveFormat#FLAT_OPC} format.
     */
    public 
    String getWordOpenXML() throws Exception;
}

