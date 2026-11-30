// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 08/06/2023 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.ms;
import com.aspose.ms.System.msString;
import java.util.ArrayList;
import com.aspose.ms.System.Collections.msArrayList;
import com.aspose.ms.System.IO.MemoryStream;
import com.aspose.AnyXmlBuilder;
import com.aspose.ms.System.IO.StreamReader;
import com.aspose.NullableInt32;
import com.aspose.FormatterPal;
import com.aspose.ms.System.Globalization.msCultureInfo;
import com.aspose.SystemPal;


/**
 * Represents an individual source, such as a book, journal article, or interview.
 */
public final class Source implements Cloneable
{
    /**
     * Initialize a new instance of the {@link com.aspose.words.Source} class.
     *
     * @param tag The identifying tag name.
     * @param sourceType The source type. The value must be one of {@link com.aspose.words.SourceType} constants.
     */
    public Source(String tag, /*SourceType*/int sourceType)
    {
    	this();
	
        setTag(tag);
        setSourceType(sourceType);
        mVersions = BibliographyVersion.calculate(this);
    }

    Source(String xml)
    {
    	this();
	
        mXml = xml;
        SourceReader.read(this, xml);
        mVersions = BibliographyVersion.calculate(this);
    }

    private Source()
    {
        hasNormalizedLcid(false);
        setContributors(new ContributorCollection());
    }

    /// <summary>
    /// Returns XML representation of a source with normalized lcid.
    /// </summary>
    String getNormalizedXml() throws Exception
    {
        if (!hasNormalizedLcid())
            return getXml();

        if (msString.equals(Integer.toString(getNormalizedLcid()), getLcid()))
            return getXml();

        return getXml().replace(
            msString.format("<b:LCID>{0}</b:LCID>", getLcid()),
            msString.format("<b:LCID>{0}</b:LCID>", getNormalizedLcid()));
    }

    /// <summary>
    /// Returns all person contributors of a source.
    /// </summary>
    ArrayList<Person> expandPersons()
    {
        ArrayList<Person> result = new ArrayList<Person>();
        for (Contributor author : getContributors())
        {
            PersonCollection persons = ms.as(author, PersonCollection.class);
            if (persons != null)
                msArrayList.addRange(result, persons);
        }

        return result;
    }

    private String getXml() throws Exception
    {
        int version = BibliographyVersion.calculate(this);

        if ((mXml != null) && (mVersions == version))
            return mXml;

        MemoryStream stream = new MemoryStream();
        try /*JAVA: was using*/
        {
            AnyXmlBuilder builder = new AnyXmlBuilder(stream, true);
            SourceWriter.write(this, builder);
            builder.flush();

            stream.setPosition(0);

            StreamReader reader = new StreamReader(stream);
            try /*JAVA: was using*/
        	{
                mXml = reader.readToEnd();
        	}
            finally { if (reader != null) reader.close(); }
        }
        finally { if (stream != null) stream.close(); }

        mVersions = version;

        return mXml;
    }

    /**
     * Gets the locale ID of a source.
     *
     * @return The locale ID of a source.
     */
    public String getLcid() { return mLcid; }
    /**
     * Sets the locale ID of a source.
     *
     * @param value The locale ID of a source.
     */
    public void setLcid(String value)
    {
        if (msString.equals(mLcid, value))
            return;

        mLcid = value;
        normalizeLocale();
    }

    private void normalizeLocale()
    {
        NullableInt32 lcid = FormatterPal.parseNullableInt(getLcid());
        msCultureInfo culture = lcid.hasValue()
            ? SystemPal.tryGetCulture(lcid.getValue())
            : SystemPal.tryGetCulture(getLcid());

        if (culture != null)
        {
            setNormalizedLcid(culture.getLCID());
            hasNormalizedLcid(true);
        }
        else
        {
            hasNormalizedLcid(false);
        }
    }

    /// <summary>
    ///  Gets the parsed locale ID of a source.
    /// </summary>
    int getNormalizedLcid() { return mNormalizedLcid; }; private void setNormalizedLcid(int value) { mNormalizedLcid = value; };

    private int mNormalizedLcid;

    boolean hasNormalizedLcid() { return mHasNormalizedLcid; }; private void hasNormalizedLcid(boolean value) { mHasNormalizedLcid = value; };

    private boolean mHasNormalizedLcid;

    /**
     * Gets contributors list (author, editor, writer etc) of a source.
     *
     * @return Contributors list (author, editor, writer etc) of a source.
     */
    public ContributorCollection getContributors() { return mContributors; }; private void setContributors(ContributorCollection value) { mContributors = value; };

    private ContributorCollection mContributors;

    /**
     * Gets the source type of a source.
     *
     * @return The source type of a source. The returned value is one of {@link com.aspose.words.SourceType} constants.
     */
    public /*SourceType*/int getSourceType() { return mSourceType; };
    /**
     * Sets the source type of a source.
     *
     * @param value The source type of a source. The value must be one of {@link com.aspose.words.SourceType} constants.
     */
    public void setSourceType(/*SourceType*/int value) { mSourceType = value; };

    private /*SourceType*/int mSourceType;

    /**
     * Gets the abbreviated case number of a source.
     *
     * @return The abbreviated case number of a source.
     */
    public String getAbbreviatedCaseNumber() { return mAbbreviatedCaseNumber; };
    /**
     * Sets the abbreviated case number of a source.
     *
     * @param value The abbreviated case number of a source.
     */
    public void setAbbreviatedCaseNumber(String value) { mAbbreviatedCaseNumber = value; };

    private String mAbbreviatedCaseNumber;

    /**
     * Gets the album title of a source.
     *
     * @return The album title of a source.
     */
    public String getAlbumTitle() { return mAlbumTitle; };
    /**
     * Sets the album title of a source.
     *
     * @param value The album title of a source.
     */
    public void setAlbumTitle(String value) { mAlbumTitle = value; };

    private String mAlbumTitle;

    /**
     * Gets the book title of a source.
     *
     * @return The book title of a source.
     */
    public String getBookTitle() { return mBookTitle; };
    /**
     * Sets the book title of a source.
     *
     * @param value The book title of a source.
     */
    public void setBookTitle(String value) { mBookTitle = value; };

    private String mBookTitle;

    /**
     * Gets the broadcaster of a source.
     *
     * @return The broadcaster of a source.
     */
    public String getBroadcaster() { return mBroadcaster; };
    /**
     * Sets the broadcaster of a source.
     *
     * @param value The broadcaster of a source.
     */
    public void setBroadcaster(String value) { mBroadcaster = value; };

    private String mBroadcaster;

    /**
     * Gets the broadcast title of a source.
     *
     * @return The broadcast title of a source.
     */
    public String getBroadcastTitle() { return mBroadcastTitle; };
    /**
     * Sets the broadcast title of a source.
     *
     * @param value The broadcast title of a source.
     */
    public void setBroadcastTitle(String value) { mBroadcastTitle = value; };

    private String mBroadcastTitle;

    /**
     * Gets the case number of a source.
     *
     * @return The case number of a source.
     */
    public String getCaseNumber() { return mCaseNumber; };
    /**
     * Sets the case number of a source.
     *
     * @param value The case number of a source.
     */
    public void setCaseNumber(String value) { mCaseNumber = value; };

    private String mCaseNumber;

    /**
     * Gets the chapter number of a source.
     *
     * @return The chapter number of a source.
     */
    public String getChapterNumber() { return mChapterNumber; };
    /**
     * Sets the chapter number of a source.
     *
     * @param value The chapter number of a source.
     */
    public void setChapterNumber(String value) { mChapterNumber = value; };

    private String mChapterNumber;

    /**
     * Gets the city of a source.
     *
     * @return The city of a source.
     */
    public String getCity() { return mCity; };
    /**
     * Sets the city of a source.
     *
     * @param value The city of a source.
     */
    public void setCity(String value) { mCity = value; };

    private String mCity;

    /**
     * Gets the comments of a source.
     *
     * @return The comments of a source.
     */
    public String getComments() { return mComments; };
    /**
     * Sets the comments of a source.
     *
     * @param value The comments of a source.
     */
    public void setComments(String value) { mComments = value; };

    private String mComments;

    /**
     * Gets the conference or proceedings name of a source.
     *
     * @return The conference or proceedings name of a source.
     */
    public String getConferenceName() { return mConferenceName; };
    /**
     * Sets the conference or proceedings name of a source.
     *
     * @param value The conference or proceedings name of a source.
     */
    public void setConferenceName(String value) { mConferenceName = value; };

    private String mConferenceName;

    /**
     * Gets the country or region of a source.
     *
     * @return The country or region of a source.
     */
    public String getCountryOrRegion() { return mCountryOrRegion; };
    /**
     * Sets the country or region of a source.
     *
     * @param value The country or region of a source.
     */
    public void setCountryOrRegion(String value) { mCountryOrRegion = value; };

    private String mCountryOrRegion;

    /**
     * Gets the court of a source.
     *
     * @return The court of a source.
     */
    public String getCourt() { return mCourt; };
    /**
     * Sets the court of a source.
     *
     * @param value The court of a source.
     */
    public void setCourt(String value) { mCourt = value; };

    private String mCourt;

    /**
     * Gets the day of a source.
     *
     * @return The day of a source.
     */
    public String getDay() { return mDay; };
    /**
     * Sets the day of a source.
     *
     * @param value The day of a source.
     */
    public void setDay(String value) { mDay = value; };

    private String mDay;

    /**
     * Gets the day accessed of a source.
     *
     * @return The day accessed of a source.
     */
    public String getDayAccessed() { return mDayAccessed; };
    /**
     * Sets the day accessed of a source.
     *
     * @param value The day accessed of a source.
     */
    public void setDayAccessed(String value) { mDayAccessed = value; };

    private String mDayAccessed;

    /**
     * Gets the department of a source.
     *
     * @return The department of a source.
     */
    public String getDepartment() { return mDepartment; };
    /**
     * Sets the department of a source.
     *
     * @param value The department of a source.
     */
    public void setDepartment(String value) { mDepartment = value; };

    private String mDepartment;

    /**
     * Gets the distributor of a source.
     *
     * @return The distributor of a source.
     */
    public String getDistributor() { return mDistributor; };
    /**
     * Sets the distributor of a source.
     *
     * @param value The distributor of a source.
     */
    public void setDistributor(String value) { mDistributor = value; };

    private String mDistributor;

    /**
     * Gets the editor of a source.
     *
     * @return The editor of a source.
     */
    public String getEdition() { return mEdition; };
    /**
     * Sets the editor of a source.
     *
     * @param value The editor of a source.
     */
    public void setEdition(String value) { mEdition = value; };

    private String mEdition;

    /**
     * Gets the guid of a source.
     *
     * @return The guid of a source.
     */
    public String getGuid() { return mGuid; };
    /**
     * Sets the guid of a source.
     *
     * @param value The guid of a source.
     */
    public void setGuid(String value) { mGuid = value; };

    private String mGuid;

    /**
     * Gets the institution of a source.
     *
     * @return The institution of a source.
     */
    public String getInstitution() { return mInstitution; };
    /**
     * Sets the institution of a source.
     *
     * @param value The institution of a source.
     */
    public void setInstitution(String value) { mInstitution = value; };

    private String mInstitution;

    /**
     * Gets the internet site title of a source.
     *
     * @return The internet site title of a source.
     */
    public String getInternetSiteTitle() { return mInternetSiteTitle; };
    /**
     * Sets the internet site title of a source.
     *
     * @param value The internet site title of a source.
     */
    public void setInternetSiteTitle(String value) { mInternetSiteTitle = value; };

    private String mInternetSiteTitle;

    /**
     * Gets the issue of a source.
     *
     * @return The issue of a source.
     */
    public String getIssue() { return mIssue; };
    /**
     * Sets the issue of a source.
     *
     * @param value The issue of a source.
     */
    public void setIssue(String value) { mIssue = value; };

    private String mIssue;

    /**
     * Gets the journal name of a source.
     *
     * @return The journal name of a source.
     */
    public String getJournalName() { return mJournalName; };
    /**
     * Sets the journal name of a source.
     *
     * @param value The journal name of a source.
     */
    public void setJournalName(String value) { mJournalName = value; };

    private String mJournalName;

    /**
     * Gets the medium of a source.
     *
     * @return The medium of a source.
     */
    public String getMedium() { return mMedium; };
    /**
     * Sets the medium of a source.
     *
     * @param value The medium of a source.
     */
    public void setMedium(String value) { mMedium = value; };

    private String mMedium;

    /**
     * Gets the month of a source.
     *
     * @return The month of a source.
     */
    public String getMonth() { return mMonth; };
    /**
     * Sets the month of a source.
     *
     * @param value The month of a source.
     */
    public void setMonth(String value) { mMonth = value; };

    private String mMonth;

    /**
     * Gets the month accessed of a source.
     *
     * @return The month accessed of a source.
     */
    public String getMonthAccessed() { return mMonthAccessed; };
    /**
     * Sets the month accessed of a source.
     *
     * @param value The month accessed of a source.
     */
    public void setMonthAccessed(String value) { mMonthAccessed = value; };

    private String mMonthAccessed;

    /**
     * Gets the number of volumes of a source.
     *
     * @return The number of volumes of a source.
     */
    public String getNumberVolumes() { return mNumberVolumes; };
    /**
     * Sets the number of volumes of a source.
     *
     * @param value The number of volumes of a source.
     */
    public void setNumberVolumes(String value) { mNumberVolumes = value; };

    private String mNumberVolumes;

    /**
     * Gets the pages of a source.
     *
     * @return The pages of a source.
     */
    public String getPages() { return mPages; };
    /**
     * Sets the pages of a source.
     *
     * @param value The pages of a source.
     */
    public void setPages(String value) { mPages = value; };

    private String mPages;

    /**
     * Gets the patent number of a source.
     *
     * @return The patent number of a source.
     */
    public String getPatentNumber() { return mPatentNumber; };
    /**
     * Sets the patent number of a source.
     *
     * @param value The patent number of a source.
     */
    public void setPatentNumber(String value) { mPatentNumber = value; };

    private String mPatentNumber;

    /**
     * Gets the periodical title of a source.
     *
     * @return The periodical title of a source.
     */
    public String getPeriodicalTitle() { return mPeriodicalTitle; };
    /**
     * Sets the periodical title of a source.
     *
     * @param value The periodical title of a source.
     */
    public void setPeriodicalTitle(String value) { mPeriodicalTitle = value; };

    private String mPeriodicalTitle;

    /**
     * Gets the production company of a source.
     *
     * @return The production company of a source.
     */
    public String getProductionCompany() { return mProductionCompany; };
    /**
     * Sets the production company of a source.
     *
     * @param value The production company of a source.
     */
    public void setProductionCompany(String value) { mProductionCompany = value; };

    private String mProductionCompany;

    /**
     * Gets the publication title of a source.
     *
     * @return The publication title of a source.
     */
    public String getPublicationTitle() { return mPublicationTitle; };
    /**
     * Sets the publication title of a source.
     *
     * @param value The publication title of a source.
     */
    public void setPublicationTitle(String value) { mPublicationTitle = value; };

    private String mPublicationTitle;

    /**
     * Gets the publisher of a source.
     *
     * @return The publisher of a source.
     */
    public String getPublisher() { return mPublisher; };
    /**
     * Sets the publisher of a source.
     *
     * @param value The publisher of a source.
     */
    public void setPublisher(String value) { mPublisher = value; };

    private String mPublisher;

    /**
     * Gets the recording number of a source.
     *
     * @return The recording number of a source.
     */
    public String getRecordingNumber() { return mRecordingNumber; };
    /**
     * Sets the recording number of a source.
     *
     * @param value The recording number of a source.
     */
    public void setRecordingNumber(String value) { mRecordingNumber = value; };

    private String mRecordingNumber;

    /**
     * Gets the reference order of a source.
     *
     * @return The reference order of a source.
     */
    public String getRefOrder() { return mRefOrder; };
    /**
     * Sets the reference order of a source.
     *
     * @param value The reference order of a source.
     */
    public void setRefOrder(String value) { mRefOrder = value; };

    private String mRefOrder;

    /**
     * Gets the reporter of a source.
     *
     * @return The reporter of a source.
     */
    public String getReporter() { return mReporter; };
    /**
     * Sets the reporter of a source.
     *
     * @param value The reporter of a source.
     */
    public void setReporter(String value) { mReporter = value; };

    private String mReporter;

    /**
     * Gets the short title of a source.
     *
     * @return The short title of a source.
     */
    public String getShortTitle() { return mShortTitle; };
    /**
     * Sets the short title of a source.
     *
     * @param value The short title of a source.
     */
    public void setShortTitle(String value) { mShortTitle = value; };

    private String mShortTitle;

    /**
     * Gets the standard number of a source.
     *
     * @return The standard number of a source.
     */
    public String getStandardNumber() { return mStandardNumber; };
    /**
     * Sets the standard number of a source.
     *
     * @param value The standard number of a source.
     */
    public void setStandardNumber(String value) { mStandardNumber = value; };

    private String mStandardNumber;

    /**
     * Gets the state or province of a source.
     *
     * @return The state or province of a source.
     */
    public String getStateOrProvince() { return mStateOrProvince; };
    /**
     * Sets the state or province of a source.
     *
     * @param value The state or province of a source.
     */
    public void setStateOrProvince(String value) { mStateOrProvince = value; };

    private String mStateOrProvince;

    /**
     * Gets the station of a source.
     *
     * @return The station of a source.
     */
    public String getStation() { return mStation; };
    /**
     * Sets the station of a source.
     *
     * @param value The station of a source.
     */
    public void setStation(String value) { mStation = value; };

    private String mStation;

    /**
     * Gets the identifying tag name of a source.
     *
     * @return The identifying tag name of a source.
     */
    public String getTag() { return mTag; };
    /**
     * Sets the identifying tag name of a source.
     *
     * @param value The identifying tag name of a source.
     */
    public void setTag(String value) { mTag = value; };

    private String mTag;

    /**
     * Gets the theater of a source.
     *
     * @return The theater of a source.
     */
    public String getTheater() { return mTheater; };
    /**
     * Sets the theater of a source.
     *
     * @param value The theater of a source.
     */
    public void setTheater(String value) { mTheater = value; };

    private String mTheater;

    /**
     * Gets the thesis type of a source.
     *
     * @return The thesis type of a source.
     */
    public String getThesisType() { return mThesisType; };
    /**
     * Sets the thesis type of a source.
     *
     * @param value The thesis type of a source.
     */
    public void setThesisType(String value) { mThesisType = value; };

    private String mThesisType;

    /**
     * Gets the title of a source.
     *
     * @return The title of a source.
     */
    public String getTitle() { return mTitle; };
    /**
     * Sets the title of a source.
     *
     * @param value The title of a source.
     */
    public void setTitle(String value) { mTitle = value; };

    private String mTitle;

    /**
     * Gets the type of a source.
     *
     * @return The type of a source.
     */
    public String getType() { return mType; };
    /**
     * Sets the type of a source.
     *
     * @param value The type of a source.
     */
    public void setType(String value) { mType = value; };

    private String mType;

    /**
     * Gets the url of a source.
     *
     * @return The url of a source.
     */
    public String getUrl() { return mUrl; };
    /**
     * Sets the url of a source.
     *
     * @param value The url of a source.
     */
    public void setUrl(String value) { mUrl = value; };

    private String mUrl;

    /**
     * Gets the version of a source.
     *
     * @return The version of a source.
     */
    public String getVersion() { return mVersion; };
    /**
     * Sets the version of a source.
     *
     * @param value The version of a source.
     */
    public void setVersion(String value) { mVersion = value; };

    private String mVersion;

    /**
     * Gets the volume of a source.
     *
     * @return The volume of a source.
     */
    public String getVolume() { return mVolume; };
    /**
     * Sets the volume of a source.
     *
     * @param value The volume of a source.
     */
    public void setVolume(String value) { mVolume = value; };

    private String mVolume;

    /**
     * Gets the year of a source.
     *
     * @return The year of a source.
     */
    public String getYear() { return mYear; };
    /**
     * Sets the year of a source.
     *
     * @param value The year of a source.
     */
    public void setYear(String value) { mYear = value; };

    private String mYear;

    /**
     * Gets the year accessed of a source.
     *
     * @return The year accessed of a source.
     */
    public String getYearAccessed() { return mYearAccessed; };
    /**
     * Sets the year accessed of a source.
     *
     * @param value The year accessed of a source.
     */
    public void setYearAccessed(String value) { mYearAccessed = value; };

    private String mYearAccessed;

    /**
     * Gets the digital object identifier.
     *
     * @return The digital object identifier.
     */
    public String getDoi() { return mDoi; };
    /**
     * Sets the digital object identifier.
     *
     * @param value The digital object identifier.
     */
    public void setDoi(String value) { mDoi = value; };

    private String mDoi;

    Source deepClone()
    {
        Source lhs = (Source)memberwiseClone();

        lhs.setContributors(getContributors().deepClone());

        return lhs;
    }

    private String mLcid;
    private String mXml;
    private int mVersions;

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

