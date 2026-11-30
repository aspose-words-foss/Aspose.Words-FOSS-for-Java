// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 02/05/2010 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;
import com.aspose.ms.System.IO.MemoryStream;
import com.aspose.ms.System.Xml.XmlTextReader;
import com.aspose.XmlUtilPal;
import com.aspose.ArrayUtil;


/**
 * Represents a Custom XML Data Storage Part (custom XML data within a package).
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
 * A DOCX or DOC document can contain one or more Custom XML Data Storage parts. Aspose.Words preserves and allows to create and extract Custom XML Data via the {@link com.aspose.words.Document#getCustomXmlParts()} / {@link com.aspose.words.Document#setCustomXmlParts(com.aspose.words.CustomXmlPartCollection)} collection.
 * </p>
 * </p>
 *
 * @see com.aspose.words.Document#getCustomXmlParts()
 * @see com.aspose.words.Document#setCustomXmlParts(com.aspose.words.CustomXmlPartCollection)
 * @see com.aspose.words.CustomXmlPartCollection
 */
public class CustomXmlPart implements Cloneable
{
    /**
     * Gets the string that identifies this custom XML part within an OOXML document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * ISO/IEC 29500 specifies that this value is a GUID, but old versions of Microsoft Word allowed any string here. Aspose.Words does the same for ECMA-376 format. But note, that Microsoft Word Online fails to open a document created with a non-GUID value. So, a GUID is preferred value for this property.
     * </p>
     * <p>
     * A valid value must be an identifier that is unique among all custom XML data parts in this document.
     * </p>
     * <p>
     * The default value is an empty string. The value cannot be {@code null}.
     * </p>
     * </p>
     *
     * @return The string that identifies this custom XML part within an OOXML document.
     */
    public String getId() { return mId; }
    /**
     * Sets the string that identifies this custom XML part within an OOXML document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * ISO/IEC 29500 specifies that this value is a GUID, but old versions of Microsoft Word allowed any string here. Aspose.Words does the same for ECMA-376 format. But note, that Microsoft Word Online fails to open a document created with a non-GUID value. So, a GUID is preferred value for this property.
     * </p>
     * <p>
     * A valid value must be an identifier that is unique among all custom XML data parts in this document.
     * </p>
     * <p>
     * The default value is an empty string. The value cannot be {@code null}.
     * </p>
     * </p>
     *
     * @param value The string that identifies this custom XML part within an OOXML document.
     */
    public void setId(String value)
    {
        ArgumentUtil.checkNotNull(value, "id");
        mId = value;
    }

    /**
     * Specifies the set of XML schemas that are associated with this custom XML part.
     *
     * @return The corresponding {@link com.aspose.words.CustomXmlSchemaCollection} value.
     */
    public CustomXmlSchemaCollection getSchemas() { return mSchemas; }

    /**
     * Gets the XML content of this Custom XML Data Storage Part.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is an empty byte array. The value cannot be {@code null}.
     * </p>
     * </p>
     *
     * @return The XML content of this Custom XML Data Storage Part.
     */
    
    public byte[] getData() { return mData; }
    
    /**
     * Sets the XML content of this Custom XML Data Storage Part.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is an empty byte array. The value cannot be {@code null}.
     * </p>
     * </p>
     *
     * @param value The XML content of this Custom XML Data Storage Part.
     */
    public void setData(byte[] value)
    {
        ArgumentUtil.checkNotNull(value, "data");
        mData = value;
    }

    /**
     * Makes a "deep enough" copy of the object. Does not duplicate the bytes of the {@link com.aspose.words.CustomXmlPart#getData()} / {@link com.aspose.words.CustomXmlPart#setData(byte[])} value.
     */
    public CustomXmlPart deepClone()
    {
        // Shallow copy some fields.
        CustomXmlPart lhs = (CustomXmlPart)memberwiseClone();

        // Deep copy others.
        lhs.mSchemas = mSchemas.deepClone();

        return lhs;
    }

    /**
     * Specifies a cyclic redundancy check (CRC) checksum of the {@link com.aspose.words.CustomXmlPart#getData()} / {@link com.aspose.words.CustomXmlPart#setData(byte[])} content.
     *
     * @return The corresponding {@code long} value.
     */
    public long getDataChecksum() { return (com.aspose.Crc32Xfer.getCrc(mData) & 0xFFFFFFFFL); }

    /// <summary>
    /// Returns "True", when error occurred, while validating custom xml data.
    /// </summary>
    boolean validateCustomXmlData() throws Exception
    {
        boolean isXmlValid = true;

        if (getData().length > 0)
        {
            MemoryStream ms = new MemoryStream(getData(), false);
            try /*JAVA: was using*/
            {
                try
                {                       
                    // Custom XML data properties can contain XML schemas that are associated with the custom XML data
                    // part, however decided to skip validating XML according to schemas for a while (see section 
                    // "7.5 Custom XML Data Properties" of the OOXML spec).
                    XmlTextReader reader = XmlUtilPal.createXmlTextReader(ms);
                    while (reader.read())
                    {
                        // Read all data.
                    }
                }
                catch(IllegalStateException e)
                {
                    isXmlValid = false;
                }
            }
            finally { if (ms != null) ms.close(); }
        }

        return isXmlValid;
    }

    private String mId = "";
    private CustomXmlSchemaCollection mSchemas = new CustomXmlSchemaCollection();
    private byte[] mData = ArrayUtil.EMPTY_BYTE_ARRAY;

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

