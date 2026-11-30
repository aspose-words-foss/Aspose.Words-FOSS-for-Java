// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 13/07/2006 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.ms;
import com.aspose.Debug;
import java.awt.image.BufferedImage;
import com.aspose.ms.System.IO.Stream;
import com.aspose.MathUtil;
import com.aspose.ArgumentUtil;
import com.aspose.ImageCrop;
import java.awt.Color;
import com.aspose.DrColor;
import com.aspose.FileFormat;
import com.aspose.ms.System.Collections.SortedList;



/**
 * Defines an image for a shape.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-images/">
 * Working with Images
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
 * Use the {@link com.aspose.words.Shape#getImageData()} property to access and modify the image inside a shape. You do not create instances of the {@link com.aspose.words.ImageData} class directly.
 * </p>
 * <p>
 * An image can be stored inside a shape, linked to external file or both (linked and stored in the document).
 * </p>
 * <p>
 * Regardless of whether the image is stored inside the shape or linked, you can always access the actual image using the {@link com.aspose.words.ImageData#toByteArray()}, {@link com.aspose.words.ImageData#toImage()} or {@link com.aspose.words.ImageData#save(java.lang.String)} methods. If the image is stored inside the shape, you can also directly access it using the {@link com.aspose.words.ImageData#getImageBytes()} / {@link com.aspose.words.ImageData#setImageBytes(byte[])} property.
 * </p>
 * <p>
 * To store an image inside a shape use the {@link com.aspose.words.ImageData#setImage(java.lang.String)} method. To link an image to a shape, set the {@link com.aspose.words.ImageData#getSourceFullName()} / {@link com.aspose.words.ImageData#setSourceFullName(java.lang.String)} property.
 * </p>
 * </p>
 */
public class ImageData implements IBorderAttrSource
{
    /// <summary>
    /// Ctor.
    /// Document is needed to resolve relative image URIs by some of the methods.
    /// Document might be null if in glossary, let's think what to do with them.
    /// </summary>
    ImageData(ShapeBase parent, Document doc)
    {
        Debug.assertTrue(parent != null);
        mParent = parent;

        mImageDataCore = (parent.getMarkupLanguage() == ShapeMarkupLanguage.VML)
            ? new ImageDataCore(doc, new ImageDataSource(parent))
            : new ImageDataCore(doc, new DrawingMLImageDataSource(parent));
    }

    /**
     * Sets the image that the shape displays.
     *
     * @param image The image object.
     */
    public void setImage(BufferedImage image) throws Exception
    {
        mImageDataCore.setImage(image);
    }

    /**
     * Sets the image that the shape displays.
     *
     * @param stream The stream that contains the image. The stream will be read from the current position, so one should be careful about stream position.
     */
    //JAVA-added public wrapper for internalized member
    public void setImage(java.io.InputStream stream) throws Exception
    {
        setImage(com.aspose.ms.java.IO.JavaOnlyStreamUtil.copyToMemoryStream(stream));
    }
    void setImage( Stream stream) throws Exception
    {
        mImageDataCore.setImage(stream);
    }

    /**
     * Sets the image that the shape displays.
     *
     * @param fileName The image file. Can be a file name or a URL.
     */
    public void setImage(String fileName) throws Exception
    {
        mImageDataCore.setImage(fileName);
    }

    /**
     * Gets the image stored in the shape as a java
     * <tt>
     * BufferedImage
     * </tt>
     *  object.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Tries to create a new
     * <tt>
     * java.awt.image.BufferedImage
     * </tt>
     *  object from image bytes every time this method is called. If
     * <tt>
     * javax.imageio.ImageReader
     * </tt>
     *  can't read image bytes (emf, wmf, tiff, etc.) the method returns {@code null}.
     * </p>
     * <p>
     * It is the responsibility of the caller to dispose the image object.
     * </p>
     * </p>
     *
     * @return
     */
    public BufferedImage toImage() throws Exception
    {
        return mImageDataCore.toImage();
    }

    /// <include file='..\Docs\Drawing.xml' path='Topics/Topic[@name="IImageData.ToStream"]/*'/>
    //JAVA: method is internalized
	Stream toStreamInternal() throws Exception
    {
        return mImageDataCore.toStream();
    }

	//JAVA-added public wrapper for internalized method
	/**
	 * Creates and returns a stream that contains the image bytes.
	 * <msonly>
	 * This is not ported to Java yet.
	 * </msonly>
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * If the image bytes are stored in the shape, creates and returns a <b></b> object.
	 * </p>
	 * <p>
	 * If the image is linked and stored in a file, opens the file and returns a <b></b> object.
	 * </p>
	 * <p>
	 * If the image is linked and stored in an external URL, opens the URL and returns a <b></b> object.
	 * </p>
	 * <p>
	 * Is it the responsibility of the caller to dispose the stream object.
	 * </p>
	 * </p>
	 */
	public java.io.InputStream toStream() throws Exception
	{
		return Stream.toJavaInputStream(toStreamInternal());
	}

    /**
     * Returns image bytes for any image regardless whether the image is stored or linked.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If the image is linked, downloads the image every time it is called.
     * </p>
     * </p>
     *
     * @see com.aspose.words.ImageData#getImageBytes()
     * @see com.aspose.words.ImageData#setImageBytes(byte[])
     * @return
     */
    public byte[] toByteArray() throws Exception
    {
        return mImageDataCore.toByteArray();
    }

    /**
     * Saves the image into the specified stream.
     * <overloads>
     * Saves the image of the shape.
     * </overloads>
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Is it the responsibility of the caller to dispose the stream object.
     * </p>
     * </p>
     *
     * @param stream The stream where to save the image to.
     */
    //JAVA-added public wrapper for internalized member
    public void save(java.io.OutputStream stream) throws Exception
    {
        com.aspose.ms.System.IO.MemoryStream tempStream = new com.aspose.ms.System.IO.MemoryStream();
        save(tempStream);
        tempStream.setPosition(0);
        com.aspose.ms.java.IO.JavaOnlyStreamUtil.copyStream(tempStream, stream);
    }
    void save( Stream stream) throws Exception
    {
        mImageDataCore.save(stream);
    }

    /**
     * Saves the image into a file.
     *
     * @param fileName The file name where to save the image.
     */
    public void save(String fileName) throws Exception
    {
        mImageDataCore.save(fileName);
    }

    /**
     * Fits the image data to Shape frame so that the aspect ratio of the image data matches the aspect ratio of Shape frame.
     */
    public void fitImageToShape() throws Exception
    {
        if (mParent.getMarkupLanguage() == ShapeMarkupLanguage.DML)
        {
            DmlBlipFill blipFill;
            DmlNode dmlNode = mParent.getDmlNode();
            if (dmlNode == null)
                return;

            switch (dmlNode.getDmlNodeType())
            {
                case DmlNodeType.PICTURE:
                    DmlPicture dmlPicture = (DmlPicture)dmlNode;
                    blipFill = dmlPicture.getBlipFill();
                    break;
                case DmlNodeType.WORDPROCESSING_SHAPE:
                    DmlShape dmlShape = (DmlShape)dmlNode;
                    blipFill = ms.as(dmlShape.getFill(), DmlBlipFill.class);
                    break;
                default:
                    return;
            }

            if (blipFill == null)
                return;

            ImageSize imageSize = getImageSize();
            if (MathUtil.areEqual(mParent.getWidth(), 0.0) || MathUtil.areEqual(mParent.getHeight(), 0.0) || !imageSize.isValid())
                return;

            double shapeRatio = mParent.getWidth() / mParent.getHeight();
            double imageRatio = (double)imageSize.getWidthPixels() / imageSize.getHeightPixels();
            if (MathUtil.areEqual(shapeRatio, imageRatio))
                return;

            DmlBlipFillStretch stretch = new DmlBlipFillStretch();
            if (shapeRatio > imageRatio)
            {
                // Offsets are at left and right.
                double imageRelativeWidth = imageRatio / shapeRatio;
                double offset = (1.0 - imageRelativeWidth) / 2.0;
                stretch.setFillRectangle(new DmlPercentageOffsetRectangle(offset, 0.0, offset, 0.0));
            }
            else
            {
                // Offsets are at top and bottom.
                double imageRelativeHeight = shapeRatio / imageRatio;
                double offset = (1.0 - imageRelativeHeight) / 2.0;
                stretch.setFillRectangle(new DmlPercentageOffsetRectangle(0.0, offset, 0.0, offset));
            }

            blipFill.setBlipFillMode(stretch);
        }
        else
        {
            // A VML shape can have two defined images: a shape main image and an image specified as Fill. A fill
            // image can be displayed with keeping aspect ratio; it is drawn behind a shape image.
            // So, let's convert the shape main image into a fill image.
            // (Although we can simply remove the fill image, i.e. remove value of the ShapeAttr.FillImageBytes
            // attribute here, and Shape.ReplaceVmlImageDataWithFill will be automatically run on validation,
            // explicit calling the method looks more descriptive.)

            Shape shape = (Shape)mParent;
            if ((getImageBytes() != null) && (getImageBytes().length > 0))
                shape.replaceVmlImageDataWithFill();
            shape.getFillCore().setLockAspectRatio(true);
        }
    }

    /**
     * Gets the raw bytes of the image stored in the shape.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Setting the value to {@code null} or an empty array will remove the image from the shape.
     * </p>
     * <p>
     * Returns {@code null} if the image is not stored in the document (e.g the image is probably linked in this case).
     * </p>
     * </p>
     *
     * @see com.aspose.words.ImageData#setImage(java.lang.String)
     * @see com.aspose.words.ImageData#toByteArray()
     * @see com.aspose.words.ImageData#toImage()
     * @see com.aspose.words.ImageData#save(java.lang.String)
     * @return The raw bytes of the image stored in the shape.
     */
    
    public byte[] getImageBytes() throws Exception { return mImageDataCore.getImageBytes(); }
    
    /**
     * Sets the raw bytes of the image stored in the shape.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Setting the value to {@code null} or an empty array will remove the image from the shape.
     * </p>
     * <p>
     * Returns {@code null} if the image is not stored in the document (e.g the image is probably linked in this case).
     * </p>
     * </p>
     *
     * @see com.aspose.words.ImageData#setImage(java.lang.String)
     * @see com.aspose.words.ImageData#toByteArray()
     * @see com.aspose.words.ImageData#toImage()
     * @see com.aspose.words.ImageData#save(java.lang.String)
     * @param value The raw bytes of the image stored in the shape.
     */
    public void setImageBytes(byte[] value) throws Exception { mImageDataCore.setImageBytes(value); }

    /**
     * Returns {@code true} if the shape has image bytes or links an image. <value>(52366,10)
     *
     * @return {@code true} if the shape has image bytes or links an image.
     */
    public boolean hasImage() throws Exception { return mImageDataCore.hasImage(); }

    /**
     * Gets the information about image size and resolution. <value>(52372,10)
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If the image is linked only and not stored in the document, returns zero size.
     * </p>
     * </p>
     *
     * @return The information about image size and resolution.
     */
    public ImageSize getImageSize() throws Exception { return mImageDataCore.getImageSize(); }

    /**
     * Gets the type of the image. <value>(52381,10)
     *
     * @return The type of the image. The returned value is one of {@link com.aspose.words.ImageType} constants.
     */
    public /*ImageType*/int getImageType() throws Exception { return mImageDataCore.getImageType(); }

    /// <summary>
    /// Sets the image data and silences exceptions if any.
    /// </summary>
    /// <param name="bytes">Bytes of the image.</param>
    /// <returns>True, if setting was successful, otherwise - False.</returns>
    boolean setImageSafe(byte[] bytes) throws Exception
    {
        return mImageDataCore.setImageSafe(bytes);
    }

    /**
     * Returns {@code true} if the image is linked to the shape (when {@link com.aspose.words.ImageData#getSourceFullName()} / {@link com.aspose.words.ImageData#setSourceFullName(java.lang.String)} is specified). <value>(52394,10)
     *
     * @return {@code true} if the image is linked to the shape (when {@link com.aspose.words.ImageData#getSourceFullName()} / {@link com.aspose.words.ImageData#setSourceFullName(java.lang.String)} is specified).
     */
    public boolean isLink() throws Exception { return mImageDataCore.isLink(); }

    /**
     * Returns {@code true} if the image is linked and not stored in the document. <value>(52400,10)
     *
     * @return {@code true} if the image is linked and not stored in the document.
     */
    public boolean isLinkOnly() throws Exception { return mImageDataCore.isLinkOnly(); }

    /**
     * Gets the path and name of the source file for the linked image.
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
     * If {@link com.aspose.words.ImageData#getSourceFullName()} / {@link com.aspose.words.ImageData#setSourceFullName(java.lang.String)} is not an empty string, the image is linked.
     * </p>
     * </p>
     *
     * @return The path and name of the source file for the linked image.
     */
    public String getSourceFullName() throws Exception { return mImageDataCore.getSourceFullName(); }
    /**
     * Sets the path and name of the source file for the linked image.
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
     * If {@link com.aspose.words.ImageData#getSourceFullName()} / {@link com.aspose.words.ImageData#setSourceFullName(java.lang.String)} is not an empty string, the image is linked.
     * </p>
     * </p>
     *
     * @param value The path and name of the source file for the linked image.
     */
    public void setSourceFullName(String value) throws Exception { mImageDataCore.setSourceFullName(value); }

    /**
     * Defines the title of an image.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is an empty string.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getTitle()
    {
        return (String)fetchAttr(ShapeAttr.IMAGE_TITLE);
    }
    /**
     * Defines the title of an image.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is an empty string.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setTitle(String value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        setAttr(ShapeAttr.IMAGE_TITLE, value);
    }

    /**
     * Defines the fraction of picture removal from the top side.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The amount of cropping can range from -1.0 to 1.0. The default value is 0. Note that a value of 1 will display no picture at all. Negative values will result in the picture being squeezed inward from the edge being cropped (the empty space between the picture and the cropped edge will be filled by the fill color of the shape). Positive values less than 1 will result in the remaining picture being stretched to fit the shape.
     * </p>
     * <p>
     * The default value is 0.
     * </p>
     * </p>
     *
     * @return The corresponding {@code double} value.
     */
    public double getCropTop() { return mParent.getGraphicData().getCropTop(); }
    /**
     * Defines the fraction of picture removal from the top side.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The amount of cropping can range from -1.0 to 1.0. The default value is 0. Note that a value of 1 will display no picture at all. Negative values will result in the picture being squeezed inward from the edge being cropped (the empty space between the picture and the cropped edge will be filled by the fill color of the shape). Positive values less than 1 will result in the remaining picture being stretched to fit the shape.
     * </p>
     * <p>
     * The default value is 0.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code double} value.
     */
    public void setCropTop(double value) { mParent.getGraphicData().setCropTop(value); }

    /**
     * Defines the fraction of picture removal from the bottom side.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The amount of cropping can range from -1.0 to 1.0. The default value is 0. Note that a value of 1 will display no picture at all. Negative values will result in the picture being squeezed inward from the edge being cropped (the empty space between the picture and the cropped edge will be filled by the fill color of the shape). Positive values less than 1 will result in the remaining picture being stretched to fit the shape.
     * </p>
     * <p>
     * The default value is 0.
     * </p>
     * </p>
     *
     * @return The corresponding {@code double} value.
     */
    public double getCropBottom() { return mParent.getGraphicData().getCropBottom(); }
    /**
     * Defines the fraction of picture removal from the bottom side.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The amount of cropping can range from -1.0 to 1.0. The default value is 0. Note that a value of 1 will display no picture at all. Negative values will result in the picture being squeezed inward from the edge being cropped (the empty space between the picture and the cropped edge will be filled by the fill color of the shape). Positive values less than 1 will result in the remaining picture being stretched to fit the shape.
     * </p>
     * <p>
     * The default value is 0.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code double} value.
     */
    public void setCropBottom(double value) { mParent.getGraphicData().setCropBottom(value); }

    /**
     * Defines the fraction of picture removal from the left side.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The amount of cropping can range from -1.0 to 1.0. The default value is 0. Note that a value of 1 will display no picture at all. Negative values will result in the picture being squeezed inward from the edge being cropped (the empty space between the picture and the cropped edge will be filled by the fill color of the shape). Positive values less than 1 will result in the remaining picture being stretched to fit the shape.
     * </p>
     * <p>
     * The default value is 0.
     * </p>
     * </p>
     *
     * @return The corresponding {@code double} value.
     */
    public double getCropLeft() { return mParent.getGraphicData().getCropLeft(); }
    /**
     * Defines the fraction of picture removal from the left side.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The amount of cropping can range from -1.0 to 1.0. The default value is 0. Note that a value of 1 will display no picture at all. Negative values will result in the picture being squeezed inward from the edge being cropped (the empty space between the picture and the cropped edge will be filled by the fill color of the shape). Positive values less than 1 will result in the remaining picture being stretched to fit the shape.
     * </p>
     * <p>
     * The default value is 0.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code double} value.
     */
    public void setCropLeft(double value) { mParent.getGraphicData().setCropLeft(value); }

    /**
     * Defines the fraction of picture removal from the right side.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The amount of cropping can range from -1.0 to 1.0. The default value is 0. Note that a value of 1 will display no picture at all. Negative values will result in the picture being squeezed inward from the edge being cropped (the empty space between the picture and the cropped edge will be filled by the fill color of the shape). Positive values less than 1 will result in the remaining picture being stretched to fit the shape.
     * </p>
     * <p>
     * The default value is 0.
     * </p>
     * </p>
     *
     * @return The corresponding {@code double} value.
     */
    public double getCropRight() { return mParent.getGraphicData().getCropRight(); }
    /**
     * Defines the fraction of picture removal from the right side.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The amount of cropping can range from -1.0 to 1.0. The default value is 0. Note that a value of 1 will display no picture at all. Negative values will result in the picture being squeezed inward from the edge being cropped (the empty space between the picture and the cropped edge will be filled by the fill color of the shape). Positive values less than 1 will result in the remaining picture being stretched to fit the shape.
     * </p>
     * <p>
     * The default value is 0.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code double} value.
     */
    public void setCropRight(double value) { mParent.getGraphicData().setCropRight(value); }

    /// <summary>
    /// Gets all crop info in one call.
    /// </summary>
    ImageCrop getCrop()
    {
        return new ImageCrop(getCropLeft(), getCropRight(), getCropTop(), getCropBottom());
    }

    /**
     * Gets the collection of borders of the image. Borders only have effect for inline images.
     *
     * @return The collection of borders of the image.
     */
    public BorderCollection getBorders()
    {
        if (mBordersCache == null)
            mBordersCache = new BorderCollection(this);
        return mBordersCache;
    }

    /**
     * Defines the color value of the image that will be treated as transparent.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is 0.
     * </p>
     * </p>
     *
     * @return The corresponding {@link java.awt.Color} value.
     */
    public Color getChromaKey() { return getChromaKeyInternal().toNativeColor(); }
    /**
     * Defines the color value of the image that will be treated as transparent.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is 0.
     * </p>
     * </p>
     *
     * @param value The corresponding {@link java.awt.Color} value.
     */
    public void setChromaKey(Color value) { setChromaKeyInternal(DrColor.fromNativeColor(value)); }

    DrColor getChromaKeyInternal() { return (DrColor)fetchAttr(ShapeAttr.IMAGE_TRANSPARENT); }
    void setChromaKeyInternal(DrColor value) { setAttr(ShapeAttr.IMAGE_TRANSPARENT, value); }

    /**
     * Gets the brightness of the picture. The value for this property must be a number from 0.0 (dimmest) to 1.0 (brightest).
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is 0.5.
     * </p>
     * </p>
     *
     * @return The brightness of the picture.
     */
    public double getBrightness() { return mParent.getGraphicData().getBrightness(); }
    /**
     * Sets the brightness of the picture. The value for this property must be a number from 0.0 (dimmest) to 1.0 (brightest).
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is 0.5.
     * </p>
     * </p>
     *
     * @param value The brightness of the picture.
     */
    public void setBrightness(double value)
    {
        if ((value < 0.0) || (value > 1.0))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        mParent.getGraphicData().setBrightness(value);
    }

    /**
     * Gets the contrast for the specified picture. The value for this property must be a number from 0.0 (the least contrast) to 1.0 (the greatest contrast).
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is 0.5.
     * </p>
     * </p>
     *
     * @return The contrast for the specified picture.
     */
    public double getContrast() { return mParent.getGraphicData().getContrast(); }
    /**
     * Sets the contrast for the specified picture. The value for this property must be a number from 0.0 (the least contrast) to 1.0 (the greatest contrast).
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The default value is 0.5.
     * </p>
     * </p>
     *
     * @param value The contrast for the specified picture.
     */
    public void setContrast(double value)
    {
        if ((value < 0.0) || (value > 1.0))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "value");

        mParent.getGraphicData().setContrast(value);
    }

    /**
     * Determines whether an image will be displayed in black and white.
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
    public boolean getBiLevel() { return mParent.getGraphicData().getBiLevel(); }
    /**
     * Determines whether an image will be displayed in black and white.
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
    public void setBiLevel(boolean value) { mParent.getGraphicData().setBiLevel(value); }

    /**
     * Determines whether a picture will display in grayscale mode.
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
    public boolean getGrayScale() { return mParent.getGraphicData().getGrayScale(); }
    /**
     * Determines whether a picture will display in grayscale mode.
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
    public void setGrayScale(boolean value) { mParent.getGraphicData().setGrayScale(value); }

    /// <summary>
    /// Converts escher brightness to percent brightness in -0.5 to 0.5 range to 0.0 to 1.0 range.
    /// </summary>
    static double brightnessToPercent(double escherBrightness)
    {
        if ((escherBrightness < BRIGHTNESS_MIN) || (escherBrightness > BRIGHTNESS_MAX))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "escherBrightness");

        return escherBrightness + 0.5;
    }

    /// <summary>
    /// Converts percent brightness to escher brightness from 0.0 to 1.0 range to -0.5 to 0.5 range.
    /// </summary>
    static double percentToBrightness(double percent)
    {
        if ((percent < 0.0) || (percent > 1.0))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "percent");

        return percent - 0.5;
    }

    /// <summary>
    /// Uses somewhat complicated formula that I came up myself while observing values stored by escher.
    /// </summary>
    static double contrastToPercent(double escherContrast)
    {
        // FIX 18766. Although MS Word doesn't allow to enter contrast values less then 0% and greater then 100% via GUI,
        // it still processes them normally if they're already specified in the document, and it doesn't skip such
        // out-of-range contrast values while rendering, so we shouldn't check for ContrastMin value here either.

        if (escherContrast <= 1.0)
            return escherContrast / 2.0;
        else
            return (escherContrast - 0.5) / escherContrast;
    }

    /// <summary>
    /// Converts percent contrast to escher contrast.
    /// Uses somewhat complicated formula that I came up myself while observing values stored by escher.
    /// </summary>
    static double percentToContrast(double percent)
    {
        if ((percent < 0.0) || (percent > 1.0))
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "percent");

        if (percent <= 0.5)
        {
            return percent * 2.0;
        }
        else
        {
            if (percent < 1.0)
                return 0.5 / (1.0 - percent);
            else
                return Double.MAX_VALUE;
        }
    }

    byte[] loadImageBytes() throws Exception
    {
        return mImageDataCore.loadImageBytes();
    }

    /// <summary>
    /// True if <see cref="ChromaKey"/> is specified.
    /// </summary>
    boolean isChromaKeySpecified() { return mParent.getDirectShapeAttrInternal(ShapeAttr.IMAGE_TRANSPARENT) != null; }

    boolean hasImageBytes() throws Exception { return mImageDataCore.hasImageBytes(); }

    /// <summary>
    /// Gets the type of the image.
    /// </summary>
    /*FileFormat*/int getFileFormat() throws Exception { return mImageDataCore.getFileFormat(); }

    private Object fetchAttr(int key)
    {
        return mParent.fetchShapeAttrInternal(key);
    }

    private void setAttr(int key, Object value)
    {
        mParent.setShapeAttrInternal(key, value);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IBorderAttrSource.*/getDirectBorderAttr(int key)
    {
        return mParent.getDirectShapeAttrInternal(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Object /*IBorderAttrSource.*/fetchInheritedBorderAttr(int key)
    {
        return mParent.fetchInheritedShapeAttrInternal(key);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public void /*IBorderAttrSource.*/setBorderAttr(int key, Object value)
    {
        setAttr(key, value);
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public SortedList<Integer, Integer> /*IBorderAttrSource.*/getPossibleBorderKeys() { return G_IMAGE_BORDERS; }

    /// <summary>
    /// Parent attribute source.
    /// Typical implementer of <see cref="IShapeAttrSource" /> is <see cref="Shape" />.
    /// </summary>
    private /*final*/ ShapeBase mParent;

    /// <summary>
    /// Associated border collection.
    /// </summary>
    private BorderCollection mBordersCache;

    private static /*final*/ SortedList<Integer, Integer> G_IMAGE_BORDERS = new SortedList<Integer, Integer>();
    private /*final*/ ImageDataCore mImageDataCore;

    static final double CONTRAST_MIN = 0.0;
    static final double CONTRAST_MAX = 1.0;
    static final double BRIGHTNESS_MIN = -0.5;
    static final double BRIGHTNESS_MAX = 0.5;

    /// <summary>
    /// Static ctor.
    /// </summary>
    static/* ImageData()*/
    {
        G_IMAGE_BORDERS.add(BorderType.TOP, ShapeAttr.BORDER_TOP);
        G_IMAGE_BORDERS.add(BorderType.LEFT, ShapeAttr.BORDER_LEFT);
        G_IMAGE_BORDERS.add(BorderType.BOTTOM, ShapeAttr.BORDER_BOTTOM);
        G_IMAGE_BORDERS.add(BorderType.RIGHT, ShapeAttr.BORDER_RIGHT);
    }
}

