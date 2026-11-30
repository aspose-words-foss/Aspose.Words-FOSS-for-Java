// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 02/10/2009 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;

/**
 * Specifies the Office Data Source Object (ODSO) settings for a mail merge data source.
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
 * ODSO seems to be the "new" way the newer Microsoft Word versions prefer to use when specifying certain types of data sources for a mail merge document. ODSO probably first appeared in Microsoft Word 2000.
 * </p>
 * <p>
 * The use of ODSO is poorly documented and the best way to learn how to use the properties of this object is to create a document with a desired data source manually in Microsoft Word and then open that document using Aspose.Words and examine the properties of the {@link com.aspose.words.Document#getMailMergeSettings()} / {@link com.aspose.words.Document#setMailMergeSettings(com.aspose.words.MailMergeSettings)} and {@link com.aspose.words.MailMergeSettings#getOdso()} / {@link com.aspose.words.MailMergeSettings#setOdso(com.aspose.words.Odso)} objects. This is a good approach to take if you want to learn how to programmatically configure a data source, for example.
 * </p>
 * <p>
 * You do not normally need to create objects of this class directly because ODSO settings are always available via the {@link com.aspose.words.MailMergeSettings#getOdso()} / {@link com.aspose.words.MailMergeSettings#setOdso(com.aspose.words.Odso)} property.
 * </p>
 * </p>
 *
 * @see com.aspose.words.MailMergeSettings#getOdso()
 * @see com.aspose.words.MailMergeSettings#setOdso(com.aspose.words.Odso)
 */
public class Odso implements Cloneable
{
    /**
     * Returns a deep clone of this object.
     */
    public Odso deepClone()
    {
        Odso rhs = (Odso)memberwiseClone();

        rhs.mFieldMapDatas = new OdsoFieldMapDataCollection();
        for (OdsoFieldMapData fieldMapData : mFieldMapDatas)
            rhs.mFieldMapDatas.add(fieldMapData.deepClone());

        rhs.mRecipientDatas = new OdsoRecipientDataCollection();
        for (OdsoRecipientData odsoRecipientData : mRecipientDatas)
            rhs.mRecipientDatas.add(odsoRecipientData.deepClone());

        return rhs;
    }

    /**
     * Specifies the character which shall be interpreted as the column delimiter used to separate columns within external data sources. The default value is 0 which means there is no column delimiter defined.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * RK I have never seen this in use.
     * </p>
     * </p>
     *
     * @return The corresponding {@code char} value.
     */
    public char getColumnDelimiter() { return mColumnDelimiter; }
    /**
     * Specifies the character which shall be interpreted as the column delimiter used to separate columns within external data sources. The default value is 0 which means there is no column delimiter defined.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * RK I have never seen this in use.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code char} value.
     */
    public void setColumnDelimiter(char value) { mColumnDelimiter = value; }

    /**
     * Specifies that a hosting application shall treat the first row of data in the specified external data source as a header row containing the names of each column in the data source. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * RK I have never seen this in use.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getFirstRowContainsColumnNames() { return mFirstRowContainsColumnNames; }
    /**
     * Specifies that a hosting application shall treat the first row of data in the specified external data source as a header row containing the names of each column in the data source. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * RK I have never seen this in use.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setFirstRowContainsColumnNames(boolean value) { mFirstRowContainsColumnNames = value; }

    /**
     * Specifies the location of the external data source to be connected to a document to perform the mail merge. The default value is an empty string.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getDataSource() { return mDataSource; }
    /**
     * Specifies the location of the external data source to be connected to a document to perform the mail merge. The default value is an empty string.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setDataSource(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mDataSource = value;
    }

    /**
     * Specifies the particular set of data that a source shall be connected to within an external data source. The default value is an empty string.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getTableName() { return mTableName; }
    /**
     * Specifies the particular set of data that a source shall be connected to within an external data source. The default value is an empty string.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setTableName(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mTableName = value;
    }

    /**
     * Specifies the type of the external data source to be connected to as part of the ODSO connection information for this mail merge. The default value is {@link com.aspose.words.OdsoDataSourceType#DEFAULT}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This setting is purely a suggestion of the data source type that is being used for this mail merge.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.OdsoDataSourceType} constants.
     */
    public /*OdsoDataSourceType*/int getDataSourceType() { return mDataSourceType; }
    /**
     * Specifies the type of the external data source to be connected to as part of the ODSO connection information for this mail merge. The default value is {@link com.aspose.words.OdsoDataSourceType#DEFAULT}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This setting is purely a suggestion of the data source type that is being used for this mail merge.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.OdsoDataSourceType} constants.
     */
    public void setDataSourceType(/*OdsoDataSourceType*/int value) { mDataSourceType = value; }

    /**
     * Specifies the Universal Data Link (UDL) connection string used to connect to an external data source. The default value is an empty string.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getUdlConnectString() { return mUdlConnectString; }
    /**
     * Specifies the Universal Data Link (UDL) connection string used to connect to an external data source. The default value is an empty string.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setUdlConnectString(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mUdlConnectString = value;
    }

    /**
     * Gets a collection of objects that specify how columns from the external data source are mapped to the predefined merge field names in the document. This object is never {@code null}.
     *
     * @return A collection of objects that specify how columns from the external data source are mapped to the predefined merge field names in the document.
     */
    public OdsoFieldMapDataCollection getFieldMapDatas() { return mFieldMapDatas; }
    /**
     * Sets a collection of objects that specify how columns from the external data source are mapped to the predefined merge field names in the document. This object is never {@code null}.
     *
     * @param value A collection of objects that specify how columns from the external data source are mapped to the predefined merge field names in the document.
     */
    public void setFieldMapDatas(OdsoFieldMapDataCollection value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mFieldMapDatas = value;
    }

    /**
     * Gets a collection of objects that specify inclusion/exclusion of individual records in the mail merge. This object is never {@code null}.
     *
     * @return A collection of objects that specify inclusion/exclusion of individual records in the mail merge.
     */
    public OdsoRecipientDataCollection getRecipientDatas() { return mRecipientDatas; }
    /**
     * Sets a collection of objects that specify inclusion/exclusion of individual records in the mail merge. This object is never {@code null}.
     *
     * @param value A collection of objects that specify inclusion/exclusion of individual records in the mail merge.
     */
    public void setRecipientDatas(OdsoRecipientDataCollection value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mRecipientDatas = value;
    }

    private char mColumnDelimiter;
    private boolean mFirstRowContainsColumnNames = false;
    private String mDataSource = "";
    private String mTableName = "";
    private /*OdsoDataSourceType*/int mDataSourceType = OdsoDataSourceType.DEFAULT;
    private String mUdlConnectString = "";
    private OdsoFieldMapDataCollection mFieldMapDatas = new OdsoFieldMapDataCollection();
    private OdsoRecipientDataCollection mRecipientDatas = new OdsoRecipientDataCollection();

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

