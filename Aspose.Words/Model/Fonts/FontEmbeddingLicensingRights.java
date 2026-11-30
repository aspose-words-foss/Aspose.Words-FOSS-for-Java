// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 21/07/2024 by Konstantin Kornilov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.FontFsType;


/**
 * Represents embedding licensing rights for the font.
 * <p>
 * <strong>
 * Remarks:
 * </strong>
 * </p>
 * <p>
 * To learn more, visit the
 * <a href="https://learn.microsoft.com/en-us/typography/opentype/spec/os2#fstype">
 * OpenType specification section
 * </a>
 * on Microsoft Typography portal.
 * </p>
 */
public class FontEmbeddingLicensingRights
{
    FontEmbeddingLicensingRights(
        /*FontEmbeddingUsagePermissions*/int embeddingUsagePermissions,
        boolean noSubsetting,
        boolean bitmapEmbeddingOnly)
    {
        mEmbeddingUsagePermissions = embeddingUsagePermissions;
        mNoSubsetting = noSubsetting;
        mBitmapEmbeddingOnly = bitmapEmbeddingOnly;
    }

    static FontEmbeddingLicensingRights fromFsType(FontFsType fsType)
    {
        return new FontEmbeddingLicensingRights(
            EnumConverter.fontEmbeddingUsagePermissionsFromCore(fsType.getPermissions()),
            fsType.getNoSubsetting(),
            fsType.getBitmapEmbeddingOnly());
    }

    /**
     * Usage permissions.
     *
     * @return The corresponding {@code int} value. The returned value is one of {@link com.aspose.words.FontEmbeddingUsagePermissions} constants.
     */
    public /*FontEmbeddingUsagePermissions*/int getEmbeddingUsagePermissions() { return mEmbeddingUsagePermissions; };

    private /*FontEmbeddingUsagePermissions*/int mEmbeddingUsagePermissions;

    /**
     * Indicates the "No subsetting" restriction.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * When this flag is set, the font must not be subsetted prior to embedding. Other embedding restrictions also apply.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getNoSubsetting() { return mNoSubsetting; };

    private  boolean mNoSubsetting;

    /**
     * Indicates the "Bitmap embedding only" restriction.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * When this bit is set, only bitmaps contained in the font may be embedded. No outline data may be embedded. If there are no bitmaps available in the font, then the font is considered unembeddable and the embedding services will fail. Other embedding restrictions also apply.
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean getBitmapEmbeddingOnly() { return mBitmapEmbeddingOnly; };

    private  boolean mBitmapEmbeddingOnly;
}

