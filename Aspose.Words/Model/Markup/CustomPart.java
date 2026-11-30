// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 03/05/2010 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;
import com.aspose.ArrayUtil;


/**
 * Represents a custom (arbitrary content) part, that is not defined by the ISO/IEC 29500 standard.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-content-control-sdt/">
 * Structured Document Tags or Content Control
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
 * This class represents an OOXML part that is a target of an "unknown relationship". All relationships not defined within ISO/IEC 29500 are considered "unknown relationships". Unknown relationships are permitted within an Office Open XML document provided that they conform to relationship markup guidelines.
 * </p>
 * <p>
 * Microsoft Word preserves custom parts during open/save cycles. Some additional info can be found here http://blogs.msdn.com/dmahugh/archive/2006/11/25/arbitrary-content-in-an-opc-package.aspx
 * </p>
 * <p>
 * Aspose.Words also roundtrips custom parts and in addition, allows to programmatically access such parts via the {@link com.aspose.words.CustomPart} and {@link com.aspose.words.CustomPartCollection} objects.
 * </p>
 * <p>
 * Do not confuse custom parts with Custom XML Data. Use {@link com.aspose.words.CustomXmlPart} if you need to access Custom XML Data.
 * </p>
 * </p>
 *
 * @see com.aspose.words.CustomPartCollection
 * @see com.aspose.words.Document#getPackageCustomParts()
 * @see com.aspose.words.Document#setPackageCustomParts(com.aspose.words.CustomPartCollection)
 */
public class CustomPart implements Cloneable
{
    /**
     * Gets this part's absolute name within the OOXML package or the target URL.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If the relationship target is internal, then this property is the absolute part name within the package. If the relationship target is external, then this property is the target URL.
     * </p>
     * <p>
     * The default value is an empty string. A valid value must be a non-empty string.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CustomPart#isExternal()
     * @see com.aspose.words.CustomPart#isExternal(boolean)
     * @return This part's absolute name within the OOXML package or the target URL.
     */
    public String getName() { return mName; }
    /**
     * Sets this part's absolute name within the OOXML package or the target URL.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If the relationship target is internal, then this property is the absolute part name within the package. If the relationship target is external, then this property is the target URL.
     * </p>
     * <p>
     * The default value is an empty string. A valid value must be a non-empty string.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CustomPart#isExternal()
     * @see com.aspose.words.CustomPart#isExternal(boolean)
     * @param value This part's absolute name within the OOXML package or the target URL.
     */
    public void setName(String value)
    {
        ArgumentUtil.checkNotNull(value, "name");
        mName = value;
    }

    /**
     * Gets the relationship type from the parent part to this custom part.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The relationship type for a custom part must be "unknown" e.g. a custom relationship type, not one of the relationship types defined within ISO/IEC 29500.
     * </p>
     * <p>
     * The default value is an empty string. A valid value must be a non-empty string.
     * </p>
     * </p>
     *
     * @return The relationship type from the parent part to this custom part.
     */
    public String getRelationshipType() { return mRelationshipType; }
    /**
     * Sets the relationship type from the parent part to this custom part.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The relationship type for a custom part must be "unknown" e.g. a custom relationship type, not one of the relationship types defined within ISO/IEC 29500.
     * </p>
     * <p>
     * The default value is an empty string. A valid value must be a non-empty string.
     * </p>
     * </p>
     *
     * @param value The relationship type from the parent part to this custom part.
     */
    public void setRelationshipType(String value)
    {
        ArgumentUtil.checkNotNull(value, "relationshipType");
        mRelationshipType = value;
    }

    /**
     * False if this custom part is stored inside the OOXML package. True if this custom part is an external target.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CustomPart#getName()
     * @see com.aspose.words.CustomPart#setName(java.lang.String)
     * @return The corresponding {@code boolean} value.
     */
    public boolean isExternal() { return mIsExternal; }
    /**
     * False if this custom part is stored inside the OOXML package. True if this custom part is an external target.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.CustomPart#getName()
     * @see com.aspose.words.CustomPart#setName(java.lang.String)
     * @param value The corresponding {@code boolean} value.
     */
    public void isExternal(boolean value) { mIsExternal = value; }

    /**
     * Specifies the content type of this custom part.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property is applicable only when {@link com.aspose.words.CustomPart#isExternal()} / {@link com.aspose.words.CustomPart#isExternal(boolean)} is {@code false}.
     * </p>
     * <p>
     * The default value is an empty string. A valid value must be a non-empty string.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getContentType() { return mContentType; }
    /**
     * Specifies the content type of this custom part.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property is applicable only when {@link com.aspose.words.CustomPart#isExternal()} / {@link com.aspose.words.CustomPart#isExternal(boolean)} is {@code false}.
     * </p>
     * <p>
     * The default value is an empty string. A valid value must be a non-empty string.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setContentType(String value)
    {
        ArgumentUtil.checkNotNull(value, "contentType");
        mContentType = value;
    }

    /**
     * Contains the data of this custom part.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property is applicable only when {@link com.aspose.words.CustomPart#isExternal()} / {@link com.aspose.words.CustomPart#isExternal(boolean)} is {@code false}.
     * </p>
     * <p>
     * The default value is an empty byte array. The value cannot be {@code null}.
     * </p>
     * </p>
     *
     * @return The corresponding {@link byte[]} value.
     */
    
    public byte[] getData() { return mData; }
    
    /**
     * Contains the data of this custom part.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property is applicable only when {@link com.aspose.words.CustomPart#isExternal()} / {@link com.aspose.words.CustomPart#isExternal(boolean)} is {@code false}.
     * </p>
     * <p>
     * The default value is an empty byte array. The value cannot be {@code null}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link byte[]} value.
     */
    public void setData(byte[] value)
    {
        ArgumentUtil.checkNotNull(value, "data");
        mData = value;
    }

    /**
     * Makes a "deep enough" copy of the object. Does not duplicate the bytes of the {@link com.aspose.words.CustomPart#getData()} / {@link com.aspose.words.CustomPart#setData(byte[])} value.
     */
    public CustomPart deepClone()
    {
        // Shallow copy is enough here.
        return (CustomPart)memberwiseClone();
    }

    // FIX 10389. Custom part can has relationship with another part as its child.
    String getParentPartName() { return mParentPartName; }
    void setParentPartName(String value) { mParentPartName = value; }

    /// <summary>
    /// Custom part original identifier from the package.
    /// WORDSNET-13706 Store the original identifier of the nested custom part and
    /// use it while document saving.
    /// </summary>
    String getOriginalId() { return mOriginalId; }
    void setOriginalId(String value) { mOriginalId = value; }

    private String mOriginalId;
    private String mName = "";
    private String mRelationshipType = "";
    private boolean mIsExternal;

    private String mContentType = "";
    private byte[] mData = ArrayUtil.EMPTY_BYTE_ARRAY;

    private String mParentPartName;

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

