// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 28/09/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.DictionaryExtension;
import java.util.LinkedHashMap;
import java.util.Map;
import com.aspose.ms.System.Collections.msDictionary;
import java.util.Iterator;


/**
 * Provides typed access to {@link com.aspose.words.FootnoteSeparator} nodes of a document.
 */
public class FootnoteSeparatorCollection implements Iterable<FootnoteSeparator>, Cloneable
{
    /**
     * Retrieves a {@link com.aspose.words.FootnoteSeparator} of the specified type.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * Returns {@code null} if the footnote/endnote separator of the specified type is not found.
     * </p>
     *
     * @return The corresponding {@link com.aspose.words.FootnoteSeparator} value.
     */
    public FootnoteSeparator getByFootnoteSeparatorType(/*FootnoteSeparatorType*/int separatorType) { return DictionaryExtension.getValueOrNull(mItems, separatorType); }

    void add(FootnoteSeparator footnoteSeparator)
    {
        mItems.put(footnoteSeparator.getSeparatorType(), footnoteSeparator);
    }

    /// <summary>
    /// Makes a deep clone of the collection.
    /// Suitable only when copying a complete document.
    /// </summary>
    FootnoteSeparatorCollection deepClone(DocumentBase dstDoc, INodeCloningListener nodeCloningListener)
    {
        FootnoteSeparatorCollection lhs = (FootnoteSeparatorCollection)this.memberwiseClone();
        lhs.mItems = new LinkedHashMap<Integer, FootnoteSeparator>();
        for (Map.Entry<Integer, FootnoteSeparator> pair : mItems.entrySet())
        {
            FootnoteSeparator separator = pair.getValue();

            FootnoteSeparator dstSeparator = (FootnoteSeparator)separator.deepClone(true, nodeCloningListener);
            dstSeparator.setDocument(dstDoc);

            msDictionary.add(lhs.mItems, pair.getKey(), dstSeparator);
        }

        return lhs;
    }

    int getCount() { return mItems.size(); }

    /// <summary>
    /// Indicates that all separators in collection have default formatting.
    /// </summary>
    boolean isDefault()
    {
        for (FootnoteSeparator footnoteSeparator : this)
            if (!footnoteSeparator.isDefault())
                return false;

        return true;
    }

    public Iterator<FootnoteSeparator> iterator()
    {
        return mItems.values().iterator();
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    private LinkedHashMap<Integer, FootnoteSeparator> mItems = new LinkedHashMap<Integer, FootnoteSeparator>();

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

