// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 05/05/2006 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;

/**
 * Specifies all of the mail merge information for a document.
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
 * You can use this object to specify a mail merge data source for a document and this information (along with the available data fields) will appear in Microsoft Word when the user opens this document. Or you can use this object to query mail merge settings that the user has specified in Microsoft Word for this document.
 * </p>
 * <p>
 * You do not normally need to create objects of this class directly because Mail merge settings of a document are always available via the {@link com.aspose.words.Document#getMailMergeSettings()} / {@link com.aspose.words.Document#setMailMergeSettings(com.aspose.words.MailMergeSettings)} property.
 * </p>
 * <p>
 * To detect whether this document is a mail merge main document, check the value of the {@link com.aspose.words.MailMergeSettings#getMainDocumentType()} / {@link com.aspose.words.MailMergeSettings#setMainDocumentType(int)} property.
 * </p>
 * <p>
 * To remove mail merge settings and data source information from a document you can use the {@link com.aspose.words.MailMergeSettings#clear()} method. Aspose.Words will not write mail merge settings to a document if the {@link com.aspose.words.MailMergeSettings#getMainDocumentType()} / {@link com.aspose.words.MailMergeSettings#setMainDocumentType(int)} property is set to {@link com.aspose.words.MailMergeMainDocumentType#NOT_A_MERGE_DOCUMENT} or the {@link com.aspose.words.MailMergeSettings#getDataType()} / {@link com.aspose.words.MailMergeSettings#setDataType(int)} property is set to {@link com.aspose.words.MailMergeDataType#NONE}.
 * </p>
 * <p>
 * The best way to learn how to use the properties of this object is to create a document with a desired data source manually in Microsoft Word and then open that document using Aspose.Words and examine the properties of the {@link com.aspose.words.Document#getMailMergeSettings()} / {@link com.aspose.words.Document#setMailMergeSettings(com.aspose.words.MailMergeSettings)} and {@link com.aspose.words.MailMergeSettings#getOdso()} / {@link com.aspose.words.MailMergeSettings#setOdso(com.aspose.words.Odso)} objects. This is a good approach to take if you want to learn how to programmatically configure a data source, for example.
 * </p>
 * </p>
 */
public class MailMergeSettings implements Cloneable
{
    /// <summary>
    /// Returns true if the mail merge settings should not be written to the document when saving.
    /// </summary>
    boolean isEmpty()
    {
        return
            (getMainDocumentType() == MailMergeMainDocumentType.NOT_A_MERGE_DOCUMENT) ||
            (getDataType() == MailMergeDataType.NONE);
    }

    /**
     * Clears the mail merge settings in such a way that when the document is saved, no mail merge settings will be saved and it will become a normal document.
     */
    public void clear()
    {
        setMainDocumentType(MailMergeMainDocumentType.NOT_A_MERGE_DOCUMENT);
        setDataType(MailMergeDataType.NONE);
    }

    /**
     * Returns a deep clone of this object.
     */
    public MailMergeSettings deepClone()
    {
        MailMergeSettings rhs = (MailMergeSettings)memberwiseClone();
        rhs.mOdso = mOdso.deepClone();
        return rhs;
    }

    /**
     * Specifies the one-based index of the record from the data source which shall be displayed in Microsoft Word. The default value is 1.
     *
     * @return The corresponding {@code int} value.
     */
    public int getActiveRecord() { return mActiveRecord; }
    /**
     * Specifies the one-based index of the record from the data source which shall be displayed in Microsoft Word. The default value is 1.
     *
     * @param value The corresponding {@code int} value.
     */
    public void setActiveRecord(int value) { mActiveRecord = value; }

    /**
     * Specifies the column within the data source that contains e-mail addresses. The default value is an empty string.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getAddressFieldName() { return mAddressFieldName; }
    /**
     * Specifies the column within the data source that contains e-mail addresses. The default value is an empty string.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setAddressFieldName(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mAddressFieldName = value;
    }

    /**
     * Specifies the type of error reporting which shall be conducted by Microsoft Word when performing a mail merge. The default value is {@link com.aspose.words.MailMergeCheckErrors#DEFAULT}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.MailMergeCheckErrors} constants.
     */
    public /*MailMergeCheckErrors*/int getCheckErrors() { return mCheckErrors; }
    /**
     * Specifies the type of error reporting which shall be conducted by Microsoft Word when performing a mail merge. The default value is {@link com.aspose.words.MailMergeCheckErrors#DEFAULT}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.MailMergeCheckErrors} constants.
     */
    public void setCheckErrors(/*MailMergeCheckErrors*/int value) { mCheckErrors = value; }

    /**
     * Specifies the connection string used to connect to an external data source. The default value is an empty string.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getConnectString() { return mConnectString; }
    /**
     * Specifies the connection string used to connect to an external data source. The default value is an empty string.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setConnectString(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mConnectString = value;
    }

    /**
     * Specifies the path to the mail-merge data source. The default value is an empty string.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getDataSource() { return mDataSource; }
    /**
     * Specifies the path to the mail-merge data source. The default value is an empty string.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setDataSource(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mDataSource = value;
    }

    /**
     * Specifies the type of the mail-merge data source and the method of data access. The default value is {@link com.aspose.words.MailMergeDataType#DEFAULT}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.MailMergeDataType} constants.
     */
    public /*MailMergeDataType*/int getDataType() { return mDataType; }
    /**
     * Specifies the type of the mail-merge data source and the method of data access. The default value is {@link com.aspose.words.MailMergeDataType#DEFAULT}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.MailMergeDataType} constants.
     */
    public void setDataType(/*MailMergeDataType*/int value) { mDataType = value; }

    /**
     * Specifies how Microsoft Word will output the results of a mail merge. The default value is {@link com.aspose.words.MailMergeDestination#DEFAULT}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.MailMergeDestination} constants.
     */
    public /*MailMergeDestination*/int getDestination() { return mDestination; }
    /**
     * Specifies how Microsoft Word will output the results of a mail merge. The default value is {@link com.aspose.words.MailMergeDestination#DEFAULT}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.MailMergeDestination} constants.
     */
    public void setDestination(/*MailMergeDestination*/int value) { mDestination = value; }

    /**
     * Specifies how an application performing the mail merge shall handle blank lines in the merged documents resulting from the mail merge. The default value is {@code false}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getDoNotSupressBlankLines() { return mDoNotSupressBlankLines; }
    /**
     * Specifies how an application performing the mail merge shall handle blank lines in the merged documents resulting from the mail merge. The default value is {@code false}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setDoNotSupressBlankLines(boolean value) { mDoNotSupressBlankLines = value; }

    /**
     * Specifies the path to the mail-merge header source. The default value is an empty string.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getHeaderSource() { return mHeaderSource; }
    /**
     * Specifies the path to the mail-merge header source. The default value is an empty string.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setHeaderSource(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mHeaderSource = value;
    }

    /**
     * Not sure about this one. The Microsoft Word Automation Reference suggests that this specifies that the query is executed every time the document is opened in Microsoft Word. But the OOXML specification suggests that this specifies that the query contains a reference to an external query file which contains the actual query. The default value is {@code false}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getLinkToQuery() { return mLinkToQuery; }
    /**
     * Not sure about this one. The Microsoft Word Automation Reference suggests that this specifies that the query is executed every time the document is opened in Microsoft Word. But the OOXML specification suggests that this specifies that the query contains a reference to an external query file which contains the actual query. The default value is {@code false}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setLinkToQuery(boolean value) { mLinkToQuery = value; }

    /**
     * Specifies that the documents produced during a mail merge operation should be emailed as an attachment rather than the body of the actual e-mail. The default value is {@code false}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getMailAsAttachment() { return mMailAsAttachment; }
    /**
     * Specifies that the documents produced during a mail merge operation should be emailed as an attachment rather than the body of the actual e-mail. The default value is {@code false}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setMailAsAttachment(boolean value) { mMailAsAttachment = value; }

    /**
     * Specifies the text which shall appear in the subject line of the e-mails or faxes produced during mail merge. The default value is an empty string.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getMailSubject() { return mMailSubject; }
    /**
     * Specifies the text which shall appear in the subject line of the e-mails or faxes produced during mail merge. The default value is an empty string.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setMailSubject(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mMailSubject = value;
    }

    /**
     * Specifies the mail-merge main document type. The default value is {@link com.aspose.words.MailMergeMainDocumentType#DEFAULT}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The main document is the document that contains information that is the same for each version of the merged document.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.MailMergeMainDocumentType} constants.
     */
    public /*MailMergeMainDocumentType*/int getMainDocumentType() { return mMainDocumentType; }
    /**
     * Specifies the mail-merge main document type. The default value is {@link com.aspose.words.MailMergeMainDocumentType#DEFAULT}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The main document is the document that contains information that is the same for each version of the merged document.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.MailMergeMainDocumentType} constants.
     */
    public void setMainDocumentType(/*MailMergeMainDocumentType*/int value) { mMainDocumentType = value; }

    /**
     * Gets the object that specifies the Office Data Source Object (ODSO) settings.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This object is never {@code null}.
     * </p>
     * </p>
     *
     * @return The object that specifies the Office Data Source Object (ODSO) settings.
     */
    public Odso getOdso() { return mOdso; }
    /**
     * Sets the object that specifies the Office Data Source Object (ODSO) settings.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This object is never {@code null}.
     * </p>
     * </p>
     *
     * @param value The object that specifies the Office Data Source Object (ODSO) settings.
     */
    public void setOdso(Odso value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mOdso = value;
    }

    /**
     * Contains the Structured Query Language string that shall be run against the specified external data source to return the set of records which shall be imported into the document when the mail merge operation is performed. The default value is an empty string.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getQuery() { return mQuery; }
    /**
     * Contains the Structured Query Language string that shall be run against the specified external data source to return the set of records which shall be imported into the document when the mail merge operation is performed. The default value is an empty string.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setQuery(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mQuery = value;
    }

    /**
     * Specifies that Microsoft Word shall display the data from the specified external data source where merge fields have been inserted (e.g. preview merged data). The default value is {@code false}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getViewMergedData() { return mViewMergedData; }
    /**
     * Specifies that Microsoft Word shall display the data from the specified external data source where merge fields have been inserted (e.g. preview merged data). The default value is {@code false}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setViewMergedData(boolean value) { mViewMergedData = value; }

    /// <summary>
    /// A DOC only property, specifies the token to separate fields in the data file.
    /// The default value is <see cref="MailMergeLegacySeparator.Tab"/>.
    /// </summary>
    /*MailMergeLegacySeparator*/int getLegacyDataFieldSeparator() { return mLegacyDataFieldSeparator; }
    void setLegacyDataFieldSeparator(/*MailMergeLegacySeparator*/int value) { mLegacyDataFieldSeparator = value; }

    /// <summary>
    /// A DOC only property, specifies the token to separate records in the data file.
    /// The default value is <see cref="MailMergeLegacySeparator.Enter"/>.
    /// </summary>
    /*MailMergeLegacySeparator*/int getLegacyDataRowSeparator() { return mLegacyDataRowSeparator; }
    void setLegacyDataRowSeparator(/*MailMergeLegacySeparator*/int value) { mLegacyDataRowSeparator = value; }

    /// <summary>
    /// A DOC only property, specifies the token to separate fields in the header file.
    /// The default value is <see cref="MailMergeLegacySeparator.Tab"/>.
    /// </summary>
    /*MailMergeLegacySeparator*/int getLegacyHeaderFieldSeparator() { return mLegacyHeaderFieldSeparator; }
    void setLegacyHeaderFieldSeparator(/*MailMergeLegacySeparator*/int value) { mLegacyHeaderFieldSeparator = value; }

    /// <summary>
    /// A DOC only property, specifies the token to separate records in the header file.
    /// The default value is <see cref="MailMergeLegacySeparator.Enter"/>.
    /// </summary>
    /*MailMergeLegacySeparator*/int getLegacyHeaderRowSeparator() { return mLegacyHeaderRowSeparator; }
    void setLegacyHeaderRowSeparator(/*MailMergeLegacySeparator*/int value) { mLegacyHeaderRowSeparator = value; }


    private int mActiveRecord = 1;
    private String mAddressFieldName = "";
    private /*MailMergeCheckErrors*/int mCheckErrors = MailMergeCheckErrors.DEFAULT;
    private String mConnectString = "";
    private String mDataSource = "";
    private /*MailMergeDataType*/int mDataType = MailMergeDataType.DEFAULT;
    private /*MailMergeDestination*/int mDestination = MailMergeDestination.DEFAULT;
    private boolean mDoNotSupressBlankLines = false;
    private String mHeaderSource = "";
    private boolean mLinkToQuery = false;
    private boolean mMailAsAttachment = false;
    private String mMailSubject = "";
    private /*MailMergeMainDocumentType*/int mMainDocumentType = MailMergeMainDocumentType.DEFAULT;
    private Odso mOdso = new Odso();
    private String mQuery = "";
    private boolean mViewMergedData = false;
    // FIX 7853. LegacyDataFiledSeparator should be semicolon otherwise Word for Mac fails mail merge.
    private /*MailMergeLegacySeparator*/int mLegacyDataFieldSeparator = MailMergeLegacySeparator.SEMICOLON;
    private /*MailMergeLegacySeparator*/int mLegacyDataRowSeparator = MailMergeLegacySeparator.ENTER;
    private /*MailMergeLegacySeparator*/int mLegacyHeaderFieldSeparator = MailMergeLegacySeparator.TAB;
    private /*MailMergeLegacySeparator*/int mLegacyHeaderRowSeparator = MailMergeLegacySeparator.ENTER;

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

