// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 17/02/2006 by Roman Korchagin


package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Specifies the type (format) of an image in a Microsoft Word document.
 *
 * @see com.aspose.words.ImageData#getImageType()
 */
public /*enum*/ final class ImageType
{
    private ImageType(){}
    
    /**
     * The is no image data.
     */
    public static final int NO_IMAGE = 0;
    /**
     * An unknown image type or image type that cannot be directly stored inside a Microsoft Word document.
     */
    public static final int UNKNOWN = 1;
    /**
     * Windows Enhanced Metafile.
     */
    public static final int EMF = 2;
    /**
     * Windows Metafile.
     */
    public static final int WMF = 3;
    /**
     * Macintosh PICT. An existing image will be preserved in a document, but inserting new PICT images into a document is not supported.
     */
    public static final int PICT = 4;
    /**
     * JPEG JFIF.
     */
    public static final int JPEG = 5;
    /**
     * Portable Network Graphics.
     */
    public static final int PNG = 6;
    /**
     * Windows Bitmap.
     */
    public static final int BMP = 7;
    /**
     * Encapsulated PostScript.
     */
    public static final int EPS = 8;
    /**
     * WebP.
     */
    public static final int WEB_P = 9;
    /**
     * GIF
     */
    public static final int GIF = 10;
    // <dev>
    // I've seen image type 18. It was actually JPEG. We support it, but no need to show in the public API.
    // </dev>

    
    /// <summary>
    /// Returns JAVA_STYLE string representation of integer ImageType value.
    /// </summary>
    public static String getName(/*ImageType*/int imageType)
    {
    	switch (imageType)
    	{
    		case NO_IMAGE: return "NO_IMAGE";
    		case UNKNOWN: return "UNKNOWN";
    		case EMF: return "EMF";
    		case WMF: return "WMF";
    		case PICT: return "PICT";
    		case JPEG: return "JPEG";
    		case PNG: return "PNG";
    		case BMP: return "BMP";
    		case EPS: return "EPS";
    		case WEB_P: return "WEB_P";
    		case GIF: return "GIF";
    		default: return "Unknown ImageType value.";
    	}
    }
    
    /// <summary>
    /// Returns DotNetStyle string representation of integer ImageType value.
    /// </summary>
    public static String toString(/*ImageType*/int imageType)
    {
    	switch (imageType)
    	{
    		case NO_IMAGE: return "NoImage";
    		case UNKNOWN: return "Unknown";
    		case EMF: return "Emf";
    		case WMF: return "Wmf";
    		case PICT: return "Pict";
    		case JPEG: return "Jpeg";
    		case PNG: return "Png";
    		case BMP: return "Bmp";
    		case EPS: return "Eps";
    		case WEB_P: return "WebP";
    		case GIF: return "Gif";
    		default: return "Unknown ImageType value.";
    	}
    }
    
    /// <summary>
    /// Returns integer representation by ImageType name.
    /// </summary>
    public static /*ImageType*/int fromName(String imageTypeName)
    {
    	if ("NO_IMAGE".equals(imageTypeName)) return NO_IMAGE;
    	if ("UNKNOWN".equals(imageTypeName)) return UNKNOWN;
    	if ("EMF".equals(imageTypeName)) return EMF;
    	if ("WMF".equals(imageTypeName)) return WMF;
    	if ("PICT".equals(imageTypeName)) return PICT;
    	if ("JPEG".equals(imageTypeName)) return JPEG;
    	if ("PNG".equals(imageTypeName)) return PNG;
    	if ("BMP".equals(imageTypeName)) return BMP;
    	if ("EPS".equals(imageTypeName)) return EPS;
    	if ("WEB_P".equals(imageTypeName)) return WEB_P;
    	if ("GIF".equals(imageTypeName)) return GIF;
    	throw new IllegalArgumentException("Unknown ImageType name.");
    }
    
    /// <summary>
    /// Returns array of ImageType values.
    /// </summary>
    public static int[] getValues()
    {
    	return new int[]
    	{
    		NO_IMAGE,
    		UNKNOWN,
    		EMF,
    		WMF,
    		PICT,
    		JPEG,
    		PNG,
    		BMP,
    		EPS,
    		WEB_P,
    		GIF,
    	};
    }

    public static final int length = 11;
}

