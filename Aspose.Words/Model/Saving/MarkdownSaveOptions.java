// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 15/04/2019 by Ilya Navrotskiy

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;


/**
 * Class to specify additional options when saving a document into the {@link com.aspose.words.SaveFormat#MARKDOWN} format.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/specify-save-options/">
 * Specify Save Options
 * </a>
 *  documentation article.
 * </p>
 */
public class MarkdownSaveOptions extends TxtSaveOptionsBase
{
    /**
     * Initializes a new instance of this class that can be used to save a document in the {@link com.aspose.words.SaveFormat#MARKDOWN} format.
     */
    public MarkdownSaveOptions()
    {
        mSaveImageOptions.ScaleImageToShapeSize = true;
    }

    /**
     * Specifies the format in which the document will be saved if this save options object is used. Can only be {@link com.aspose.words.SaveFormat#MARKDOWN}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.SaveFormat} constants.
     */
    public /*override*/ /*SaveFormat*/int getSaveFormat() { return SaveFormat.MARKDOWN; }
    /**
     * Specifies the format in which the document will be saved if this save options object is used. Can only be {@link com.aspose.words.SaveFormat#MARKDOWN}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.SaveFormat} constants.
     */
    public /*override*/ void setSaveFormat(/*SaveFormat*/int value)
    {
        if (value != SaveFormat.MARKDOWN)
            throw new IllegalArgumentException("An invalid SaveFormat for this options type was chosen.");
    }

    /**
     * Gets a value that specifies how to align contents in tables when exporting into the {@link com.aspose.words.SaveFormat#MARKDOWN} format. The default value is {@link com.aspose.words.TableContentAlignment#AUTO}.
     *
     * @return A value that specifies how to align contents in tables when exporting into the {@link com.aspose.words.SaveFormat#MARKDOWN} format. The returned value is one of {@link com.aspose.words.TableContentAlignment} constants.
     */
    public /*TableContentAlignment*/int getTableContentAlignment() { return mTableContentAlignment; };
    /**
     * Sets a value that specifies how to align contents in tables when exporting into the {@link com.aspose.words.SaveFormat#MARKDOWN} format. The default value is {@link com.aspose.words.TableContentAlignment#AUTO}.
     *
     * @param value A value that specifies how to align contents in tables when exporting into the {@link com.aspose.words.SaveFormat#MARKDOWN} format. The value must be one of {@link com.aspose.words.TableContentAlignment} constants.
     */
    public void setTableContentAlignment(/*TableContentAlignment*/int value) { mTableContentAlignment = value; };

    private /*TableContentAlignment*/int mTableContentAlignment;

    /**
     * Specifies the physical folder where images are saved when exporting a document to the {@link com.aspose.words.SaveFormat#MARKDOWN} format. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you save a {@link com.aspose.words.Document} in {@link com.aspose.words.SaveFormat#MARKDOWN} format, Aspose.Words needs to save all images embedded in the document as standalone files. {@link com.aspose.words.MarkdownSaveOptions#getImagesFolder()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolder(java.lang.String)} allows you to specify where the images will be saved.
     * </p>
     * <p>
     * If you save a document into a file and provide a file name, Aspose.Words, by default, saves the images in the same folder where the document file is saved. Use {@link com.aspose.words.MarkdownSaveOptions#getImagesFolder()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolder(java.lang.String)} to override this behavior.
     * </p>
     * <p>
     * If you save a document into a stream, Aspose.Words does not have a folder where to save the images, but still needs to save the images somewhere. In this case, you need to specify an accessible folder in the {@link com.aspose.words.MarkdownSaveOptions#getImagesFolder()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolder(java.lang.String)} property.
     * </p>
     * <p>
     * If the folder specified by {@link com.aspose.words.MarkdownSaveOptions#getImagesFolder()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolder(java.lang.String)} doesn't exist, it will be created automatically.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getImagesFolder() { return mImagesFolder; }
    /**
     * Specifies the physical folder where images are saved when exporting a document to the {@link com.aspose.words.SaveFormat#MARKDOWN} format. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you save a {@link com.aspose.words.Document} in {@link com.aspose.words.SaveFormat#MARKDOWN} format, Aspose.Words needs to save all images embedded in the document as standalone files. {@link com.aspose.words.MarkdownSaveOptions#getImagesFolder()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolder(java.lang.String)} allows you to specify where the images will be saved.
     * </p>
     * <p>
     * If you save a document into a file and provide a file name, Aspose.Words, by default, saves the images in the same folder where the document file is saved. Use {@link com.aspose.words.MarkdownSaveOptions#getImagesFolder()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolder(java.lang.String)} to override this behavior.
     * </p>
     * <p>
     * If you save a document into a stream, Aspose.Words does not have a folder where to save the images, but still needs to save the images somewhere. In this case, you need to specify an accessible folder in the {@link com.aspose.words.MarkdownSaveOptions#getImagesFolder()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolder(java.lang.String)} property.
     * </p>
     * <p>
     * If the folder specified by {@link com.aspose.words.MarkdownSaveOptions#getImagesFolder()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolder(java.lang.String)} doesn't exist, it will be created automatically.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setImagesFolder(String value)
    {
        ArgumentUtil.checkNotNull(value, "ImagesFolder");
        mImagesFolder = value;
    }

    /**
     * Specifies the name of the folder used to construct image URIs written into a document. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you save a {@link com.aspose.words.Document} in {@link com.aspose.words.SaveFormat#MARKDOWN} format, Aspose.Words needs to save all images embedded in the document as standalone files. {@link com.aspose.words.MarkdownSaveOptions#getImagesFolder()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolder(java.lang.String)} allows you to specify where the images will be saved and {@link com.aspose.words.MarkdownSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolderAlias(java.lang.String)} allows to specify how the image URIs will be constructed.
     * </p>
     * <p>
     * If {@link com.aspose.words.MarkdownSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolderAlias(java.lang.String)} is not an empty string, then the image URI written to Markdown will be <i>ImagesFolderAlias + <image file name></i>.
     * </p>
     * <p>
     * If {@link com.aspose.words.MarkdownSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolderAlias(java.lang.String)} is an empty string, then the image URI written to Markdown will be <i>ImagesFolder + <image file name></i>.
     * </p>
     * <p>
     * If {@link com.aspose.words.MarkdownSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolderAlias(java.lang.String)} is set to '.' (dot), then the image file name will be written to Markdown without path regardless of other options.
     * </p>
     * </p>
     *
     * @see com.aspose.words.MarkdownSaveOptions#getImagesFolder()
     * @see com.aspose.words.MarkdownSaveOptions#setImagesFolder(java.lang.String)
     * @see com.aspose.words.MarkdownSaveOptions#getImageSavingCallback()
     * @see com.aspose.words.MarkdownSaveOptions#setImageSavingCallback(com.aspose.words.IImageSavingCallback)
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getImagesFolderAlias() { return mImagesFolderAlias; }
    /**
     * Specifies the name of the folder used to construct image URIs written into a document. Default is an empty string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you save a {@link com.aspose.words.Document} in {@link com.aspose.words.SaveFormat#MARKDOWN} format, Aspose.Words needs to save all images embedded in the document as standalone files. {@link com.aspose.words.MarkdownSaveOptions#getImagesFolder()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolder(java.lang.String)} allows you to specify where the images will be saved and {@link com.aspose.words.MarkdownSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolderAlias(java.lang.String)} allows to specify how the image URIs will be constructed.
     * </p>
     * <p>
     * If {@link com.aspose.words.MarkdownSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolderAlias(java.lang.String)} is not an empty string, then the image URI written to Markdown will be <i>ImagesFolderAlias + <image file name></i>.
     * </p>
     * <p>
     * If {@link com.aspose.words.MarkdownSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolderAlias(java.lang.String)} is an empty string, then the image URI written to Markdown will be <i>ImagesFolder + <image file name></i>.
     * </p>
     * <p>
     * If {@link com.aspose.words.MarkdownSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.MarkdownSaveOptions#setImagesFolderAlias(java.lang.String)} is set to '.' (dot), then the image file name will be written to Markdown without path regardless of other options.
     * </p>
     * </p>
     *
     * @see com.aspose.words.MarkdownSaveOptions#getImagesFolder()
     * @see com.aspose.words.MarkdownSaveOptions#setImagesFolder(java.lang.String)
     * @see com.aspose.words.MarkdownSaveOptions#getImageSavingCallback()
     * @see com.aspose.words.MarkdownSaveOptions#setImageSavingCallback(com.aspose.words.IImageSavingCallback)
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setImagesFolderAlias(String value)
    {
        ArgumentUtil.checkNotNull(value, "ImagesFolderAlias");
        mImagesFolderAlias = value;
    }

    /**
     * Allows to control how images are saved when a document is saved to {@link com.aspose.words.SaveFormat#MARKDOWN} format.
     *
     * @return The corresponding {@link com.aspose.words.IImageSavingCallback} value.
     */
    public IImageSavingCallback getImageSavingCallback() { return mSaveImageOptions.ImageSavingCallback; }
    /**
     * Allows to control how images are saved when a document is saved to {@link com.aspose.words.SaveFormat#MARKDOWN} format.
     *
     * @param value The corresponding {@link com.aspose.words.IImageSavingCallback} value.
     */
    public void setImageSavingCallback(IImageSavingCallback value) { mSaveImageOptions.ImageSavingCallback = value; }

    /**
     * Allows to control how resources are saved when a document is exported to {@link com.aspose.words.SaveFormat#MARKDOWN} format.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Note, there is only one type of resources in Markdown. These are images. When you specify both {@link com.aspose.words.MarkdownSaveOptions#getImageSavingCallback()} / {@link com.aspose.words.MarkdownSaveOptions#setImageSavingCallback(com.aspose.words.IImageSavingCallback)} and {@link com.aspose.words.MarkdownSaveOptions#getResourceSavingCallback()} / {@link com.aspose.words.MarkdownSaveOptions#setResourceSavingCallback(com.aspose.words.IResourceSavingCallback)}, then first is called {@link com.aspose.words.MarkdownSaveOptions#getResourceSavingCallback()} / {@link com.aspose.words.MarkdownSaveOptions#setResourceSavingCallback(com.aspose.words.IResourceSavingCallback)}. However, note it is not necessary to have both implementations, as {@link com.aspose.words.ImageSavingArgs} is actually a subset of {@link com.aspose.words.ResourceSavingArgs}.
     * </p>
     *
     * @return The corresponding {@link com.aspose.words.IResourceSavingCallback} value.
     */
    public IResourceSavingCallback getResourceSavingCallback() { return mResourceSavingCallback; };
    /**
     * Allows to control how resources are saved when a document is exported to {@link com.aspose.words.SaveFormat#MARKDOWN} format.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Note, there is only one type of resources in Markdown. These are images. When you specify both {@link com.aspose.words.MarkdownSaveOptions#getImageSavingCallback()} / {@link com.aspose.words.MarkdownSaveOptions#setImageSavingCallback(com.aspose.words.IImageSavingCallback)} and {@link com.aspose.words.MarkdownSaveOptions#getResourceSavingCallback()} / {@link com.aspose.words.MarkdownSaveOptions#setResourceSavingCallback(com.aspose.words.IResourceSavingCallback)}, then first is called {@link com.aspose.words.MarkdownSaveOptions#getResourceSavingCallback()} / {@link com.aspose.words.MarkdownSaveOptions#setResourceSavingCallback(com.aspose.words.IResourceSavingCallback)}. However, note it is not necessary to have both implementations, as {@link com.aspose.words.ImageSavingArgs} is actually a subset of {@link com.aspose.words.ResourceSavingArgs}.
     * </p>
     *
     * @param value The corresponding {@link com.aspose.words.IResourceSavingCallback} value.
     */
    public void setResourceSavingCallback(IResourceSavingCallback value) { mResourceSavingCallback = value; };

    private IResourceSavingCallback mResourceSavingCallback;

    /**
     * Specifies whether images are saved in Base64 format to the output file. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@code true} images data are exported directly into the <b>img</b> elements and separate files are not created.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getExportImagesAsBase64() { return mSaveImageOptions.ToBase64; }
    /**
     * Specifies whether images are saved in Base64 format to the output file. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@code true} images data are exported directly into the <b>img</b> elements and separate files are not created.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setExportImagesAsBase64(boolean value) { mSaveImageOptions.ToBase64 = value; }

    /**
     * Specifies how list items will be written to the output file. Default value is {@link com.aspose.words.MarkdownListExportMode#MARKDOWN_SYNTAX}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@link com.aspose.words.MarkdownListExportMode#PLAIN_TEXT} all list labels are updated using {@link com.aspose.words.Document#updateListLabels()} and exported with their actual values. Such lists can be non-compatible with Markdown format and will be recognized as plain text upon importing in this case.
     * </p>
     * <p>
     * When this property is set to {@link com.aspose.words.MarkdownListExportMode#MARKDOWN_SYNTAX}, writer tries to export list items in manner that allows to numerate list items in automatic mode by Markdown.
     * </p>
     * </p>
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.MarkdownListExportMode} constants.
     */
    public /*MarkdownListExportMode*/int getListExportMode() { return mListExportMode; };
    /**
     * Specifies how list items will be written to the output file. Default value is {@link com.aspose.words.MarkdownListExportMode#MARKDOWN_SYNTAX}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is set to {@link com.aspose.words.MarkdownListExportMode#PLAIN_TEXT} all list labels are updated using {@link com.aspose.words.Document#updateListLabels()} and exported with their actual values. Such lists can be non-compatible with Markdown format and will be recognized as plain text upon importing in this case.
     * </p>
     * <p>
     * When this property is set to {@link com.aspose.words.MarkdownListExportMode#MARKDOWN_SYNTAX}, writer tries to export list items in manner that allows to numerate list items in automatic mode by Markdown.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.MarkdownListExportMode} constants.
     */
    public void setListExportMode(/*MarkdownListExportMode*/int value) { mListExportMode = value; };

    private /*MarkdownListExportMode*/int mListExportMode;

    /**
     * Gets a boolean value indicating either to export underline text formatting as sequence of two plus characters "++". The default value is {@code false}.
     *
     * @return A boolean value indicating either to export underline text formatting as sequence of two plus characters "++".
     */
    public boolean getExportUnderlineFormatting() { return mExportUnderlineFormatting; };
    /**
     * Sets a boolean value indicating either to export underline text formatting as sequence of two plus characters "++". The default value is {@code false}.
     *
     * @param value A boolean value indicating either to export underline text formatting as sequence of two plus characters "++".
     */
    public void setExportUnderlineFormatting(boolean value) { mExportUnderlineFormatting = value; };

    private boolean mExportUnderlineFormatting;

    /**
     * Specifies how links will be written to the output file. Default value is {@link com.aspose.words.MarkdownLinkExportMode#AUTO}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.MarkdownLinkExportMode} constants.
     */
    public /*MarkdownLinkExportMode*/int getLinkExportMode() { return mLinkExportMode; };
    /**
     * Specifies how links will be written to the output file. Default value is {@link com.aspose.words.MarkdownLinkExportMode#AUTO}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.MarkdownLinkExportMode} constants.
     */
    public void setLinkExportMode(/*MarkdownLinkExportMode*/int value) { mLinkExportMode = value; };

    private /*MarkdownLinkExportMode*/int mLinkExportMode;

    /**
     * Specifies how OfficeMath will be written to the output file. Default value is {@link com.aspose.words.MarkdownOfficeMathExportMode#TEXT}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.MarkdownOfficeMathExportMode} constants.
     */
    public /*MarkdownOfficeMathExportMode*/int getOfficeMathExportMode() { return mOfficeMathExportMode; };
    /**
     * Specifies how OfficeMath will be written to the output file. Default value is {@link com.aspose.words.MarkdownOfficeMathExportMode#TEXT}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.MarkdownOfficeMathExportMode} constants.
     */
    public void setOfficeMathExportMode(/*MarkdownOfficeMathExportMode*/int value) { mOfficeMathExportMode = value; };

    private /*MarkdownOfficeMathExportMode*/int mOfficeMathExportMode;

    /**
     * Allows to specify the elements to be exported to Markdown as raw HTML. Default value is {@link com.aspose.words.MarkdownExportAsHtml#NONE}.
     *
     * @return The corresponding {@code int} value. The returned value is a bitwise combination of {@link com.aspose.words.MarkdownExportAsHtml} constants.
     */
    public /*MarkdownExportAsHtml*/int getExportAsHtml() { return mExportAsHtml; };
    /**
     * Allows to specify the elements to be exported to Markdown as raw HTML. Default value is {@link com.aspose.words.MarkdownExportAsHtml#NONE}.
     *
     * @param value The corresponding {@code int} value. The value must be a bitwise combination of {@link com.aspose.words.MarkdownExportAsHtml} constants.
     */
    public void setExportAsHtml(/*MarkdownExportAsHtml*/int value) { mExportAsHtml = value; };

    private /*MarkdownExportAsHtml*/int mExportAsHtml;

    /**
     * Specifies the output resolution for images when exporting to Markdown. Default is {@code 96 dpi}.
     *
     * @return The corresponding {@code int} value.
     */
    public int getImageResolution() { return mSaveImageOptions.Resolution; }
    /**
     * Specifies the output resolution for images when exporting to Markdown. Default is {@code 96 dpi}.
     *
     * @param value The corresponding {@code int} value.
     */
    public void setImageResolution(int value)
    {
        ArgumentUtil.checkPositive(value, "ImageResolution");
        mSaveImageOptions.Resolution = value;
    }

    /**
     * Specifies how to export empty paragraphs to Markdown. Default value is {@link com.aspose.words.MarkdownEmptyParagraphExportMode#EMPTY_LINE}.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.MarkdownEmptyParagraphExportMode} constants.
     */
    public /*MarkdownEmptyParagraphExportMode*/int getEmptyParagraphExportMode() { return mEmptyParagraphExportMode; };
    /**
     * Specifies how to export empty paragraphs to Markdown. Default value is {@link com.aspose.words.MarkdownEmptyParagraphExportMode#EMPTY_LINE}.
     *
     * @param value The corresponding {@code int} value. The value must be one of {@link com.aspose.words.MarkdownEmptyParagraphExportMode} constants.
     */
    public void setEmptyParagraphExportMode(/*MarkdownEmptyParagraphExportMode*/int value) { mEmptyParagraphExportMode = value; };

    private /*MarkdownEmptyParagraphExportMode*/int mEmptyParagraphExportMode;

    /// <summary>
    /// Specifies how line breaks will be written to the output file.
    /// Default value is <see cref="MarkdownLineBreakExportMode.Backslash"/>.
    /// </summary>
    /*MarkdownLineBreakExportMode*/int getLineBreakExportMode() { return mLineBreakExportMode; }; void setLineBreakExportMode(/*MarkdownLineBreakExportMode*/int value) { mLineBreakExportMode = value; };

    private /*MarkdownLineBreakExportMode*/int mLineBreakExportMode;

    /// <summary>
    /// Gets SaveImageOptions object.
    /// </summary>
    SaveImageOptions getSaveImageOptions()
    {
        mSaveImageOptions.UseAntiAliasing = getUseAntiAliasing();
        return mSaveImageOptions;
    }

    /// <summary>
    /// <see cref="Aspose.Words.SaveFormat.Markdown"/> image saving options.
    /// </summary>
    private /*final*/ SaveImageOptions mSaveImageOptions = new SaveImageOptions();

    /// <summary>
    /// <see cref="Aspose.Words.SaveFormat.Markdown"/> export options.
    /// </summary>
    private String mImagesFolder = "";
    private String mImagesFolderAlias = "";
}

