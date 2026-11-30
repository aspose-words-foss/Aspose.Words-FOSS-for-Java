// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 15/07/2011 by Dmitry Matveenko

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.NumberFormattingOptions;
import com.aspose.NumberFormattingOptionsUtil;
import com.aspose.ms.System.Globalization.msCultureInfo;
import com.aspose.ArgumentUtil;


/**
 * Represents options to control field handling in a document.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-fields/">
 * Working with Fields
 * </a>
 *  documentation article.
 * </p>
 */
public final class FieldOptions
{
    /// <summary>
    /// The default constructor is internal.
    /// There is no point in creating FieldOptions instance for a public API user: Document.FieldOptions is read-only.
    /// </summary>
    FieldOptions(Document document)
    {
        mDocument = document;
    }

    /**
     * Specifies what culture to use to format the field result.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * By default, the culture of the current thread is used.
     * </p>
     * <p>
     * The setting affects only date/time fields with \\@ format switch.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.FieldUpdateCultureSource} constants.
     */
    public /*FieldUpdateCultureSource*/int getFieldUpdateCultureSource() { return mFieldUpdateCultureSource; };
    /**
     * Specifies what culture to use to format the field result.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * By default, the culture of the current thread is used.
     * </p>
     * <p>
     * The setting affects only date/time fields with \\@ format switch.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.FieldUpdateCultureSource} constants.
     */
    public void setFieldUpdateCultureSource(/*FieldUpdateCultureSource*/int value) { mFieldUpdateCultureSource = value; };

    private /*FieldUpdateCultureSource*/int mFieldUpdateCultureSource;

    /**
     * Gets a provider that returns a culture object specific for each particular field.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The provider is requested when the value of {@link com.aspose.words.FieldOptions#getFieldUpdateCultureSource()} / {@link com.aspose.words.FieldOptions#setFieldUpdateCultureSource(int)} is {@link com.aspose.words.FieldUpdateCultureSource#FIELD_CODE}.
     * </p>
     * <p>
     * If the provider is present, then the culture object it returns is used for the field update. Otherwise, a system culture is used.
     * </p>
     * </p>
     *
     * @return A provider that returns a culture object specific for each particular field.
     */
    public IFieldUpdateCultureProvider getFieldUpdateCultureProvider() { return mFieldUpdateCultureProvider; };
    /**
     * Sets a provider that returns a culture object specific for each particular field.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The provider is requested when the value of {@link com.aspose.words.FieldOptions#getFieldUpdateCultureSource()} / {@link com.aspose.words.FieldOptions#setFieldUpdateCultureSource(int)} is {@link com.aspose.words.FieldUpdateCultureSource#FIELD_CODE}.
     * </p>
     * <p>
     * If the provider is present, then the culture object it returns is used for the field update. Otherwise, a system culture is used.
     * </p>
     * </p>
     *
     * @param value A provider that returns a culture object specific for each particular field.
     */
    public void setFieldUpdateCultureProvider(IFieldUpdateCultureProvider value) { mFieldUpdateCultureProvider = value; };

    private IFieldUpdateCultureProvider mFieldUpdateCultureProvider;

    /**
     * Gets the value indicating whether bidirectional text is fully supported during field update or not.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@code true}, additional steps are performed to produce Right-To-Left language (i.e. Arabic or Hebrew) compatible field result during its update.
     * </p>
     * <p>
     * When this property is set to {@code false} and Right-To-Left language is used, correctness of field result after its update is not guaranteed.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The value indicating whether bidirectional text is fully supported during field update or not.
     */
    public boolean isBidiTextSupportedOnUpdate() { return mIsBidiTextSupportedOnUpdate; };
    /**
     * Sets the value indicating whether bidirectional text is fully supported during field update or not.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@code true}, additional steps are performed to produce Right-To-Left language (i.e. Arabic or Hebrew) compatible field result during its update.
     * </p>
     * <p>
     * When this property is set to {@code false} and Right-To-Left language is used, correctness of field result after its update is not guaranteed.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The value indicating whether bidirectional text is fully supported during field update or not.
     */
    public void isBidiTextSupportedOnUpdate(boolean value) { mIsBidiTextSupportedOnUpdate = value; };

    private boolean mIsBidiTextSupportedOnUpdate;

    /**
     * Gets the respondent to user prompts during field update.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If the value of this property is set to {@code null}, the fields that require user response on prompting (such as {@link com.aspose.words.FieldAsk} or {@link com.aspose.words.FieldFillIn}) are not updated.
     * </p>
     * <p>
     * The default value is {@code null}.
     * </p>
     * </p>
     *
     * @return The respondent to user prompts during field update.
     */
    public IFieldUserPromptRespondent getUserPromptRespondent() { return mUserPromptRespondent; };
    /**
     * Sets the respondent to user prompts during field update.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If the value of this property is set to {@code null}, the fields that require user response on prompting (such as {@link com.aspose.words.FieldAsk} or {@link com.aspose.words.FieldFillIn}) are not updated.
     * </p>
     * <p>
     * The default value is {@code null}.
     * </p>
     * </p>
     *
     * @param value The respondent to user prompts during field update.
     */
    public void setUserPromptRespondent(IFieldUserPromptRespondent value) { mUserPromptRespondent = value; };

    private IFieldUserPromptRespondent mUserPromptRespondent;

    /**
     * Gets the field comparison expressions evaluator.
     *
     * @see com.aspose.words.IComparisonExpressionEvaluator
     * @return The field comparison expressions evaluator.
     */
    public IComparisonExpressionEvaluator getComparisonExpressionEvaluator() { return mComparisonExpressionEvaluator; };
    /**
     * Sets the field comparison expressions evaluator.
     *
     * @see com.aspose.words.IComparisonExpressionEvaluator
     * @param value The field comparison expressions evaluator.
     */
    public void setComparisonExpressionEvaluator(IComparisonExpressionEvaluator value) { mComparisonExpressionEvaluator = value; };

    private IComparisonExpressionEvaluator mComparisonExpressionEvaluator;

    /**
     * Gets default document author's name. If author's name is already specified in built-in document properties, this option is not considered.
     *
     * @return Default document author's name.
     */
    public String getDefaultDocumentAuthor() { return mDefaultDocumentAuthor; };
    /**
     * Sets default document author's name. If author's name is already specified in built-in document properties, this option is not considered.
     *
     * @param value Default document author's name.
     */
    public void setDefaultDocumentAuthor(String value) { mDefaultDocumentAuthor = value; };

    private String mDefaultDocumentAuthor;

    /**
     * Gets custom style separator for the \t switch in {@link com.aspose.words.FieldToc} field.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * By default, custom styles defined by the \t switch in the {@link com.aspose.words.FieldToc} field are separated by a delimiter taken from the current culture. This property overrides that behaviour by specifying a user defined delimiter.
     * </p>
     *
     * @return Custom style separator for the \t switch in {@link com.aspose.words.FieldToc} field.
     */
    public String getCustomTocStyleSeparator() { return mCustomTocStyleSeparator; };
    /**
     * Sets custom style separator for the \t switch in {@link com.aspose.words.FieldToc} field.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * By default, custom styles defined by the \t switch in the {@link com.aspose.words.FieldToc} field are separated by a delimiter taken from the current culture. This property overrides that behaviour by specifying a user defined delimiter.
     * </p>
     *
     * @param value Custom style separator for the \t switch in {@link com.aspose.words.FieldToc} field.
     */
    public void setCustomTocStyleSeparator(String value) { mCustomTocStyleSeparator = value; };

    private String mCustomTocStyleSeparator;

    /**
     * Gets the value indicating whether legacy (early than AW 13.10) number format for fields is enabled or not.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@code true}, template symbol "#" worked as in .net: Replaces the pound sign with the corresponding digit if one is present; otherwise, no symbols appears in the result string.
     * </p>
     * <p>
     * When this property is set to {@code false}, template symbol "#" works as MS Word: This format item specifies the requisite numeric places to display in the result. If the result does not include a digit in that place, MS Word displays a space. For example, { = 9 + 6 \# $### } displays $ 15.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The value indicating whether legacy (early than AW 13.10) number format for fields is enabled or not.
     */
    public boolean getLegacyNumberFormat() { return mLegacyNumberFormat; };
    /**
     * Sets the value indicating whether legacy (early than AW 13.10) number format for fields is enabled or not.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@code true}, template symbol "#" worked as in .net: Replaces the pound sign with the corresponding digit if one is present; otherwise, no symbols appears in the result string.
     * </p>
     * <p>
     * When this property is set to {@code false}, template symbol "#" works as MS Word: This format item specifies the requisite numeric places to display in the result. If the result does not include a digit in that place, MS Word displays a space. For example, { = 9 + 6 \# $### } displays $ 15.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The value indicating whether legacy (early than AW 13.10) number format for fields is enabled or not.
     */
    public void setLegacyNumberFormat(boolean value) { mLegacyNumberFormat = value; };

    private boolean mLegacyNumberFormat;

    /**
     * Gets the value indicating that number format is parsed using invariant culture or not
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@code true}, number format is taken from an invariant culture.
     * </p>
     * <p>
     * When this property is set to {@code false}, number format is taken from the current thread's culture.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @return The value indicating that number format is parsed using invariant culture or not
     */
    public boolean getUseInvariantCultureNumberFormat() { return mUseInvariantCultureNumberFormat; };
    /**
     * Sets the value indicating that number format is parsed using invariant culture or not
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@code true}, number format is taken from an invariant culture.
     * </p>
     * <p>
     * When this property is set to {@code false}, number format is taken from the current thread's culture.
     * </p>
     * <p>
     * The default value is {@code false}.
     * </p>
     * </p>
     *
     * @param value The value indicating that number format is parsed using invariant culture or not
     */
    public void setUseInvariantCultureNumberFormat(boolean value) { mUseInvariantCultureNumberFormat = value; };

    private boolean mUseInvariantCultureNumberFormat;

    /*NumberFormattingOptions*/int getNumberFormattingOptions()
    {
        /*NumberFormattingOptions*/int options = NumberFormattingOptions.DEFAULT;
        options = NumberFormattingOptionsUtil.withLegacyNumberFormat(options, getLegacyNumberFormat());
        options = NumberFormattingOptionsUtil.withFormatIsInInvariantCulture(options, getUseInvariantCultureNumberFormat());
        return options;
    }

    /**
     * Gets or set custom barcode generator.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Custom barcode generator should implement public interface {@link com.aspose.words.IBarcodeGenerator}.
     * </p>
     *
     * @return Or set custom barcode generator.
     */
    public IBarcodeGenerator getBarcodeGenerator() { return mBarcodeGenerator; };
    /**
     * Gets or set custom barcode generator.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Custom barcode generator should implement public interface {@link com.aspose.words.IBarcodeGenerator}.
     * </p>
     *
     * @param value Or set custom barcode generator.
     */
    public void setBarcodeGenerator(IBarcodeGenerator value) { mBarcodeGenerator = value; };

    private IBarcodeGenerator mBarcodeGenerator;

    /**
     * Gets a provider that returns a query result for the {@link com.aspose.words.FieldDatabase} field.
     *
     * @return A provider that returns a query result for the {@link com.aspose.words.FieldDatabase} field.
     */
    public IFieldDatabaseProvider getFieldDatabaseProvider() { return mFieldDatabaseProvider; };
    /**
     * Sets a provider that returns a query result for the {@link com.aspose.words.FieldDatabase} field.
     *
     * @param value A provider that returns a query result for the {@link com.aspose.words.FieldDatabase} field.
     */
    public void setFieldDatabaseProvider(IFieldDatabaseProvider value) { mFieldDatabaseProvider = value; };

    private IFieldDatabaseProvider mFieldDatabaseProvider;

    /**
     * Gets a provider that returns a bibliography style for the {@link com.aspose.words.FieldBibliography} and {@link com.aspose.words.FieldCitation} fields.
     *
     * @return A provider that returns a bibliography style for the {@link com.aspose.words.FieldBibliography} and {@link com.aspose.words.FieldCitation} fields.
     */
    public IBibliographyStylesProvider getBibliographyStylesProvider() { return mBibliographyStylesProvider; };
    /**
     * Sets a provider that returns a bibliography style for the {@link com.aspose.words.FieldBibliography} and {@link com.aspose.words.FieldCitation} fields.
     *
     * @param value A provider that returns a bibliography style for the {@link com.aspose.words.FieldBibliography} and {@link com.aspose.words.FieldCitation} fields.
     */
    public void setBibliographyStylesProvider(IBibliographyStylesProvider value) { mBibliographyStylesProvider = value; };

    private IBibliographyStylesProvider mBibliographyStylesProvider;

    /// <summary>
    /// Gets or sets the culture to preprocess field values.
    /// </summary>
    /// <remarks>
    /// <p>Currently this property only affects value of the <see cref="FieldDocProperty"/> field.</p>
    /// <p>The default value is <c>null</c>. When this property is set to <c>null</c>, the <see cref="FieldDocProperty"/> field's value is preprocessed
    /// with the culture controlled by the <see cref="FieldUpdateCultureSource"/> property.</p>
    /// </remarks>
    //JAVA: property accessor is internalized
	msCultureInfo getPreProcessCultureInternal() { return mPreProcessCulture; };
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Gets the culture to preprocess field values.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * Currently this property only affects value of the {@link com.aspose.words.FieldDocProperty} field.
	 * </p>
	 * <p>
	 * The default value is {@code null}. When this property is set to {@code null}, the {@link com.aspose.words.FieldDocProperty} field's value is preprocessed with the culture controlled by the {@link com.aspose.words.FieldOptions#getFieldUpdateCultureSource()} / {@link com.aspose.words.FieldOptions#setFieldUpdateCultureSource(int)} property.
	 * </p>
	 * </p>
	 *
	 * @return The culture to preprocess field values.
	 */
	public com.aspose.words.net.System.Globalization.CultureInfo getPreProcessCulture() { return msCultureInfo.toJava(getPreProcessCultureInternal()); } //JAVA: property accessor is internalized
	void setPreProcessCultureInternal(msCultureInfo value) { mPreProcessCulture = value; };
	//JAVA-added public wrapper for internalized property accessor
	/**
	 * Sets the culture to preprocess field values.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * Currently this property only affects value of the {@link com.aspose.words.FieldDocProperty} field.
	 * </p>
	 * <p>
	 * The default value is {@code null}. When this property is set to {@code null}, the {@link com.aspose.words.FieldDocProperty} field's value is preprocessed with the culture controlled by the {@link com.aspose.words.FieldOptions#getFieldUpdateCultureSource()} / {@link com.aspose.words.FieldOptions#setFieldUpdateCultureSource(int)} property.
	 * </p>
	 * </p>
	 *
	 * @param value The culture to preprocess field values.
	 */
	public void setPreProcessCulture(com.aspose.words.net.System.Globalization.CultureInfo value) { setPreProcessCultureInternal(msCultureInfo.fromJava(value)); }

    private msCultureInfo mPreProcessCulture;

    /**
     * Gets the current user information.
     *
     * @return The current user information.
     */
    public UserInformation getCurrentUser() { return mCurrentUser; };
    /**
     * Sets the current user information.
     *
     * @param value The current user information.
     */
    public void setCurrentUser(UserInformation value) { mCurrentUser = value; };

    private UserInformation mCurrentUser;

    UserInformation getEffectiveUser() { return getCurrentUser() != null ? getCurrentUser() : UserInformation.getDefaultUser(); }

    /**
     * Gets the table of authorities categories.
     *
     * @return The table of authorities categories.
     */
    public ToaCategories getToaCategories() { return mToaCategories; };
    /**
     * Sets the table of authorities categories.
     *
     * @param value The table of authorities categories.
     */
    public void setToaCategories(ToaCategories value) { mToaCategories = value; };

    private ToaCategories mToaCategories;

    /**
     * Gets a {@link com.aspose.words.FieldOptions#getFieldIndexFormat()} / {@link com.aspose.words.FieldOptions#setFieldIndexFormat(int)} that represents the formatting for the {@link com.aspose.words.FieldIndex} fields in the document.
     *
     * @return A {@link com.aspose.words.FieldOptions#getFieldIndexFormat()} / {@link com.aspose.words.FieldOptions#setFieldIndexFormat(int)} that represents the formatting for the {@link com.aspose.words.FieldIndex} fields in the document. The returned value is one of {@link com.aspose.words.FieldIndexFormat} constants.
     */
    public /*FieldIndexFormat*/int getFieldIndexFormat() { return FieldIndexFormatApplier.identify(mDocument); }
    /**
     * Sets a {@link com.aspose.words.FieldOptions#getFieldIndexFormat()} / {@link com.aspose.words.FieldOptions#setFieldIndexFormat(int)} that represents the formatting for the {@link com.aspose.words.FieldIndex} fields in the document.
     *
     * @param value A {@link com.aspose.words.FieldOptions#getFieldIndexFormat()} / {@link com.aspose.words.FieldOptions#setFieldIndexFormat(int)} that represents the formatting for the {@link com.aspose.words.FieldIndex} fields in the document. The value must be one of {@link com.aspose.words.FieldIndexFormat} constants.
     */
    public void setFieldIndexFormat(/*FieldIndexFormat*/int value) { FieldIndexFormatApplier.apply(mDocument, value); }

    ToaCategories getEffectiveToaCategories() { return getToaCategories() != null ? getToaCategories() : ToaCategories.getDefaultCategories(); }

    /**
     * Gets the file name of the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property is used by the {@link com.aspose.words.FieldFileName} field with higher priority than the {@link com.aspose.words.Document#getOriginalFileName()} property.
     * </p>
     * </p>
     *
     * @return The file name of the document.
     */
    public String getFileName() { return mFileName; };
    /**
     * Sets the file name of the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property is used by the {@link com.aspose.words.FieldFileName} field with higher priority than the {@link com.aspose.words.Document#getOriginalFileName()} property.
     * </p>
     * </p>
     *
     * @param value The file name of the document.
     */
    public void setFileName(String value) { mFileName = value; };

    private String mFileName;

    /**
     * Gets the file name of the template used by the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property is used by the {@link com.aspose.words.FieldTemplate} field if the {@link com.aspose.words.Document#getAttachedTemplate()} / {@link com.aspose.words.Document#setAttachedTemplate(java.lang.String)} property is empty.
     * </p>
     * <p>
     * If this property is empty, the default template file name {@code Normal.dotm} is used.
     * </p>
     * </p>
     *
     * @return The file name of the template used by the document.
     */
    public String getTemplateName() { return mTemplateName; };
    /**
     * Sets the file name of the template used by the document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property is used by the {@link com.aspose.words.FieldTemplate} field if the {@link com.aspose.words.Document#getAttachedTemplate()} / {@link com.aspose.words.Document#setAttachedTemplate(java.lang.String)} property is empty.
     * </p>
     * <p>
     * If this property is empty, the default template file name {@code Normal.dotm} is used.
     * </p>
     * </p>
     *
     * @param value The file name of the template used by the document.
     */
    public void setTemplateName(String value) { mTemplateName = value; };

    private String mTemplateName;

    /**
     * Allows to control how the field result is formatted.
     *
     * @return The corresponding {@link com.aspose.words.IFieldResultFormatter} value.
     */
    public IFieldResultFormatter getResultFormatter() { return mResultFormatter; };
    /**
     * Allows to control how the field result is formatted.
     *
     * @param value The corresponding {@link com.aspose.words.IFieldResultFormatter} value.
     */
    public void setResultFormatter(IFieldResultFormatter value) { mResultFormatter = value; };

    private IFieldResultFormatter mResultFormatter;

    /**
     * Gets paths of MS Word built-in templates.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property is used by the {@link com.aspose.words.FieldAutoText} and {@link com.aspose.words.FieldGlossary} fields, if referenced auto text entry is not found in the {@link com.aspose.words.Document#getAttachedTemplate()} / {@link com.aspose.words.Document#setAttachedTemplate(java.lang.String)} template.
     * </p>
     * <p>
     * By default MS Word stores built-in templates in c:\Users\<username>\AppData\Roaming\Microsoft\Document Building Blocks\1033\16\Built-In Building Blocks.dotx and C:\Users\<username>\AppData\Roaming\Microsoft\Templates\Normal.dotm files.
     * </p>
     * </p>
     *
     * @return Paths of MS Word built-in templates.
     */
    
    public String[] getBuiltInTemplatesPaths() { return mBuiltInTemplatesPaths; }
    
    /**
     * Sets paths of MS Word built-in templates.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property is used by the {@link com.aspose.words.FieldAutoText} and {@link com.aspose.words.FieldGlossary} fields, if referenced auto text entry is not found in the {@link com.aspose.words.Document#getAttachedTemplate()} / {@link com.aspose.words.Document#setAttachedTemplate(java.lang.String)} template.
     * </p>
     * <p>
     * By default MS Word stores built-in templates in c:\Users\<username>\AppData\Roaming\Microsoft\Document Building Blocks\1033\16\Built-In Building Blocks.dotx and C:\Users\<username>\AppData\Roaming\Microsoft\Templates\Normal.dotm files.
     * </p>
     * </p>
     *
     * @param value Paths of MS Word built-in templates.
     */
    public void setBuiltInTemplatesPaths(String[] value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mBuiltInTemplatesPaths = value;
    }

    /**
     * Gets {@link com.aspose.words.IFieldUpdatingCallback} implementation
     *
     * @return {@link com.aspose.words.IFieldUpdatingCallback} implementation
     */
    public IFieldUpdatingCallback getFieldUpdatingCallback() { return mFieldUpdatingCallback; };
    /**
     * Sets {@link com.aspose.words.IFieldUpdatingCallback} implementation
     *
     * @param value {@link com.aspose.words.IFieldUpdatingCallback} implementation
     */
    public void setFieldUpdatingCallback(IFieldUpdatingCallback value) { mFieldUpdatingCallback = value; };

    private IFieldUpdatingCallback mFieldUpdatingCallback;

    /**
     * Gets {@link com.aspose.words.IFieldUpdatingProgressCallback} implementation.
     *
     * @return {@link com.aspose.words.IFieldUpdatingProgressCallback} implementation.
     */
    public IFieldUpdatingProgressCallback getFieldUpdatingProgressCallback() { return mFieldUpdatingProgressCallback; };
    /**
     * Sets {@link com.aspose.words.IFieldUpdatingProgressCallback} implementation.
     *
     * @param value {@link com.aspose.words.IFieldUpdatingProgressCallback} implementation.
     */
    public void setFieldUpdatingProgressCallback(IFieldUpdatingProgressCallback value) { mFieldUpdatingProgressCallback = value; };

    private IFieldUpdatingProgressCallback mFieldUpdatingProgressCallback;

    private String[] mBuiltInTemplatesPaths = new String[0];
    private /*final*/ Document mDocument;
}

