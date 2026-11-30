// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 03/10/2009 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.Language;
import com.aspose.ArgumentUtil;


/**
 * Specifies how a column in the external data source shall be mapped to the predefined merge fields within the document.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/mail-merge-and-reporting/">
 * Mail Merge and Reporting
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
 * Microsoft Word provides some predefined merge field names that it allows to insert into a document as MERGEFIELD or use in the ADDRESSBLOCK or GREETINGLINE fields. The information specified in {@link com.aspose.words.OdsoFieldMapData} allows to map one column in the external data source to a single predefined merge field.
 * </p>
 * </p>
 *
 * @see com.aspose.words.OdsoFieldMapDataCollection
 * @see com.aspose.words.Odso
 */
public class OdsoFieldMapData implements Cloneable
{
    /**
     * Returns a deep clone of this object.
     */
    public OdsoFieldMapData deepClone()
    {
        return (OdsoFieldMapData)memberwiseClone();
    }

    /**
     * Specifies the zero-based index of the column within an external data source which shall be mapped to the local name of a specific MERGEFIELD field. The default value is 0.
     *
     * @return The corresponding {@code int} value.
     */
    public int getColumn() { return mColumn; }
    /**
     * Specifies the zero-based index of the column within an external data source which shall be mapped to the local name of a specific MERGEFIELD field. The default value is 0.
     *
     * @param value The corresponding {@code int} value.
     */
    public void setColumn(int value)
    {
        if (!isColumnValid(value))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        mColumn = value;
    }

    void setColumnSafe(int value)
    {
        if (isColumnValid(value))
            mColumn = value;
    }

    private static boolean isColumnValid(int value)
    {
        return (value >= 0);
    }

    /// <summary>
    /// Specifies that the contents of the AddressBlock MERGEFIELD field shall be dynamically ordered based on the country 
    /// associated with the current record or if the country-invariant version of the address field shall be used in its place.
    /// The default value is <c>false</c>.
    /// </summary>
    boolean getDynamicAddress() { return mDynamicAddress; }
    void setDynamicAddress(boolean value) { mDynamicAddress = value; }

    /// <summary>
    /// Specifies the language ID for the language which was used to generate the merge field name.
    /// The default value is <see cref="Aspose.Language.EnglishUS"/>.
    /// </summary>
    /*Language*/int getLanguage() { return mLanguage; }
    void setLanguage(/*Language*/int value) { mLanguage = value; }

    /**
     * Specifies the predefined merge field name which shall be mapped to the column number specified by the {@link com.aspose.words.OdsoFieldMapData#getColumn()} / {@link com.aspose.words.OdsoFieldMapData#setColumn(int)} property within this field mapping. The default value is an empty string.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getMappedName() { return mMappedName; }
    /**
     * Specifies the predefined merge field name which shall be mapped to the column number specified by the {@link com.aspose.words.OdsoFieldMapData#getColumn()} / {@link com.aspose.words.OdsoFieldMapData#setColumn(int)} property within this field mapping. The default value is an empty string.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setMappedName(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mMappedName = value;
    }

    /**
     * Specifies the column name within an external data source for the column whose index is specified by the {@link com.aspose.words.OdsoFieldMapData#getColumn()} / {@link com.aspose.words.OdsoFieldMapData#setColumn(int)} property. The default value is an empty string.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getName() { return mName; }
    /**
     * Specifies the column name within an external data source for the column whose index is specified by the {@link com.aspose.words.OdsoFieldMapData#getColumn()} / {@link com.aspose.words.OdsoFieldMapData#setColumn(int)} property. The default value is an empty string.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setName(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mName = value;
    }

    /**
     * Specifies if a given mail merge field has been mapped to a column in the given external data source or not. The default value is {@link com.aspose.words.OdsoFieldMappingType#DEFAULT}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.OdsoFieldMappingType} constants.
     */
    
    public /*OdsoFieldMappingType*/int getType() { return mType; }
    
    /**
     * Specifies if a given mail merge field has been mapped to a column in the given external data source or not. The default value is {@link com.aspose.words.OdsoFieldMappingType#DEFAULT}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.OdsoFieldMappingType} constants.
     */
    public void setType(/*OdsoFieldMappingType*/int value) { mType = value; }

    private int mColumn = 0;
    private boolean mDynamicAddress = false;
    private /*Language*/int mLanguage = Language.ENGLISH_US;
    private String mMappedName = "";
    private String mName = "";
    private /*OdsoFieldMappingType*/int mType = OdsoFieldMappingType.DEFAULT;

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

