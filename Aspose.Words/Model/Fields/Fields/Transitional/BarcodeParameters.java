// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 17/03/2015 by Vadim Polienko

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********


/**
 * Container class for barcode parameters to pass-through to BarcodeGenerator.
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
 * The set of parameters are according to DISPLAYBARCODE field options. See the exact list at
 * <a href="https://msdn.microsoft.com/en-us/library/hh745901(v=office.12).aspx">
 * </a>
 * </p>
 */
public class BarcodeParameters
{
    /**
     * Bar code type.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getBarcodeType() { return mBarcodeType; };
    /**
     * Bar code type.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setBarcodeType(String value) { mBarcodeType = value; };

    private String mBarcodeType;

    /**
     * Data to be encoded.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getBarcodeValue() { return mBarcodeValue; };
    /**
     * Data to be encoded.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setBarcodeValue(String value) { mBarcodeValue = value; };

    private String mBarcodeValue;

    /**
     * Bar code image height (in twips - 1/1440 inches)
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getSymbolHeight() { return mSymbolHeight; };
    /**
     * Bar code image height (in twips - 1/1440 inches)
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setSymbolHeight(String value) { mSymbolHeight = value; };

    private String mSymbolHeight;

    /**
     * Bar code foreground color (0x000000 - 0xFFFFFF)
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getForegroundColor() { return mForegroundColor; };
    /**
     * Bar code foreground color (0x000000 - 0xFFFFFF)
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setForegroundColor(String value) { mForegroundColor = value; };

    private String mForegroundColor;

    /**
     * Bar code background color (0x000000 - 0xFFFFFF)
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getBackgroundColor() { return mBackgroundColor; };
    /**
     * Bar code background color (0x000000 - 0xFFFFFF)
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setBackgroundColor(String value) { mBackgroundColor = value; };

    private String mBackgroundColor;

    /**
     * Rotation of the barcode symbol. Valid values are [0, 3].
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getSymbolRotation() { return mSymbolRotation; };
    /**
     * Rotation of the barcode symbol. Valid values are [0, 3].
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setSymbolRotation(String value) { mSymbolRotation = value; };

    private String mSymbolRotation;

    /**
     * Scaling factor for the symbol. The value is in whole percentage points and the valid values are [10, 1000].
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getScalingFactor() { return mScalingFactor; };
    /**
     * Scaling factor for the symbol. The value is in whole percentage points and the valid values are [10, 1000].
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setScalingFactor(String value) { mScalingFactor = value; };

    private String mScalingFactor;

    /**
     * Style of a Point of Sale barcode (barcode types UPCA|UPCE|EAN13|EAN8). The valid values (case insensitive) are [STD|SUP2|SUP5|CASE].
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getPosCodeStyle() { return mPosCodeStyle; };
    /**
     * Style of a Point of Sale barcode (barcode types UPCA|UPCE|EAN13|EAN8). The valid values (case insensitive) are [STD|SUP2|SUP5|CASE].
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setPosCodeStyle(String value) { mPosCodeStyle = value; };

    private String mPosCodeStyle;

    /**
     * Style of a Case Code for barcode type ITF14. The valid values are [STD|EXT|ADD]
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getCaseCodeStyle() { return mCaseCodeStyle; };
    /**
     * Style of a Case Code for barcode type ITF14. The valid values are [STD|EXT|ADD]
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setCaseCodeStyle(String value) { mCaseCodeStyle = value; };

    private String mCaseCodeStyle;

    /**
     * Error correction level of QR Code. Valid values are [0, 3].
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getErrorCorrectionLevel() { return mErrorCorrectionLevel; };
    /**
     * Error correction level of QR Code. Valid values are [0, 3].
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setErrorCorrectionLevel(String value) { mErrorCorrectionLevel = value; };

    private String mErrorCorrectionLevel;

    /**
     * Whether to display barcode data (text) along with image.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getDisplayText() { return mDisplayText; };
    /**
     * Whether to display barcode data (text) along with image.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setDisplayText(boolean value) { mDisplayText = value; };

    private boolean mDisplayText;

    /**
     * Whether to add Start/Stop characters for barcode types NW7 and CODE39.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getAddStartStopChar() { return mAddStartStopChar; };
    /**
     * Whether to add Start/Stop characters for barcode types NW7 and CODE39.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setAddStartStopChar(boolean value) { mAddStartStopChar = value; };

    private boolean mAddStartStopChar;

    /**
     * Whether to fix the check digit if it’s invalid.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getFixCheckDigit() { return mFixCheckDigit; };
    /**
     * Whether to fix the check digit if it’s invalid.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void setFixCheckDigit(boolean value) { mFixCheckDigit = value; };

    private boolean mFixCheckDigit;

    // Below are parameters for old-fashioned Barcode field.

    /**
     * Barcode postal address.
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getPostalAddress() { return mPostalAddress; };
    /**
     * Barcode postal address.
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setPostalAddress(String value) { mPostalAddress = value; };

    private String mPostalAddress;

    /**
     * Whether {@link com.aspose.words.BarcodeParameters#getPostalAddress()} / {@link com.aspose.words.BarcodeParameters#setPostalAddress(java.lang.String)} is the name of a bookmark.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isBookmark() { return mIsBookmark; };
    /**
     * Whether {@link com.aspose.words.BarcodeParameters#getPostalAddress()} / {@link com.aspose.words.BarcodeParameters#setPostalAddress(java.lang.String)} is the name of a bookmark.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void isBookmark(boolean value) { mIsBookmark = value; };

    private boolean mIsBookmark;

    /**
     * Type of a Facing Identification Mark (FIM).
     *
     * @return The corresponding {@link java.lang.String} value.
     */
    public String getFacingIdentificationMark() { return mFacingIdentificationMark; };
    /**
     * Type of a Facing Identification Mark (FIM).
     *
     * @param value The corresponding {@link java.lang.String} value.
     */
    public void setFacingIdentificationMark(String value) { mFacingIdentificationMark = value; };

    private String mFacingIdentificationMark;

    /**
     * Whether {@link com.aspose.words.BarcodeParameters#getPostalAddress()} / {@link com.aspose.words.BarcodeParameters#setPostalAddress(java.lang.String)} is a U.S. postal address.
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isUSPostalAddress() { return mIsUSPostalAddress; };
    /**
     * Whether {@link com.aspose.words.BarcodeParameters#getPostalAddress()} / {@link com.aspose.words.BarcodeParameters#setPostalAddress(java.lang.String)} is a U.S. postal address.
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void isUSPostalAddress(boolean value) { mIsUSPostalAddress = value; };

    private boolean mIsUSPostalAddress;
}

