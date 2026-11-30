// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 05/10/2009 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********



/**
 * Represents information about a single record within an external data source that is to be excluded from the mail merge.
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
 * If a record shall be merged into a merged document, then no information is needed about that record. However, if a given record shall not be merged into a merged document, then the value of the unique key for that record shall be stored in the {@link com.aspose.words.OdsoRecipientData#getUniqueTag()} / {@link com.aspose.words.OdsoRecipientData#setUniqueTag(byte[])} property of this object to indicate this exclusion.
 * </p>
 * </p>
 */
public class OdsoRecipientData implements Cloneable
{
    /**
     * Returns a deep clone of this object.
     */
    public OdsoRecipientData deepClone()
    {
        return (OdsoRecipientData)memberwiseClone();    
    }

    /**
     * Specifies whether the record from the data source shall be imported into a document when the mail merge is performed. The default value is {@code true}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getActive() { return mActive;  }
    /**
     * Specifies whether the record from the data source shall be imported into a document when the mail merge is performed. The default value is {@code true}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setActive(boolean value) { mActive = value; }

    /**
     * Specifies the column within the data source that contains unique data for the current record. The default value is 0.
     *
     * @return The corresponding {@code int} value.
     */
    public int getColumn() { return mColumn; }
    /**
     * Specifies the column within the data source that contains unique data for the current record. The default value is 0.
     *
     * @param value The corresponding {@code int} value.
     */
    public void setColumn(int value) { mColumn = value; }

    /**
     * Specifies the contents of a given record in the column containing unique data. The default value is {@code null}.
     *
     * @return The corresponding {@link byte[]} value.
     */
    
    public byte[] getUniqueTag() { return mUniqueTag; }
    
    /**
     * Specifies the contents of a given record in the column containing unique data. The default value is {@code null}.
     *
     * @param value The corresponding {@link byte[]} value.
     */
    public void setUniqueTag(byte[] value) { mUniqueTag = value; }

    /**
     * Represents the hash code for this record. Sometimes Microsoft Word uses {@link com.aspose.words.OdsoRecipientData#getHash()} / {@link com.aspose.words.OdsoRecipientData#setHash(int)} of a whole record instead of a {@link com.aspose.words.OdsoRecipientData#getUniqueTag()} / {@link com.aspose.words.OdsoRecipientData#setUniqueTag(byte[])} value. The default value is 0.
     *
     * @return The corresponding {@code int} value.
     */
    public int getHash() { return mHash; }
    /**
     * Represents the hash code for this record. Sometimes Microsoft Word uses {@link com.aspose.words.OdsoRecipientData#getHash()} / {@link com.aspose.words.OdsoRecipientData#setHash(int)} of a whole record instead of a {@link com.aspose.words.OdsoRecipientData#getUniqueTag()} / {@link com.aspose.words.OdsoRecipientData#setUniqueTag(byte[])} value. The default value is 0.
     *
     * @param value The corresponding {@code int} value.
     */
    public void setHash(int value) { mHash = value; }

    private boolean mActive = true;
    private int mColumn = 0;
    private byte[] mUniqueTag = null;
    private int mHash;

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

