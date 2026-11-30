// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 25/12/2008 by Roman Korchagin
package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;
import com.aspose.ms.System.msString;
import com.aspose.ms.System.IO.Path;


/**
 * Provides data for the {@link com.aspose.words.IImageSavingCallback#imageSaving(com.aspose.words.ImageSavingArgs)} event.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/save-a-document/">
 * Save a Document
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
 * By default, when Aspose.Words saves a document to HTML, it saves each image into a separate file. Aspose.Words uses the document file name and a unique number to generate unique file name for each image found in the document.
 * </p>
 * <p>
 * {@link com.aspose.words.ImageSavingArgs} allows to redefine how image file names are generated or to completely circumvent saving of images into files by providing your own stream objects.
 * </p>
 * <p>
 * To apply your own logic for generating image file names use the {@link com.aspose.words.ImageSavingArgs#getImageFileName()} / {@link com.aspose.words.ImageSavingArgs#setImageFileName(java.lang.String)}, {@link com.aspose.words.ImageSavingArgs#getCurrentShape()} and {@link com.aspose.words.ImageSavingArgs#isImageAvailable()} properties.
 * </p>
 * <p>
 * To save images into streams instead of files, use the {@link com.aspose.words.ImageSavingArgs#getImageStream()} / {@link com.aspose.words.ImageSavingArgs#setImageStream(java.io.OutputStream)} property.
 * </p>
 * </p>
 */
public class ImageSavingArgs
{
    /// <summary>
    /// Ctor. Should be internal. Client code won't create this object.
    /// </summary>
    ImageSavingArgs(ShapeBase shape, boolean isImageAvailable, String dstFileName)
    {
        mShape = shape;
        mIsImageAvailable = isImageAvailable;
        mImageFileName = dstFileName;
    }

    /**
     * Gets the document object that is currently being saved.
     *
     * @return The document object that is currently being saved.
     */
    public Document getDocument() { return mShape.fetchDocument(); }

    /**
     * Gets the {@link com.aspose.words.ShapeBase} object corresponding to the shape or group shape that is about to be saved.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * {@link com.aspose.words.IImageSavingCallback} can be fired while saving either a shape or a group shape. That's why the property has {@link com.aspose.words.ShapeBase} type. You can check whether it's a group shape comparing {@link com.aspose.words.ShapeBase#getShapeType()} with {@link com.aspose.words.ShapeType#GROUP} or by casting it to one of derived classes: {@link com.aspose.words.Shape} or {@link com.aspose.words.GroupShape}.
     * </p>
     * <p>
     * Aspose.Words uses the document file name and a unique number to generate unique file name for each image found in the document. You can use the {@link com.aspose.words.ImageSavingArgs#getCurrentShape()} property to generate a "better" file name by examining shape properties such as {@link com.aspose.words.ImageData#getTitle()} / {@link com.aspose.words.ImageData#setTitle(java.lang.String)}(Shape only), {@link com.aspose.words.ImageData#getSourceFullName()} / {@link com.aspose.words.ImageData#setSourceFullName(java.lang.String)} (Shape only) and {@link com.aspose.words.ShapeBase#getName()} / {@link com.aspose.words.ShapeBase#setName(java.lang.String)}. Of course you can build file names using any other properties or criteria but note that subsidiary file names must be unique within the export operation.
     * </p>
     * <p>
     * Some images in the document can be unavailable. To check image availability use the {@link com.aspose.words.ImageSavingArgs#isImageAvailable()} property.
     * </p>
     * </p>
     *
     * @return The {@link com.aspose.words.ShapeBase} object corresponding to the shape or group shape that is about to be saved.
     */
    public ShapeBase getCurrentShape() { return mShape; }

    /**
     * Returns {@code true} if the current image is available for export.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Some images in the document can be unavailable, for example, because the image is linked and the link is inaccessible or does not point to a valid image. In this case Aspose.Words exports an icon with a red cross. This property returns {@code true} if the original image is available; returns {@code false} if the original image is not available and a "no image" icon will be offered for save.
     * </p>
     * <p>
     * When saving a group shape or a shape that doesn't require any image this property is always {@code true}.
     * </p>
     * </p>
     *
     * @see com.aspose.words.ImageSavingArgs#getCurrentShape()
     * @return {@code true} if the current image is available for export.
     */
    public boolean isImageAvailable() { return mIsImageAvailable; }

    /**
     * Gets the file name (without path) where the image will be saved to.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property allows you to redefine how the image file names are generated during export to HTML.
     * </p>
     * <p>
     * When the event is fired, this property contains the file name that was generated by Aspose.Words. You can change the value of this property to save the image into a different file. Note that file names must be unique.
     * </p>
     * <p>
     * Aspose.Words automatically generates a unique file name for every embedded image when exporting to HTML format. How the image file name is generated depends on whether you save the document to a file or to a stream.
     * </p>
     * <p>
     * When saving a document to a file, the generated image file name looks like <i><document base file name>.<image number>.<extension></i>.
     * </p>
     * <p>
     * When saving a document to a stream, the generated image file name looks like <i>Aspose.Words.<document guid>.<image number>.<extension></i>.
     * </p>
     * <p>
     * {@link com.aspose.words.ImageSavingArgs#getImageFileName()} / {@link com.aspose.words.ImageSavingArgs#setImageFileName(java.lang.String)} must contain only the file name without the path. Aspose.Words determines the path for saving and the value of the {@code src} attribute for writing to HTML using the document file name, the {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} and {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} properties.
     * </p>
     * </p>
     *
     * @see com.aspose.words.ImageSavingArgs#getCurrentShape()
     * @see com.aspose.words.ImageSavingArgs#isImageAvailable()
     * @see com.aspose.words.ImageSavingArgs#getImageStream()
     * @see com.aspose.words.ImageSavingArgs#setImageStream(java.io.OutputStream)
     * @see com.aspose.words.HtmlSaveOptions#getImagesFolder()
     * @see com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)
     * @return The file name (without path) where the image will be saved to.
     */
    public String getImageFileName() { return mImageFileName; }
    /**
     * Sets the file name (without path) where the image will be saved to.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property allows you to redefine how the image file names are generated during export to HTML.
     * </p>
     * <p>
     * When the event is fired, this property contains the file name that was generated by Aspose.Words. You can change the value of this property to save the image into a different file. Note that file names must be unique.
     * </p>
     * <p>
     * Aspose.Words automatically generates a unique file name for every embedded image when exporting to HTML format. How the image file name is generated depends on whether you save the document to a file or to a stream.
     * </p>
     * <p>
     * When saving a document to a file, the generated image file name looks like <i><document base file name>.<image number>.<extension></i>.
     * </p>
     * <p>
     * When saving a document to a stream, the generated image file name looks like <i>Aspose.Words.<document guid>.<image number>.<extension></i>.
     * </p>
     * <p>
     * {@link com.aspose.words.ImageSavingArgs#getImageFileName()} / {@link com.aspose.words.ImageSavingArgs#setImageFileName(java.lang.String)} must contain only the file name without the path. Aspose.Words determines the path for saving and the value of the {@code src} attribute for writing to HTML using the document file name, the {@link com.aspose.words.HtmlSaveOptions#getImagesFolder()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)} and {@link com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()} / {@link com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)} properties.
     * </p>
     * </p>
     *
     * @see com.aspose.words.ImageSavingArgs#getCurrentShape()
     * @see com.aspose.words.ImageSavingArgs#isImageAvailable()
     * @see com.aspose.words.ImageSavingArgs#getImageStream()
     * @see com.aspose.words.ImageSavingArgs#setImageStream(java.io.OutputStream)
     * @see com.aspose.words.HtmlSaveOptions#getImagesFolder()
     * @see com.aspose.words.HtmlSaveOptions#setImagesFolder(java.lang.String)
     * @see com.aspose.words.HtmlSaveOptions#getImagesFolderAlias()
     * @see com.aspose.words.HtmlSaveOptions#setImagesFolderAlias(java.lang.String)
     * @param value The file name (without path) where the image will be saved to.
     */
    public void setImageFileName(String value) throws Exception
    {
        ArgumentUtil.checkHasChars(value, "ImageFileName");
        if (!msString.equals(Path.getFileName(value), value))
            throw new IllegalArgumentException("ImageFileName must be a file name without path.");
        mImageFileName = value;
    }

    /**
     * Specifies whether Aspose.Words should keep the stream open or close it after saving an image.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default is {@code false} and Aspose.Words will close the stream you provided in the {@link com.aspose.words.ImageSavingArgs#getImageStream()} / {@link com.aspose.words.ImageSavingArgs#setImageStream(java.io.OutputStream)} property after writing an image into it. Specify {@code true} to keep the stream open.
     * </p>
     * </p>
     *
     * @see com.aspose.words.ImageSavingArgs#getImageStream()
     * @see com.aspose.words.ImageSavingArgs#setImageStream(java.io.OutputStream)
     * @return The corresponding {@code boolean} value.
     */
    public boolean getKeepImageStreamOpen() { return mKeepImageStreamOpen; }
    /**
     * Specifies whether Aspose.Words should keep the stream open or close it after saving an image.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Default is {@code false} and Aspose.Words will close the stream you provided in the {@link com.aspose.words.ImageSavingArgs#getImageStream()} / {@link com.aspose.words.ImageSavingArgs#setImageStream(java.io.OutputStream)} property after writing an image into it. Specify {@code true} to keep the stream open.
     * </p>
     * </p>
     *
     * @see com.aspose.words.ImageSavingArgs#getImageStream()
     * @see com.aspose.words.ImageSavingArgs#setImageStream(java.io.OutputStream)
     * @param value The corresponding {@code boolean} value.
     */
    public void setKeepImageStreamOpen(boolean value) { mKeepImageStreamOpen = value; }

    /**
     * Allows to specify the stream where the image will be saved to.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property allows you to save images to streams instead of files during HTML.
     * </p>
     * <p>
     * The default value is {@code null}. When this property is {@code null}, the image will be saved to a file specified in the {@link com.aspose.words.ImageSavingArgs#getImageFileName()} / {@link com.aspose.words.ImageSavingArgs#setImageFileName(java.lang.String)} property.
     * </p>
     * <p>
     * Using {@link com.aspose.words.IImageSavingCallback} you cannot substitute one image with another. It is intended only for control over location where to save images.
     * </p>
     * </p>
     *
     * @see com.aspose.words.ImageSavingArgs#getImageFileName()
     * @see com.aspose.words.ImageSavingArgs#setImageFileName(java.lang.String)
     * @see com.aspose.words.ImageSavingArgs#getKeepImageStreamOpen()
     * @see com.aspose.words.ImageSavingArgs#setKeepImageStreamOpen(boolean)
     * @return The corresponding {@link java.io.InputStream} value.
     */
    // Manually replace System.IO.Stream with java.io.OutputStream in Java public API.
    // We can't use public API autosubstitution here since we need OutputStream inside.
    public java.io.OutputStream getImageStream() { return mImageStream; }
    /**
     * Allows to specify the stream where the image will be saved to.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This property allows you to save images to streams instead of files during HTML.
     * </p>
     * <p>
     * The default value is {@code null}. When this property is {@code null}, the image will be saved to a file specified in the {@link com.aspose.words.ImageSavingArgs#getImageFileName()} / {@link com.aspose.words.ImageSavingArgs#setImageFileName(java.lang.String)} property.
     * </p>
     * <p>
     * Using {@link com.aspose.words.IImageSavingCallback} you cannot substitute one image with another. It is intended only for control over location where to save images.
     * </p>
     * </p>
     *
     * @see com.aspose.words.ImageSavingArgs#getImageFileName()
     * @see com.aspose.words.ImageSavingArgs#setImageFileName(java.lang.String)
     * @see com.aspose.words.ImageSavingArgs#getKeepImageStreamOpen()
     * @see com.aspose.words.ImageSavingArgs#setKeepImageStreamOpen(boolean)
     * @param value The corresponding {@link java.io.InputStream} value.
     */
    public void setImageStream(java.io.OutputStream value) { mImageStream = value; }
    private java.io.OutputStream mImageStream;

    /// <summary>
    /// Exists to make calling code autoportable.
    /// </summary>
    boolean hasUserStream() { return mImageStream != null; }

    /// <summary>
    /// Exists to make calling code autoportable.
    /// </summary>
    UserStreamWrapper createUserStreamWrapper()
    {
        return new UserStreamWrapper(mImageStream, mKeepImageStreamOpen);
    }

    private /*final*/ ShapeBase mShape;
    private /*final*/ boolean mIsImageAvailable;
    private String mImageFileName;
    private boolean mKeepImageStreamOpen;
}

