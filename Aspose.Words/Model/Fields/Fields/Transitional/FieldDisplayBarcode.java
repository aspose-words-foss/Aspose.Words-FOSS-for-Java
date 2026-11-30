// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 17/03/2015 by Vadim Polienko

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.msString;
import com.aspose.ms.System.StringComparison;


/**
 * Implements the DISPLAYBARCODE field.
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
 * Inserts a barcode.
 * </p>
 */
public class FieldDisplayBarcode extends Field implements IFieldCodeTokenInfoProvider
{
    private BarcodeParameters getBarcodeParameters()
    {
        BarcodeParameters parameters = new BarcodeParameters();
        parameters.setBarcodeType(getEffectiveBarcodeType());
        parameters.setBarcodeValue(getBarcodeValue());
        parameters.setSymbolHeight(getSymbolHeight());
        parameters.setForegroundColor(getForegroundColor());
        parameters.setBackgroundColor(getBackgroundColor());
        parameters.setSymbolRotation(getSymbolRotation());
        parameters.setScalingFactor(getScalingFactor());
        parameters.setPosCodeStyle(getPosCodeStyle());
        parameters.setCaseCodeStyle(getCaseCodeStyle());
        parameters.setErrorCorrectionLevel(getErrorCorrectionLevel());
        parameters.setDisplayText(getDisplayText());
        parameters.setAddStartStopChar(getAddStartStopChar());
        parameters.setFixCheckDigit(getFixCheckDigit());
        return parameters;
    }

    private String getEffectiveBarcodeType()
    {
        String barcodeType = getBarcodeType();

        if (msString.startsWith(barcodeType, "CODE128", StringComparison.ORDINAL_IGNORE_CASE))
            barcodeType = barcodeType.substring((0), (0) + (7));

        return barcodeType;
    }

    /*override*/ NodeRange getFakeResult() throws Exception
    {
        return FieldBarcodeUtil.getFakeResult(getType(), fetchDocument(), getBarcodeParameters());
    }

    /**
     * Gets the barcode value.
     *
     * @return The barcode value.
     */
    public String getBarcodeValue() { return getFieldCodeCache().getArgumentAsString(FieldBarcodeUtil.BARCODE_VALUE_ARGUMENT_INDEX); }
    /**
     * Sets the barcode value.
     *
     * @param value The barcode value.
     */
    public void setBarcodeValue(String value) throws Exception { getFieldCodeCache().setArgument(FieldBarcodeUtil.BARCODE_VALUE_ARGUMENT_INDEX, value); }

    /**
     * Gets the barcode type (QR, etc.)
     *
     * @return The barcode type (QR, etc.)
     */
    public String getBarcodeType() { return getFieldCodeCache().getArgumentAsString(FieldBarcodeUtil.BARCODE_TYPE_ARGUMENT_INDEX); }
    /**
     * Sets the barcode type (QR, etc.)
     *
     * @param value The barcode type (QR, etc.)
     */
    public void setBarcodeType(String value) throws Exception { getFieldCodeCache().setArgument(FieldBarcodeUtil.BARCODE_TYPE_ARGUMENT_INDEX, value); }

    /**
     * Gets the height of the symbol. The units are in TWIPS (1/1440 inch).
     *
     * @return The height of the symbol.
     */
    public String getSymbolHeight() { return getFieldCodeCache().getSwitchArgumentAsString(FieldBarcodeUtil.SYMBOL_HEIGHT_SWITCH); }
    /**
     * Sets the height of the symbol. The units are in TWIPS (1/1440 inch).
     *
     * @param value The height of the symbol.
     */
    public void setSymbolHeight(String value) throws Exception { getFieldCodeCache().setSwitch(FieldBarcodeUtil.SYMBOL_HEIGHT_SWITCH, value); }

    /**
     * Gets the rotation of the barcode symbol. Valid values are [0, 3]
     *
     * @return The rotation of the barcode symbol.
     */
    public String getSymbolRotation() { return getFieldCodeCache().getSwitchArgumentAsString(FieldBarcodeUtil.SYMBOL_ROTATION_SWITCH); }
    /**
     * Sets the rotation of the barcode symbol. Valid values are [0, 3]
     *
     * @param value The rotation of the barcode symbol.
     */
    public void setSymbolRotation(String value) throws Exception { getFieldCodeCache().setSwitch(FieldBarcodeUtil.SYMBOL_ROTATION_SWITCH, value); }

    /**
     * Gets a scaling factor for the symbol. The value is in whole percentage points and the valid values are [10, 1000]
     *
     * @return A scaling factor for the symbol.
     */
    public String getScalingFactor() { return getFieldCodeCache().getSwitchArgumentAsString(FieldBarcodeUtil.SCALING_FACTOR_SWITCH); }
    /**
     * Sets a scaling factor for the symbol. The value is in whole percentage points and the valid values are [10, 1000]
     *
     * @param value A scaling factor for the symbol.
     */
    public void setScalingFactor(String value) throws Exception { getFieldCodeCache().setSwitch(FieldBarcodeUtil.SCALING_FACTOR_SWITCH, value); }

    /**
     * Gets the foreground color of the barcode symbol. Valid values are in the range [0, 0xFFFFFF]
     *
     * @return The foreground color of the barcode symbol.
     */
    public String getForegroundColor() { return getFieldCodeCache().getSwitchArgumentAsString(FieldBarcodeUtil.FOREGROUND_COLOR_SWITCH); }
    /**
     * Sets the foreground color of the barcode symbol. Valid values are in the range [0, 0xFFFFFF]
     *
     * @param value The foreground color of the barcode symbol.
     */
    public void setForegroundColor(String value) throws Exception { getFieldCodeCache().setSwitch(FieldBarcodeUtil.FOREGROUND_COLOR_SWITCH, value); }

    /**
     * Gets the background color of the barcode symbol. Valid values are in the range [0, 0xFFFFFF]
     *
     * @return The background color of the barcode symbol.
     */
    public String getBackgroundColor() { return getFieldCodeCache().getSwitchArgumentAsString(FieldBarcodeUtil.BACKGROUND_COLOR_SWITCH); }
    /**
     * Sets the background color of the barcode symbol. Valid values are in the range [0, 0xFFFFFF]
     *
     * @param value The background color of the barcode symbol.
     */
    public void setBackgroundColor(String value) throws Exception { getFieldCodeCache().setSwitch(FieldBarcodeUtil.BACKGROUND_COLOR_SWITCH, value); }

    /**
     * Gets the style of a Point of Sale barcode (barcode types UPCA|UPCE|EAN13|EAN8). The valid values (case insensitive) are [STD|SUP2|SUP5|CASE].
     *
     * @return The style of a Point of Sale barcode (barcode types UPCA|UPCE|EAN13|EAN8).
     */
    public String getPosCodeStyle() { return getFieldCodeCache().getSwitchArgumentAsString(FieldBarcodeUtil.POS_CODE_STYLE_SWITCH); }
    /**
     * Sets the style of a Point of Sale barcode (barcode types UPCA|UPCE|EAN13|EAN8). The valid values (case insensitive) are [STD|SUP2|SUP5|CASE].
     *
     * @param value The style of a Point of Sale barcode (barcode types UPCA|UPCE|EAN13|EAN8).
     */
    public void setPosCodeStyle(String value) throws Exception { getFieldCodeCache().setSwitch(FieldBarcodeUtil.POS_CODE_STYLE_SWITCH, value); }

    /**
     * Gets the style of a Case Code for barcode type ITF14. The valid values are [STD|EXT|ADD]
     *
     * @return The style of a Case Code for barcode type ITF14.
     */
    public String getCaseCodeStyle() { return getFieldCodeCache().getSwitchArgumentAsString(FieldBarcodeUtil.CASE_CODE_STYLE_SWITCH); }
    /**
     * Sets the style of a Case Code for barcode type ITF14. The valid values are [STD|EXT|ADD]
     *
     * @param value The style of a Case Code for barcode type ITF14.
     */
    public void setCaseCodeStyle(String value) throws Exception { getFieldCodeCache().setSwitch(FieldBarcodeUtil.CASE_CODE_STYLE_SWITCH, value); }

    /**
     * Gets an error correction level of QR Code. Valid values are [0, 3].
     *
     * @return An error correction level of QR Code.
     */
    public String getErrorCorrectionLevel() { return getFieldCodeCache().getSwitchArgumentAsString(FieldBarcodeUtil.ERROR_CORRECTION_LEVEL_SWITCH); }
    /**
     * Sets an error correction level of QR Code. Valid values are [0, 3].
     *
     * @param value An error correction level of QR Code.
     */
    public void setErrorCorrectionLevel(String value) throws Exception { getFieldCodeCache().setSwitch(FieldBarcodeUtil.ERROR_CORRECTION_LEVEL_SWITCH, value); }

    /**
     * Gets whether to display barcode data (text) along with image.
     *
     * @return Whether to display barcode data (text) along with image.
     */
    public boolean getDisplayText() { return getFieldCodeCache().hasSwitch(FieldBarcodeUtil.DISPLAY_TEXT_SWITCH); }
    /**
     * Sets whether to display barcode data (text) along with image.
     *
     * @param value Whether to display barcode data (text) along with image.
     */
    public void setDisplayText(boolean value) throws Exception { getFieldCodeCache().setSwitch(FieldBarcodeUtil.DISPLAY_TEXT_SWITCH, value); }

    /**
     * Gets whether to add Start/Stop characters for barcode types NW7 and CODE39.
     *
     * @return Whether to add Start/Stop characters for barcode types NW7 and CODE39.
     */
    public boolean getAddStartStopChar() { return getFieldCodeCache().hasSwitch(FieldBarcodeUtil.ADD_START_STOP_CHAR_SWITCH); }
    /**
     * Sets whether to add Start/Stop characters for barcode types NW7 and CODE39.
     *
     * @param value Whether to add Start/Stop characters for barcode types NW7 and CODE39.
     */
    public void setAddStartStopChar(boolean value) throws Exception { getFieldCodeCache().setSwitch(FieldBarcodeUtil.ADD_START_STOP_CHAR_SWITCH, value); }

    /**
     * Gets whether to fix the check digit if it’s invalid.
     *
     * @return Whether to fix the check digit if it’s invalid.
     */
    public boolean getFixCheckDigit() { return getFieldCodeCache().hasSwitch(FieldBarcodeUtil.FIX_CHECK_DIGIT_SWITCH); }
    /**
     * Sets whether to fix the check digit if it’s invalid.
     *
     * @param value Whether to fix the check digit if it’s invalid.
     */
    public void setFixCheckDigit(boolean value) throws Exception { getFieldCodeCache().setSwitch(FieldBarcodeUtil.FIX_CHECK_DIGIT_SWITCH, value); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public /*FieldSwitchType*/int /*IFieldCodeTokenInfoProvider.*/getSwitchType(String switchName)
    {
        return FieldBarcodeUtil.getSwitchType(switchName);
    }
}

