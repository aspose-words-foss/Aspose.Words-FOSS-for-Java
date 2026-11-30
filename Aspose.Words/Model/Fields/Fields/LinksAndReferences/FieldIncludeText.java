// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 09/06/2010 by Dmitry Vorobyev

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.java.collections.StringSwitchMap;


/**
 * Implements the INCLUDETEXT field.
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
 * Inserts all or part of the text and graphics contained in another document.
 * </p>
 */
public class FieldIncludeText extends Field implements IFieldCodeTokenInfoProvider, IFieldIncludeTextCode
{
    /*override*/ FieldUpdateAction updateCore() throws Exception
    {
        return FieldIncludeTextUpdater.update(this);
    }

    /**
     * Gets the location of the document using an IRI.
     *
     * @return The location of the document using an IRI.
     */
    public String getSourceFullName() { return getFieldCodeCache().getArgumentAsString(SOURCE_FULL_NAME_ARGUMENT_INDEX); }
    /**
     * Sets the location of the document using an IRI.
     *
     * @param value The location of the document using an IRI.
     */
    public void setSourceFullName(String value) throws Exception { getFieldCodeCache().setArgument(SOURCE_FULL_NAME_ARGUMENT_INDEX, value); }

    /**
     * Gets the name of the bookmark in the document to include.
     *
     * @return The name of the bookmark in the document to include.
     */
    public String getBookmarkName() { return getFieldCodeCache().getArgumentAsString(BOOKMARK_NAME_INDEX); }
    /**
     * Sets the name of the bookmark in the document to include.
     *
     * @param value The name of the bookmark in the document to include.
     */
    public void setBookmarkName(String value) throws Exception { getFieldCodeCache().setArgument(BOOKMARK_NAME_INDEX, value); }

    /**
     * Gets whether to prevent fields in the included document from being updated.
     *
     * @return Whether to prevent fields in the included document from being updated.
     */
    public boolean getLockFields() { return getFieldCodeCache().hasSwitch(LOCK_FIELDS_SWITCH); }
    /**
     * Sets whether to prevent fields in the included document from being updated.
     *
     * @param value Whether to prevent fields in the included document from being updated.
     */
    public void setLockFields(boolean value) throws Exception { getFieldCodeCache().setSwitch(LOCK_FIELDS_SWITCH, value); }

    /**
     * Gets the name of the text converter for the format of the included file.
     *
     * @return The name of the text converter for the format of the included file.
     */
    public String getTextConverter() { return getFieldCodeCache().getSwitchArgumentAsString(TEXT_CONVERTER_SWITCH); }
    /**
     * Sets the name of the text converter for the format of the included file.
     *
     * @param value The name of the text converter for the format of the included file.
     */
    public void setTextConverter(String value) throws Exception { getFieldCodeCache().setSwitch(TEXT_CONVERTER_SWITCH, value); }

    /**
     * Gets the namespace mappings for XPath queries.
     *
     * @return The namespace mappings for XPath queries.
     */
    public String getNamespaceMappings() { return getFieldCodeCache().getSwitchArgumentAsString(NAMESPACE_MAPPINGS_SWITCH); }
    /**
     * Sets the namespace mappings for XPath queries.
     *
     * @param value The namespace mappings for XPath queries.
     */
    public void setNamespaceMappings(String value) throws Exception { getFieldCodeCache().setSwitch(NAMESPACE_MAPPINGS_SWITCH, value); }

    /**
     * Gets the location of XSL Transformation to format XML data.
     *
     * @return The location of XSL Transformation to format XML data.
     */
    public String getXslTransformation() { return getFieldCodeCache().getSwitchArgumentAsString(XSL_TRANSFORMATION_SWITCH); }
    /**
     * Sets the location of XSL Transformation to format XML data.
     *
     * @param value The location of XSL Transformation to format XML data.
     */
    public void setXslTransformation(String value) throws Exception { getFieldCodeCache().setSwitch(XSL_TRANSFORMATION_SWITCH, value); }

    /**
     * Gets XPath for the desired portion of the XML file.
     *
     * @return XPath for the desired portion of the XML file.
     */
    public String getXPath() { return getFieldCodeCache().getSwitchArgumentAsString(X_PATH_SWITCH); }
    /**
     * Sets XPath for the desired portion of the XML file.
     *
     * @param value XPath for the desired portion of the XML file.
     */
    public void setXPath(String value) throws Exception { getFieldCodeCache().setSwitch(X_PATH_SWITCH, value); }

    /**
     * Gets the encoding applied to the data within the referenced file.
     *
     * @return The encoding applied to the data within the referenced file.
     */
    public String getEncoding() { return getFieldCodeCache().getSwitchArgumentAsString(ENCODING_SWITCH); }
    /**
     * Sets the encoding applied to the data within the referenced file.
     *
     * @param value The encoding applied to the data within the referenced file.
     */
    public void setEncoding(String value) throws Exception { getFieldCodeCache().setSwitch(ENCODING_SWITCH, value); }

    /**
     * Gets the MIME type of the referenced file.
     *
     * @return The MIME type of the referenced file.
     */
    public String getMimeType() { return getFieldCodeCache().getSwitchArgumentAsString(MIME_TYPE_SWITCH); }
    /**
     * Sets the MIME type of the referenced file.
     *
     * @param value The MIME type of the referenced file.
     */
    public void setMimeType(String value) throws Exception { getFieldCodeCache().setSwitch(MIME_TYPE_SWITCH, value); }

    //JAVA-deleted Namesake Explicit Interface Implementation property:
    //String IFieldIncludeTextCode.SourceFullName

    //JAVA-deleted Namesake Explicit Interface Implementation property:
    //String IFieldIncludeTextCode.BookmarkName

    //JAVA-deleted Namesake Explicit Interface Implementation property:
    //boolean IFieldIncludeTextCode.LockFields

    //JAVA-deleted Namesake Explicit Interface Implementation property:
    //String IFieldIncludeTextCode.NamespaceMappings

    //JAVA-deleted Namesake Explicit Interface Implementation property:
    //String IFieldIncludeTextCode.XPath

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public int /*IFieldIncludeTextCode.*/getSourceFullNameArgumentIndex() { return SOURCE_FULL_NAME_ARGUMENT_INDEX; }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*FieldSwitchType*/int /*IFieldCodeTokenInfoProvider.*/getSwitchType(String switchName)
    {
        // DV It is interesting that ECMA has two more switches specified, \e and \m, but they seem to be not recognized
        // in Word and are never mentioned anywhere else.
        switch (gStringSwitchMap.of(switchName))
        {
            case /*LOCK_FIELDS_SWITCH*/0:
                {
                    return FieldSwitchType.FLAG;
                }
            case /*TEXT_CONVERTER_SWITCH*/1:
            case /*ENCODING_SWITCH*/2:
            case /*MIME_TYPE_SWITCH*/3:
            case /*NAMESPACE_MAPPINGS_SWITCH*/4:
            case /*XSL_TRANSFORMATION_SWITCH*/5:
            case /*X_PATH_SWITCH*/6:
                {
                    return FieldSwitchType.HAS_ARGUMENT;
                }
            default:
                {
                    return FieldSwitchType.UNKNOWN;
                }
        }
    }

    private static final int SOURCE_FULL_NAME_ARGUMENT_INDEX = 0;
    private static final int BOOKMARK_NAME_INDEX = 1;

    private static final String LOCK_FIELDS_SWITCH = "\\!";
    private static final String TEXT_CONVERTER_SWITCH = "\\c";
    private static final String ENCODING_SWITCH = "\\e";
    private static final String MIME_TYPE_SWITCH = "\\m";
    private static final String NAMESPACE_MAPPINGS_SWITCH = "\\n";
    private static final String XSL_TRANSFORMATION_SWITCH = "\\t";
    private static final String X_PATH_SWITCH = "\\x";

	//JAVA-added for string switch emulation
	private static final StringSwitchMap gStringSwitchMap = new StringSwitchMap
	(
		"\\!",
		"\\c",
		"\\e",
		"\\m",
		"\\n",
		"\\t",
		"\\x"
	);

}

