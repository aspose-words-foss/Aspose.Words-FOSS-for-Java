// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 08/10/2006 by Roman Korchagin
package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.ms;
import com.aspose.Debug;
import com.aspose.ms.System.IO.Stream;
import com.aspose.ms.System.IO.File;
import com.aspose.ms.System.IO.MemoryStream;
import com.aspose.FileSystem;
import com.aspose.StreamUtil;
import com.aspose.ArgumentUtil;
import com.aspose.StringUtil;
import com.aspose.ms.System.Guid;
import com.aspose.ms.System.msString;
import com.aspose.ms.System.Text.Encoding;
import com.aspose.ms.System.IO.BinaryReader;


/**
 * Provides access to the data of an OLE object or ActiveX control.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-ole-objects/">
 * Working with Ole Objects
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
 * Use the {@link com.aspose.words.Shape#getOleFormat()} property to access the data of an OLE object. You do not create instances of the {@link com.aspose.words.OleFormat} class directly.
 * </p>
 * </p>
 *
 * @see com.aspose.words.Shape#getOleFormat()
 */
public class OleFormat
{
    OleFormat(IShapeAttrSource parent)
    {
        Debug.assertTrue(parent != null);
        mParent = parent;
    }

    /**
     * Saves the data of the embedded object into the specified stream.
     *
     * @throws java.lang.IllegalStateException Throws if you attempt to save a linked object.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * It is the responsibility of the caller to dispose the stream.
     * </p>
     * </p>
     * @param stream Where to save the object data.
     */
    //JAVA-added public wrapper for internalized member
    public void save(java.io.OutputStream stream) throws Exception
    {
        MemoryStream tempStream = new MemoryStream();
        save(tempStream);
        tempStream.setPosition(0);
        com.aspose.ms.java.IO.JavaOnlyStreamUtil.copyStream(tempStream, stream);
    }
    void save( Stream stream) throws Exception
    {
        if (stream == null)
            throw new NullPointerException("Value cannot be null.\r\nParameter name: " + "stream");

        if (isLink())
            throw new IllegalStateException("This OLE object is linked, and cannot be saved. Only embedded OLE objects can be saved.");

        IEmbeddedObject embeddedObject = getEmbeddedObject();
        if (embeddedObject == null)
            throw new IllegalStateException("There is no OLE or OOXML object for saving.");

        embeddedObject.saveForUser(stream, mParent);
    }

    /**
     * Saves the data of the embedded object into a file with the specified name.
     *
     * @throws java.lang.IllegalStateException Throws if you attempt to save a linked object.
     * @param fileName Name of the file to save the OLE object data.
     */
    public void save(String fileName) throws Exception
    {
        Stream stream = File.create(fileName);
        try /*JAVA: was using*/
    	{
            save(stream);
    	}
        finally { if (stream != null) stream.close(); }
    }

    /// <summary>
    /// Gets OLE object data entry.
    /// </summary>
    /// <param name="oleEntryName">Case-sensitive name of the OLE data stream.</param>
    /// <returns>An OLE data <ms>stream</ms><java>byte array</java><cpp>stream</cpp> or <c>null</c>.</returns>
    /// <javaName>byte[] getOleEntry(java.lang.String oleEntryName)</javaName>
    //JAVA: method is internalized
	MemoryStream getOleEntryInternal(String oleEntryName)
    {
        if (getOleObject() != null)
            return getOleObject().getData().getStreamSafe(oleEntryName);
        else
            return null;
    }

	//JAVA-added public wrapper for internalized method
	/**
	 * Gets OLE object data entry.
	 *
	 * @param oleEntryName Case-sensitive name of the OLE data stream.
	 * @return An OLE data byte array or {@code null}.
	 */
	public byte[] getOleEntry(String oleEntryName)
	{
		return getOleEntryInternal(oleEntryName).toArray();
	}

    /**
     * Gets OLE object raw data.
     */
    public byte[] getRawData() throws Exception
    {
        if (getOleObject() != null)
        {
            FileSystem fs = new FileSystem(getOleObject().getData());
            MemoryStream raw = new MemoryStream();
            fs.save(raw);

            return raw.toArray();
        }

        if (getOoxmlObject() != null)
        {
            MemoryStream raw = new MemoryStream((int)getOoxmlObject().getStream().getLength());
            StreamUtil.copyStream(getOoxmlObject().getStream(), raw);

            return raw.toArray();
        }

        return null;
    }


    /// <summary>
    /// Sets the draw aspect of the OLE object to a specified value.
    /// </summary>
    /// <remarks>
    /// This is made internal because I don't want it public, see comment in <see cref="OleIcon"/>.
    /// </remarks>
    void setOleIcon(boolean isIcon)
    {
        setAttrIfNotDefault(ShapeAttr.OLE_ICON, isIcon);
    }

    private void updateDrawAspectFromOleObject()
    {
    	/*JAVA-added try/catch to wrap a checked exception into unchecked one*/
    	try
    	{
        	if (getOleObject() != null)
        	{
            	ObjInfoStream objInfoStream = ObjInfoStream.read(getOleObject().getData());

            	if (objInfoStream != null)
                	setOleIcon(objInfoStream.isIcon());
        	}
    	}
    	catch (Exception e)
    	{
    		throw new RuntimeException(e);
    	}
    }

    private Object fetchAttr(int key)
    {
        return mParent.fetchShapeAttr(key);
    }

    private void setAttrIfNotDefault(int key, Object value)
    {
        if (value != null && !value.equals(ShapePr.fetchDefaultAttr(key)))
            mParent.setShapeAttr(key, value);
        else
            mParent.removeShapeAttr(key);
    }

    private void setAttr(int key, Object value)
    {
        mParent.setShapeAttr(key, value);
    }

    /**
     * Gets icon caption of OLE object.
     * <p>
     * In case if the OLE object does not have an icon or a caption cannot be retrieved, returns an empty string.
     * </p>
     *
     * @return Icon caption of OLE object.
     */
    public String getIconCaption() throws Exception
    {
        // FOSS simplified.

        if (getOleIcon())
        {
            // AM. Have seen JPEG image inserted as OLE object so we can not parse icon label from it.
            // Try to get name from Object Packager data if it's possible.
            OleObject oleObject = ms.as(getEmbeddedObject(), OleObject.class);
            if ((oleObject != null) && oleObject.isOle1())
                return oleObject.getOriginalFileNameFromOle1();
        }

        return "";
    }

    /**
     * Gets the file extension suggested for the current embedded object if you want to save it into a file.
     *
     * @return The file extension suggested for the current embedded object if you want to save it into a file.
     */
    public String getSuggestedExtension() throws Exception
    {
        IEmbeddedObject embeddedObject = getEmbeddedObject();
        return (embeddedObject != null) ? embeddedObject.getExtensionForUser(getProgId()) : "";
    }

    /**
     * Gets the file name suggested for the current embedded object if you want to save it into a file.
     *
     * @return The file name suggested for the current embedded object if you want to save it into a file.
     */
    public String getSuggestedFileName() throws Exception
    {
        IEmbeddedObject embeddedObject = getEmbeddedObject();
        return (embeddedObject != null) ? embeddedObject.getFileNameForUser() : "";
    }

    /**
     * Gets the ProgID of the OLE object.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The ProgID property is not always present in Microsoft Word documents and cannot be relied upon.
     * </p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * <p>
     * The default value is an empty string.
     * </p>
     * </p>
     *
     * @return The ProgID of the OLE object.
     */
    public String getProgId()
    {
        IEmbeddedObject embeddedObject = getEmbeddedObject();
        if ((embeddedObject != null) && embeddedObject.isForms2OleControlInternal())
            return Forms2OleControl.getProgId(embeddedObject.getClsidInternal());

        return (String)fetchAttr(ShapeAttr.OLE_PROG_ID);
    }
    /**
     * Sets the ProgID of the OLE object.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The ProgID property is not always present in Microsoft Word documents and cannot be relied upon.
     * </p>
     * <p>
     * Cannot be {@code null}.
     * </p>
     * <p>
     * The default value is an empty string.
     * </p>
     * </p>
     *
     * @param value The ProgID of the OLE object.
     */
    public void setProgId(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        setAttr(ShapeAttr.OLE_PROG_ID, value);
    }

    /**
     * Returns {@code true} if the OLE object is linked (when {@link com.aspose.words.OleFormat#getSourceFullName()} / {@link com.aspose.words.OleFormat#setSourceFullName(java.lang.String)} is specified).
     *
     * @return {@code true} if the OLE object is linked (when {@link com.aspose.words.OleFormat#getSourceFullName()} / {@link com.aspose.words.OleFormat#setSourceFullName(java.lang.String)} is specified).
     */
    public boolean isLink() throws Exception { return StringUtil.hasChars(getSourceFullName()); }

    /**
     * Gets the path and name of the source file for the linked OLE object.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is an empty string.
     * </p>
     * <p>
     * If {@link com.aspose.words.OleFormat#getSourceFullName()} / {@link com.aspose.words.OleFormat#setSourceFullName(java.lang.String)} is not an empty string, the OLE object is linked.
     * </p>
     * </p>
     *
     * @return The path and name of the source file for the linked OLE object.
     */
    public String getSourceFullName() throws Exception
    {
        String sourceFullName = (String)fetchAttr(ShapeAttr.OLE_SOURCE_FULL_NAME);

        if (!StringUtil.hasChars(sourceFullName) && (getOlePackage() != null) && getOlePackage().isLink())
            sourceFullName = getOlePackage().getFileName();

        return sourceFullName;
    }
    /**
     * Sets the path and name of the source file for the linked OLE object.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is an empty string.
     * </p>
     * <p>
     * If {@link com.aspose.words.OleFormat#getSourceFullName()} / {@link com.aspose.words.OleFormat#setSourceFullName(java.lang.String)} is not an empty string, the OLE object is linked.
     * </p>
     * </p>
     *
     * @param value The path and name of the source file for the linked OLE object.
     */
    public void setSourceFullName(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        setAttr(ShapeAttr.OLE_SOURCE_FULL_NAME, value);
    }

    /**
     * Gets a string that is used to identify the portion of the source file that is being linked.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is an empty string.
     * </p>
     * <p>
     * For example, if the source file is a Microsoft Excel workbook, the {@link com.aspose.words.OleFormat#getSourceItem()} / {@link com.aspose.words.OleFormat#setSourceItem(java.lang.String)} property might return "Workbook1!R3C1:R4C2" if the OLE object contains only a few cells from the worksheet.
     * </p>
     * </p>
     *
     * @return A string that is used to identify the portion of the source file that is being linked.
     */
    public String getSourceItem() { return (String)fetchAttr(ShapeAttr.OLE_SOURCE_ITEM); }
    /**
     * Sets a string that is used to identify the portion of the source file that is being linked.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is an empty string.
     * </p>
     * <p>
     * For example, if the source file is a Microsoft Excel workbook, the {@link com.aspose.words.OleFormat#getSourceItem()} / {@link com.aspose.words.OleFormat#setSourceItem(java.lang.String)} property might return "Workbook1!R3C1:R4C2" if the OLE object contains only a few cells from the worksheet.
     * </p>
     * </p>
     *
     * @param value A string that is used to identify the portion of the source file that is being linked.
     */
    public void setSourceItem(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        setAttr(ShapeAttr.OLE_SOURCE_ITEM, value);
    }

    /**
     * Specifies whether the link to the OLE object is automatically updated or not in Microsoft Word.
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
     * @return The corresponding {@code boolean} value.
     */
    public boolean getAutoUpdate() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.OLE_AUTO_UPDATE); }
    /**
     * Specifies whether the link to the OLE object is automatically updated or not in Microsoft Word.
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
     * @param value The corresponding {@code boolean} value.
     */
    public void setAutoUpdate(boolean value) { setAttr(ShapeAttr.OLE_AUTO_UPDATE, value); }

    /**
     * Gets the draw aspect of the OLE object. When {@code true}, the OLE object is displayed as an icon. When {@code false}, the OLE object is displayed as content.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Aspose.Words does not allow to set this property to avoid confusion. If you were able to change the draw aspect in Aspose.Words, Microsoft Word would still display the OLE object in its original draw aspect until you edit or update the OLE object in Microsoft Word.
     * </p>
     * </p>
     *
     * @return The draw aspect of the OLE object.
     */
    public boolean getOleIcon() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.OLE_ICON); }

    /**
     * Specifies whether the link to the OLE object is locked from updates.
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
     * @return The corresponding {@code boolean} value.
     */
    public boolean isLocked() { return (/*boolean*/Boolean)fetchAttr(ShapeAttr.OLE_LOCKED); }
    /**
     * Specifies whether the link to the OLE object is locked from updates.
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
     * @param value The corresponding {@code boolean} value.
     */
    public void isLocked(boolean value) { setAttr(ShapeAttr.OLE_LOCKED, value); }

    /// <summary>
    /// Gets the CLSID of the OLE object.
    /// </summary>
    //JAVA: property accessor is internalized
	Guid getClsidInternal()
    {
        IEmbeddedObject embeddedObject = getEmbeddedObject();
        return (embeddedObject != null) ? new Guid(embeddedObject.getClsidInternal()) : Guid.Empty;
    }
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Gets the CLSID of the OLE object.
	 *
	 * @return The CLSID of the OLE object.
	 */
	public java.util.UUID getClsid() { return Guid.toJava(getClsidInternal()); }

    /**
     * Provide access to {@link com.aspose.words.OlePackage} if OLE object is an OLE Package. Returns {@code null} otherwise.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * OLE Package is a legacy technology that allows to wrap any file format not present in the OLE registry of a Windows system into a generic package allowing to embed almost anything into a document. See {@link com.aspose.words.OlePackage} type for more info.
     * </p>
     *
     * @return The corresponding {@link com.aspose.words.OlePackage} value.
     */
    public OlePackage getOlePackage() throws Exception
    {
        if (mOlePackageCache == null)
        {
            // FIX 15758 - System.InvalidCastException is thrown while loading DOC file.
            // Here EmbeddedObject may be OoxmlObject if OLE object isn't structured.
            if ((msString.equals(getProgId(), OleRegistryInfo.getOlePackage().ProgId)) && (getEmbeddedObject() instanceof OleObject))
            {
                OleObject oleObject = (OleObject)getEmbeddedObject();
                mOlePackageCache = new OlePackage(oleObject);
                Ole10NativeStream ole10NativeStream = Ole10NativeStream.read(oleObject.getData());
                if (ole10NativeStream != null)
                {
                    Encoding encoding = Encoding.getEncoding(OlePackage.DEFAULT_CODE_PAGE);
                    MemoryStream memoryStream = new MemoryStream(ole10NativeStream.getNativeData());
                    try /*JAVA: was using*/
                	{
                    BinaryReader reader = new BinaryReader(memoryStream, encoding);
                    try /*JAVA: was using*/
                    {
                        mOlePackageCache.read(reader);
                    }
                    finally { if (reader != null) reader.close(); }
                	}
                    finally { if (memoryStream != null) memoryStream.close(); }
                }
            }
        }
        return mOlePackageCache;
    }

    /**
     * Gets {@link com.aspose.words.OleFormat#getOleControl()} objects if this OLE object is an ActiveX control. Otherwise this property is null.
     *
     * @return {@link com.aspose.words.OleFormat#getOleControl()} objects if this OLE object is an ActiveX control.
     */
    public OleControl getOleControl() throws Exception
    {
        IEmbeddedObject embeddedObject = getEmbeddedObject();
        OleControl oleControl = ms.as(embeddedObject, OleControl.class);
        if (oleControl != null)
            return oleControl;

        // Ole control can be unparsed OleObject. Try to parse it here.
        OleObject oleObject = ms.as(embeddedObject, OleObject.class);
        if (oleObject != null)
        {
            oleControl = OleControl.create(oleObject.getData());

            // If OleObject was successfully parsed, then we need to update shape with the new parsed control.
            if (oleControl != null)
                setAttr(ShapeAttr.OLE_OBJECT, oleControl);

            return oleControl;
        }

        return null;
    }

    /// <summary>
    /// Provides access to the raw data of the embedded (and sometimes linked) OLE or OOXML object.
    ///
    /// Unfortunately, linked objects in DOC also have data, but linked objects in WML do not have it.
    /// So this property will not be set (return <c>null</c>) for linked objects loaded from WML, but not null for linked
    /// objects loaded from DOC. Same applies to RTF.
    /// </summary>
    IEmbeddedObject getEmbeddedObject() { return (IEmbeddedObject)fetchAttr(ShapeAttr.OLE_OBJECT); }
    void setEmbeddedObject(IEmbeddedObject value)
    {
        setAttrIfNotDefault(ShapeAttr.OLE_OBJECT, value);

        // FIX 15616 - Need to rebuild OlePackage after changing EmbeddedObject.
        mOlePackageCache = null;

        // We need to update the boolean OleIcon (DrawAspect) by getting data from the OLE object if possible
        // because it seems to be the most reliable source of this information.
        updateDrawAspectFromOleObject();
    }

    /// <summary>
    /// Safely gets the embedded object as an OLE object. If there is no embedded object or it is an OOXML object, returns <c>null</c>.
    /// </summary>
    OleObject getOleObject() { return ms.as(getEmbeddedObject(), OleObject.class); }

    /// <summary>
    /// Safely gets the embedded object as an OOXML package. If there is no embedded object or it is an OLE object, returns <c>null</c>.
    /// </summary>
    OoxmlObject getOoxmlObject() { return ms.as(getEmbeddedObject(), OoxmlObject.class); }

    /// <summary>
    /// It will be good to refactor this to remove at some time in the future.
    /// </summary>
    int getOleTxid() { return (/*int*/Integer)fetchAttr(ShapeAttr.OLE_TXID); }
    void setOleTxid(int value) { setAttr(ShapeAttr.OLE_TXID, value); }

    /// <summary>
    /// Gets or sets the type of the link for the OLE object.
    /// </summary>
    /*OleLinkType*/int getOleLinkType() { return (/*OleLinkType*/Integer)fetchAttr(ShapeAttr.OLE_LINK_TYPE); }
    void setOleLinkType(/*OleLinkType*/int value) { setAttr(ShapeAttr.OLE_LINK_TYPE, value); }

    /// <summary>
    /// Returns true if this OLE is linked and has no embedded data.
    /// </summary>
    boolean isLinkNoData() throws Exception { return ((isLink()) && (getEmbeddedObject() == null)); }

    /// <summary>
    /// Returns true if the OLE object is physically stored as an embedded document part.
    /// </summary>
    boolean getNeedEmbeddedPart() throws Exception { return !isLink() || (getOlePackage() != null); }

    /// <summary>
    /// This is a number used in the \f field switch.
    /// The following values are documented at this stage:
    /// 0 Maintain the formatting of the source file.
    /// 1 Not supported
    /// 2 Match the formatting of the destination document.
    /// 3 Not supported
    /// 4 Maintain the formatting of the source file, if the source file is an Excel workbook.
    /// 5 Match the formatting of the destination document if the source is an Excel workbook.
    ///
    /// Lets keep it integer for now. Don't see a need for enum yet.
    /// </summary>
    int getFormatUpdateType() { return (/*int*/Integer)fetchAttr(ShapeAttr.OLE_FORMAT_UPDATE_TYPE); }
    void setFormatUpdateType(int value) { setAttr(ShapeAttr.OLE_FORMAT_UPDATE_TYPE, value); }

    private /*final*/ IShapeAttrSource mParent;
    private OlePackage mOlePackageCache;
}

