// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 05/07/2010 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.FileFormatCore;
import com.aspose.ms.System.IO.Path;
import java.util.TimeZone;
import com.aspose.ms.System.Threading.CurrentThread;


/**
 * This is an abstract base class for classes that allow the user to specify additional options when saving a document into a particular format.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/specify-save-options/">
 * Specify Save Options
 * </a>
 *  documentation article.
 * </p>
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * An instance of the {@link com.aspose.words.SaveOptions} class or any derived class is passed to the stream {@link com.aspose.words.Document#save(java.io.OutputStream, com.aspose.words.SaveOptions)} or string {@link com.aspose.words.Document#save(java.lang.String, com.aspose.words.SaveOptions)} overloads for the user to define custom options when saving a document.
 * </p>
 */
public abstract class SaveOptions
{
    /**
     */
    protected SaveOptions()
    {
    }

    /// <summary>
    /// Sets options we use for unit testing.
    /// </summary>
    /*virtual*/ void setTestMode()
    {
        isTestMode(true);
        // Pretty format makes it easier to visually compare differences with gold.
        setPrettyFormat(true);
        // Do not write generator name, otherwise all golds will have to change with every release.
        setExportGeneratorName(false);
        // Do not write rsid table in test mode to avoid accept too many golds.
        setWriteRsidTable(false);
        // Do not update lastprinted property in test mode to avoid accept too many golds.
        setUpdateLastPrintedProperty(false);
        // Do not use builtin theme in test mode to avoid accept too many golds (1K+).
        setSetBuiltInThemeIfNull(false);
        // Do not write w14:docId in test mode to avoid accept too many golds.
        setWriteW14DocId(false);
    }

    /// <summary>
    /// The property helps to branch production and test code.
    ///
    /// Some gold tests demand simplified repeatable output: fixed (not current) date, time, guid, etc.
    /// So we have to branch between test and production code in such cases: test brunch should initialize
    /// the field by fixed value, but production brunch - by the current, non-fixed one.
    ///
    /// But we can't do the branching using DEBUG or TEST preprocessor constants that wrap just few lines of code:
    /// this construction is non-autoportable and causes tricky bugs in java.
    ///
    /// Note: SetTestMode() sets the property to true. TestUtil.Save() sets the property to true too.
    /// </summary>
    boolean isTestMode() { return mIsTestMode; }; void isTestMode(boolean value) { mIsTestMode = value; };

    private boolean mIsTestMode;

    /**
     * Specifies the format in which the document will be saved if this save options object is used.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.SaveFormat} constants.
     */
    public abstract /*SaveFormat*/int getSaveFormat();
    /**
     * Specifies the format in which the document will be saved if this save options object is used.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.SaveFormat} constants.
     */
    public abstract void setSaveFormat(/*SaveFormat*/int value);

    /// <summary>
    /// When saving to HTML and document splitting is requested we need to slightly change logic:
    /// we allow unspecified file name or stream. So callback interface will give them on demand.
    /// </summary>
    /*virtual*/ boolean isMultipleMainPartsAllowed() { return false; }

    /// <summary>
    /// The property must return true if this is a flow document format. False if this is a fixed page (layout and rendering) format.
    /// Most or the formats are flow formats. So let's override in some derived classed for layout-oriented formats.
    /// </summary>
    /*virtual*/ boolean isFlowFormat() { return true; }

    /**
     * When {@code true}, causes the name and version of Aspose.Words to be embedded into produced files. Default value is {@code true}.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportGeneratorName() { return mExportGeneratorName; };
    /**
     * When {@code true}, causes the name and version of Aspose.Words to be embedded into produced files. Default value is {@code true}.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportGeneratorName(boolean value) { mExportGeneratorName = value; };

    private boolean mExportGeneratorName = true;

    /**
     * Specifies the folder for temporary files used when saving to a DOC or DOCX file. By default, this property is {@code null} and no temporary files are used.
     *
     * @throws java.lang.IndexOutOfBoundsException Throw if you are saving a very large document (thousands of pages) and/or processing many documents at the same time. The memory spike during saving can be significant enough to cause the exception.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When Aspose.Words saves a document, it needs to create temporary internal structures. By default, these internal structures are created in memory and the memory usage spikes for a short period while the document is being saved. When saving is complete, the memory is freed and reclaimed by the garbage collector.
     * </p>
     * <p>
     * Specifying a temporary folder using {@link com.aspose.words.SaveOptions#getTempFolder()} / {@link com.aspose.words.SaveOptions#setTempFolder(java.lang.String)} will cause Aspose.Words to keep the internal structures in temporary files instead of memory. It reduces the memory usage during saving, but will decrease the save performance.
     * </p>
     * <p>
     * The folder must exist and be writable, otherwise an exception will be thrown.
     * </p>
     * <p>
     * Aspose.Words automatically deletes all temporary files when saving is complete.
     * </p>
     * </p>
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getTempFolder() { return mTempFolder; };
    /**
     * Specifies the folder for temporary files used when saving to a DOC or DOCX file. By default, this property is {@code null} and no temporary files are used.
     *
     * @throws java.lang.IndexOutOfBoundsException Throw if you are saving a very large document (thousands of pages) and/or processing many documents at the same time. The memory spike during saving can be significant enough to cause the exception.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When Aspose.Words saves a document, it needs to create temporary internal structures. By default, these internal structures are created in memory and the memory usage spikes for a short period while the document is being saved. When saving is complete, the memory is freed and reclaimed by the garbage collector.
     * </p>
     * <p>
     * Specifying a temporary folder using {@link com.aspose.words.SaveOptions#getTempFolder()} / {@link com.aspose.words.SaveOptions#setTempFolder(java.lang.String)} will cause Aspose.Words to keep the internal structures in temporary files instead of memory. It reduces the memory usage during saving, but will decrease the save performance.
     * </p>
     * <p>
     * The folder must exist and be writable, otherwise an exception will be thrown.
     * </p>
     * <p>
     * Aspose.Words automatically deletes all temporary files when saving is complete.
     * </p>
     * </p>
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setTempFolder(String value) { mTempFolder = value; };

    private String mTempFolder;

    /**
     * Gets a value determining whether OLE controls presentation image will be updated.
     *
     * @return A value determining whether OLE controls presentation image will be updated.
     */
    public boolean getUpdateOleControlImages() { return mUpdateOleControlImages; };
    /**
     * Sets a value determining whether OLE controls presentation image will be updated.
     *
     * @param value A value determining whether OLE controls presentation image will be updated.
     */
    public void setUpdateOleControlImages(boolean value) { mUpdateOleControlImages = value; };

    private boolean mUpdateOleControlImages;

    /**
     * When {@code true}, pretty formats output where applicable. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Set to {@code true} to make HTML, MHTML, EPUB, WordML, RTF, DOCX and ODT output human readable. Useful for testing or debugging.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getPrettyFormat() { return mPrettyFormat; };
    /**
     * When {@code true}, pretty formats output where applicable. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Set to {@code true} to make HTML, MHTML, EPUB, WordML, RTF, DOCX and ODT output human readable. Useful for testing or debugging.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setPrettyFormat(boolean value) { mPrettyFormat = value; };

    private boolean mPrettyFormat;

    /**
     * Gets a value determining whether or not to use anti-aliasing for rendering.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}. When this value is set to {@code true} anti-aliasing is used for rendering.
     * </p>
     * <p>
     * This property is used when the document is exported to the following formats: {@link com.aspose.words.SaveFormat#TIFF}, {@link com.aspose.words.SaveFormat#PNG}, {@link com.aspose.words.SaveFormat#BMP}, {@link com.aspose.words.SaveFormat#JPEG}, {@link com.aspose.words.SaveFormat#EMF}. When the document is exported to the {@link com.aspose.words.SaveFormat#HTML}, {@link com.aspose.words.SaveFormat#MHTML}, {@link com.aspose.words.SaveFormat#EPUB}, {@link com.aspose.words.SaveFormat#AZW_3} or {@link com.aspose.words.SaveFormat#MOBI} formats this option is used for raster images.
     * </p>
     * </p>
     *
     * @return A value determining whether or not to use anti-aliasing for rendering.
     */
    public boolean getUseAntiAliasing() { return mUseAntiAliasing; };
    /**
     * Sets a value determining whether or not to use anti-aliasing for rendering.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is {@code false}. When this value is set to {@code true} anti-aliasing is used for rendering.
     * </p>
     * <p>
     * This property is used when the document is exported to the following formats: {@link com.aspose.words.SaveFormat#TIFF}, {@link com.aspose.words.SaveFormat#PNG}, {@link com.aspose.words.SaveFormat#BMP}, {@link com.aspose.words.SaveFormat#JPEG}, {@link com.aspose.words.SaveFormat#EMF}. When the document is exported to the {@link com.aspose.words.SaveFormat#HTML}, {@link com.aspose.words.SaveFormat#MHTML}, {@link com.aspose.words.SaveFormat#EPUB}, {@link com.aspose.words.SaveFormat#AZW_3} or {@link com.aspose.words.SaveFormat#MOBI} formats this option is used for raster images.
     * </p>
     * </p>
     *
     * @param value A value determining whether or not to use anti-aliasing for rendering.
     */
    public void setUseAntiAliasing(boolean value) { mUseAntiAliasing = value; };

    private boolean mUseAntiAliasing;

    /**
     * Gets a value determining whether or not to use high quality (i.e. slow) rendering algorithms.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@code false}.
     * <p>
     * This property is used when the document is exported to image formats: {@link com.aspose.words.SaveFormat#TIFF}, {@link com.aspose.words.SaveFormat#PNG}, {@link com.aspose.words.SaveFormat#BMP}, {@link com.aspose.words.SaveFormat#JPEG}, {@link com.aspose.words.SaveFormat#EMF}.
     * </p>
     * </p>
     *
     * @return A value determining whether or not to use high quality (i.e.
     */
    public boolean getUseHighQualityRendering() { return mUseHighQualityRendering; };
    /**
     * Sets a value determining whether or not to use high quality (i.e. slow) rendering algorithms.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@code false}.
     * <p>
     * This property is used when the document is exported to image formats: {@link com.aspose.words.SaveFormat#TIFF}, {@link com.aspose.words.SaveFormat#PNG}, {@link com.aspose.words.SaveFormat#BMP}, {@link com.aspose.words.SaveFormat#JPEG}, {@link com.aspose.words.SaveFormat#EMF}.
     * </p>
     * </p>
     *
     * @param value A value determining whether or not to use high quality (i.e.
     */
    public void setUseHighQualityRendering(boolean value) { mUseHighQualityRendering = value; };

    private boolean mUseHighQualityRendering = false;

    /**
     * Gets a value determining how DrawingML shapes are rendered.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.DmlRenderingMode#FALLBACK}.
     * <p>
     * This property is used when the document is exported to fixed page formats.
     * </p>
     * </p>
     *
     * @return A value determining how DrawingML shapes are rendered. The returned value is one of {@link com.aspose.words.DmlRenderingMode} constants.
     */
    public /*DmlRenderingMode*/int getDmlRenderingMode() { return mDmlRenderingMode; }
    /**
     * Sets a value determining how DrawingML shapes are rendered.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.DmlRenderingMode#FALLBACK}.
     * <p>
     * This property is used when the document is exported to fixed page formats.
     * </p>
     * </p>
     *
     * @param value A value determining how DrawingML shapes are rendered. The value must be one of {@link com.aspose.words.DmlRenderingMode} constants.
     */
    public void setDmlRenderingMode(/*DmlRenderingMode*/int value) { mDmlRenderingMode = value; }
    private /*DmlRenderingMode*/int mDmlRenderingMode = DmlRenderingMode.DRAWING_ML;

    /**
     * Gets a value determining how DrawingML effects are rendered.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.DmlEffectsRenderingMode#SIMPLIFIED}.
     * <p>
     * This property is used when the document is exported to fixed page formats.
     * </p>
     * </p>
     *
     * @return A value determining how DrawingML effects are rendered. The returned value is one of {@link com.aspose.words.DmlEffectsRenderingMode} constants.
     */
    public /*virtual*/ /*DmlEffectsRenderingMode*/int getDmlEffectsRenderingMode() { return mDmlEffectsRenderingMode; }
    /**
     * Sets a value determining how DrawingML effects are rendered.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.DmlEffectsRenderingMode#SIMPLIFIED}.
     * <p>
     * This property is used when the document is exported to fixed page formats.
     * </p>
     * </p>
     *
     * @param value A value determining how DrawingML effects are rendered. The value must be one of {@link com.aspose.words.DmlEffectsRenderingMode} constants.
     */
    public /*virtual*/ void setDmlEffectsRenderingMode(/*DmlEffectsRenderingMode*/int value) { mDmlEffectsRenderingMode = value; }
    private /*DmlEffectsRenderingMode*/int mDmlEffectsRenderingMode = DmlEffectsRenderingMode.SIMPLIFIED;

    /**
     * Gets a value determining how ink (InkML) objects are rendered.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.ImlRenderingMode#INK_ML}.
     * <p>
     * This property is used when the document is exported to fixed page formats.
     * </p>
     * </p>
     *
     * @return A value determining how ink (InkML) objects are rendered. The returned value is one of {@link com.aspose.words.ImlRenderingMode} constants.
     */
    public /*ImlRenderingMode*/int getImlRenderingMode() { return mImlRenderingMode; }
    /**
     * Sets a value determining how ink (InkML) objects are rendered.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.ImlRenderingMode#INK_ML}.
     * <p>
     * This property is used when the document is exported to fixed page formats.
     * </p>
     * </p>
     *
     * @param value A value determining how ink (InkML) objects are rendered. The value must be one of {@link com.aspose.words.ImlRenderingMode} constants.
     */
    public void setImlRenderingMode(/*ImlRenderingMode*/int value) { mImlRenderingMode = value; }
    private /*ImlRenderingMode*/int mImlRenderingMode = ImlRenderingMode.INK_ML;

    /**
     * Gets path to default template (including filename). Default value for this property is <b>empty string</b>.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If specified, this path is used to load template when {@link com.aspose.words.Document#getAutomaticallyUpdateStyles()} / {@link com.aspose.words.Document#setAutomaticallyUpdateStyles(boolean)} is {@code true}, but {@link com.aspose.words.Document#getAttachedTemplate()} / {@link com.aspose.words.Document#setAttachedTemplate(java.lang.String)} is empty.
     * </p>
     *
     * @return Path to default template (including filename).
     */
    public String getDefaultTemplate() { return mDefaultTemplate; }
    /**
     * Sets path to default template (including filename). Default value for this property is <b>empty string</b>.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * If specified, this path is used to load template when {@link com.aspose.words.Document#getAutomaticallyUpdateStyles()} / {@link com.aspose.words.Document#setAutomaticallyUpdateStyles(boolean)} is {@code true}, but {@link com.aspose.words.Document#getAttachedTemplate()} / {@link com.aspose.words.Document#setAttachedTemplate(java.lang.String)} is empty.
     * </p>
     *
     * @param value Path to default template (including filename).
     */
    public void setDefaultTemplate(String value) { mDefaultTemplate = value; }
    private String mDefaultTemplate = "";

    /**
     * Gets a value determining if fields of certain types should be updated before saving the document to a fixed page format. Default value for this property is {@code true}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Allows to specify whether to mimic or not MS Word behavior.
     * </p>
     *
     * @return A value determining if fields of certain types should be updated before saving the document to a fixed page format.
     */
    public boolean getUpdateFields() { return mUpdateFields; };
    /**
     * Sets a value determining if fields of certain types should be updated before saving the document to a fixed page format. Default value for this property is {@code true}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Allows to specify whether to mimic or not MS Word behavior.
     * </p>
     *
     * @param value A value determining if fields of certain types should be updated before saving the document to a fixed page format.
     */
    public void setUpdateFields(boolean value) { mUpdateFields = value; };

    private boolean mUpdateFields = true;

    /**
     * Gets a value determining whether the {@link com.aspose.words.BuiltInDocumentProperties#getLastSavedTime()} / {@link com.aspose.words.BuiltInDocumentProperties#setLastSavedTime(java.util.Date)} property is updated before saving.
     *
     * @return A value determining whether the {@link com.aspose.words.BuiltInDocumentProperties#getLastSavedTime()} / {@link com.aspose.words.BuiltInDocumentProperties#setLastSavedTime(java.util.Date)} property is updated before saving.
     */
    public boolean getUpdateLastSavedTimeProperty() { return mUpdateLastSavedTimeProperty; };
    /**
     * Sets a value determining whether the {@link com.aspose.words.BuiltInDocumentProperties#getLastSavedTime()} / {@link com.aspose.words.BuiltInDocumentProperties#setLastSavedTime(java.util.Date)} property is updated before saving.
     *
     * @param value A value determining whether the {@link com.aspose.words.BuiltInDocumentProperties#getLastSavedTime()} / {@link com.aspose.words.BuiltInDocumentProperties#setLastSavedTime(java.util.Date)} property is updated before saving.
     */
    public void setUpdateLastSavedTimeProperty(boolean value) { mUpdateLastSavedTimeProperty = value; };

    private boolean mUpdateLastSavedTimeProperty;

    /**
     * Gets a value determining whether the {@link com.aspose.words.BuiltInDocumentProperties#getLastPrinted()} / {@link com.aspose.words.BuiltInDocumentProperties#setLastPrinted(java.util.Date)} property is updated before saving.
     *
     * @return A value determining whether the {@link com.aspose.words.BuiltInDocumentProperties#getLastPrinted()} / {@link com.aspose.words.BuiltInDocumentProperties#setLastPrinted(java.util.Date)} property is updated before saving.
     */
    public boolean getUpdateLastPrintedProperty() { return mUpdateLastPrintedProperty; };
    /**
     * Sets a value determining whether the {@link com.aspose.words.BuiltInDocumentProperties#getLastPrinted()} / {@link com.aspose.words.BuiltInDocumentProperties#setLastPrinted(java.util.Date)} property is updated before saving.
     *
     * @param value A value determining whether the {@link com.aspose.words.BuiltInDocumentProperties#getLastPrinted()} / {@link com.aspose.words.BuiltInDocumentProperties#setLastPrinted(java.util.Date)} property is updated before saving.
     */
    public void setUpdateLastPrintedProperty(boolean value) { mUpdateLastPrintedProperty = value; };

    private boolean mUpdateLastPrintedProperty;

    /**
     * Gets a value determining whether the {@link com.aspose.words.BuiltInDocumentProperties#getCreatedTime()} / {@link com.aspose.words.BuiltInDocumentProperties#setCreatedTime(java.util.Date)} property is updated before saving. Default value is {@code false};
     *
     * @return A value determining whether the {@link com.aspose.words.BuiltInDocumentProperties#getCreatedTime()} / {@link com.aspose.words.BuiltInDocumentProperties#setCreatedTime(java.util.Date)} property is updated before saving.
     */
    public boolean getUpdateCreatedTimeProperty() { return mUpdateCreatedTimeProperty; };
    /**
     * Sets a value determining whether the {@link com.aspose.words.BuiltInDocumentProperties#getCreatedTime()} / {@link com.aspose.words.BuiltInDocumentProperties#setCreatedTime(java.util.Date)} property is updated before saving. Default value is {@code false};
     *
     * @param value A value determining whether the {@link com.aspose.words.BuiltInDocumentProperties#getCreatedTime()} / {@link com.aspose.words.BuiltInDocumentProperties#setCreatedTime(java.util.Date)} property is updated before saving.
     */
    public void setUpdateCreatedTimeProperty(boolean value) { mUpdateCreatedTimeProperty = value; };

    private boolean mUpdateCreatedTimeProperty = false;

    /**
     * Gets value determining if memory optimization should be performed before saving the document. Default value for this property is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Setting this option to {@code true} can significantly decrease memory consumption while saving large documents at the cost of slower saving time.
     * </p>
     *
     * @return Value determining if memory optimization should be performed before saving the document.
     */
    public boolean getMemoryOptimization() { return mMemoryOptimization; };
    /**
     * Sets value determining if memory optimization should be performed before saving the document. Default value for this property is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Setting this option to {@code true} can significantly decrease memory consumption while saving large documents at the cost of slower saving time.
     * </p>
     *
     * @param value Value determining if memory optimization should be performed before saving the document.
     */
    public void setMemoryOptimization(boolean value) { mMemoryOptimization = value; };

    private boolean mMemoryOptimization = false;

    /**
     * Determines whether the font attributes will be changed according to the character code being used.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getUpdateAmbiguousTextFont() { return mUpdateAmbiguousTextFont; };
    /**
     * Determines whether the font attributes will be changed according to the character code being used.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setUpdateAmbiguousTextFont(boolean value) { mUpdateAmbiguousTextFont = value; };

    private boolean mUpdateAmbiguousTextFont = false;

    /**
     * <overloads>
     * Creates a save options object of a correct class.
     * </overloads>
     * Creates a save options object of a class suitable for the specified save format.
     *
     * @param saveFormat The save format for which to create a save options object. The value must be one of {@link com.aspose.words.SaveFormat} constants.
     * @return An object of a class that derives from {@link com.aspose.words.SaveOptions}.
     */
    public static SaveOptions createSaveOptions(/*SaveFormat*/int saveFormat)
    {
        switch (saveFormat)
        {
            case SaveFormat.DOC:
            case SaveFormat.DOT:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.DOCX:
            case SaveFormat.DOCM:
            case SaveFormat.DOTX:
            case SaveFormat.DOTM:
            case SaveFormat.FLAT_OPC:
            case SaveFormat.FLAT_OPC_MACRO_ENABLED:
            case SaveFormat.FLAT_OPC_TEMPLATE:
            case SaveFormat.FLAT_OPC_TEMPLATE_MACRO_ENABLED:
                return new OoxmlSaveOptions(saveFormat);
            case SaveFormat.RTF:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.WORD_ML:
                return new WordML2003SaveOptions();
            case SaveFormat.PDF:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.PS:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.PCL:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.XPS:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.OPEN_XPS:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.XAML_FIXED:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.SVG:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.HTML_FIXED:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.HTML:
            case SaveFormat.MHTML:
            case SaveFormat.EPUB:
            case SaveFormat.AZW_3:
            case SaveFormat.MOBI:
                return new HtmlSaveOptions(saveFormat);
            case SaveFormat.ODT:
            case SaveFormat.OTT:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.TEXT:
                return new TxtSaveOptions();
            case SaveFormat.XAML_FLOW:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.XAML_FLOW_PACK:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.MARKDOWN:
                return new MarkdownSaveOptions();
            case SaveFormat.EMF:
            case SaveFormat.TIFF:
            case SaveFormat.PNG:
            case SaveFormat.BMP:
            case SaveFormat.JPEG:
            case SaveFormat.GIF:
            case SaveFormat.EPS:
            case SaveFormat.WEB_P:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.XLSX:
                throw new UnsupportedOperationException("FOSS");
            case SaveFormat.DOCLING:
                throw new UnsupportedOperationException("FOSS");

            default:
                throw new IllegalArgumentException("Invalid save format requested.");
        }
    }

    /**
     * Creates a save options object of a class suitable for the file extension specified in the given file name.
     *
     * @param fileName The extension of this file name determines the class of the save options object to create.
     * @return An object of a class that derives from {@link com.aspose.words.SaveOptions}.
     */
    public static SaveOptions createSaveOptions(String fileName) throws Exception
    {
        // Internal methods are used instead of FileFormatUtil.ExtensionToSaveFormat
        // to get SaveFormat.Unknown instead of an exception.
        return createSaveOptions(FileFormatUtil.toSaveFormat(FileFormatCore.fromExt(Path.getExtension(fileName))));
    }

    /**
     * Gets a value determining how 3D effects are rendered.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.Dml3DEffectsRenderingMode#BASIC}.
     * </p>
     *
     * @return A value determining how 3D effects are rendered. The returned value is one of {@link com.aspose.words.Dml3DEffectsRenderingMode} constants.
     */
    public /*Dml3DEffectsRenderingMode*/int getDml3DEffectsRenderingMode() { return mDml3DEffectsRenderingMode; }
    /**
     * Sets a value determining how 3D effects are rendered.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * The default value is {@link com.aspose.words.Dml3DEffectsRenderingMode#BASIC}.
     * </p>
     *
     * @param value A value determining how 3D effects are rendered. The value must be one of {@link com.aspose.words.Dml3DEffectsRenderingMode} constants.
     */
    public void setDml3DEffectsRenderingMode(/*Dml3DEffectsRenderingMode*/int value) { mDml3DEffectsRenderingMode = value; }
    private /*Dml3DEffectsRenderingMode*/int mDml3DEffectsRenderingMode = Dml3DEffectsRenderingMode.BASIC;

    /**
     * Called during saving a document and accepts data about saving progress.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Progress is reported when saving to {@link com.aspose.words.SaveFormat#DOCX}, {@link com.aspose.words.SaveFormat#FLAT_OPC}, {@link com.aspose.words.SaveFormat#DOCM}, {@link com.aspose.words.SaveFormat#DOTM}, {@link com.aspose.words.SaveFormat#DOTX}, {@link com.aspose.words.SaveFormat#DOC}, {@link com.aspose.words.SaveFormat#DOT}, {@link com.aspose.words.SaveFormat#HTML}, {@link com.aspose.words.SaveFormat#MHTML}, {@link com.aspose.words.SaveFormat#EPUB}, {@link com.aspose.words.SaveFormat#XAML_FLOW}, or {@link com.aspose.words.SaveFormat#XAML_FLOW_PACK}.
     * </p>
     * </p>
     *
     * @return The corresponding {@link com.aspose.words.IDocumentSavingCallback} value.
     */
    public IDocumentSavingCallback getProgressCallback() { return mProgressCallback; };
    /**
     * Called during saving a document and accepts data about saving progress.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Progress is reported when saving to {@link com.aspose.words.SaveFormat#DOCX}, {@link com.aspose.words.SaveFormat#FLAT_OPC}, {@link com.aspose.words.SaveFormat#DOCM}, {@link com.aspose.words.SaveFormat#DOTM}, {@link com.aspose.words.SaveFormat#DOTX}, {@link com.aspose.words.SaveFormat#DOC}, {@link com.aspose.words.SaveFormat#DOT}, {@link com.aspose.words.SaveFormat#HTML}, {@link com.aspose.words.SaveFormat#MHTML}, {@link com.aspose.words.SaveFormat#EPUB}, {@link com.aspose.words.SaveFormat#XAML_FLOW}, or {@link com.aspose.words.SaveFormat#XAML_FLOW_PACK}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link com.aspose.words.IDocumentSavingCallback} value.
     */
    public void setProgressCallback(IDocumentSavingCallback value) { mProgressCallback = value; };

    private IDocumentSavingCallback mProgressCallback;

    /**
     * Gets a boolean value indicating whether to allow embedding fonts with PostScript outlines when embedding TrueType fonts in a document upon it is saved. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Note, Word does not embed PostScript fonts, but can open documents with embedded fonts of this type.
     * </p>
     * <p>
     * This option only works when {@link com.aspose.words.FontInfoCollection#getEmbedTrueTypeFonts()} / {@link com.aspose.words.FontInfoCollection#setEmbedTrueTypeFonts(boolean)} of the {@link com.aspose.words.DocumentBase#getFontInfos()} property is set to {@code true}.
     * </p>
     * </p>
     *
     * @return A boolean value indicating whether to allow embedding fonts with PostScript outlines when embedding TrueType fonts in a document upon it is saved.
     */
    public boolean getAllowEmbeddingPostScriptFonts() { return mAllowEmbeddingPostScriptFonts; };
    /**
     * Sets a boolean value indicating whether to allow embedding fonts with PostScript outlines when embedding TrueType fonts in a document upon it is saved. The default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Note, Word does not embed PostScript fonts, but can open documents with embedded fonts of this type.
     * </p>
     * <p>
     * This option only works when {@link com.aspose.words.FontInfoCollection#getEmbedTrueTypeFonts()} / {@link com.aspose.words.FontInfoCollection#setEmbedTrueTypeFonts(boolean)} of the {@link com.aspose.words.DocumentBase#getFontInfos()} property is set to {@code true}.
     * </p>
     * </p>
     *
     * @param value A boolean value indicating whether to allow embedding fonts with PostScript outlines when embedding TrueType fonts in a document upon it is saved.
     */
    public void setAllowEmbeddingPostScriptFonts(boolean value) { mAllowEmbeddingPostScriptFonts = value; };

    private boolean mAllowEmbeddingPostScriptFonts;

    /**
     * Gets custom local time zone used for date/time fields.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This option is available in either .Net framework starting from 3.5 version or .Net Standard.
     * </p>
     * <p>
     * By default, Aspose.Words uses system local time zone when writes date/time fields, this option allows to set custom value.
     * </p>
     * </p>
     *
     * @return Custom local time zone used for date/time fields.
     */
    public TimeZone getCustomTimeZoneInfo() { return mCustomTimeZoneInfo; }
    public void setCustomTimeZoneInfo(TimeZone value) { mCustomTimeZoneInfo = value; }
    private TimeZone mCustomTimeZoneInfo = CurrentThread.getTimeZone();

    /// <summary>
    /// Determines whether build-in theme should be written if there is no theme in the document.
    /// Default value is true.
    /// </summary>
    boolean getSetBuiltInThemeIfNull() { return mSetBuiltInThemeIfNull; }; void setSetBuiltInThemeIfNull(boolean value) { mSetBuiltInThemeIfNull = value; };

    private boolean mSetBuiltInThemeIfNull = true;

    /// <summary>
    /// Determines whether rsid table should be written. Default value is true.
    /// </summary>
    boolean getWriteRsidTable() { return mWriteRsidTable; }; void setWriteRsidTable(boolean value) { mWriteRsidTable = value; };

    private boolean mWriteRsidTable = true;

    /// <summary>
    /// Determines whether w14:docId should be written in settings part. Default value is true.
    /// </summary>
    boolean getWriteW14DocId() { return mWriteW14DocId; }; void setWriteW14DocId(boolean value) { mWriteW14DocId = value; };

    private boolean mWriteW14DocId = true;

    /// <summary>
    /// Controls whether we need to update XmlMapping before saving.
    /// </summary>
    boolean getUpdateXmlMapping() { return mUpdateXmlMapping; }; void setUpdateXmlMapping(boolean value) { mUpdateXmlMapping = value; };

    private boolean mUpdateXmlMapping = true;
}

