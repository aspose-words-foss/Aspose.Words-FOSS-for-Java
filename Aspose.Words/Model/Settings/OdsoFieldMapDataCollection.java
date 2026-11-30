// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 03/10/2009 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ArgumentUtil;
import java.util.Iterator;
import com.aspose.ms.System.Collections.msArrayList;
import java.util.ArrayList;


/**
 * A typed collection of the {@link com.aspose.words.OdsoFieldMapData} objects.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/mail-merge-and-reporting/">
 * Mail Merge and Reporting
 * </a>
 *  documentation article.
 * </p>
 *
 * @see com.aspose.words.OdsoFieldMapData
 * @see com.aspose.words.Odso#getFieldMapDatas()
 * @see com.aspose.words.Odso#setFieldMapDatas(com.aspose.words.OdsoFieldMapDataCollection)
 */
public class OdsoFieldMapDataCollection implements Iterable<OdsoFieldMapData>
{
    /**
     * Gets the number of elements contained in the collection.
     *
     * @return The number of elements contained in the collection.
     */
    public int getCount() { return mItems.size(); }

    /**
     * Gets an item in this collection.
     *
     * @return An item in this collection.
     */
    public OdsoFieldMapData get(int index) { return mItems.get(index); }
    /**
     * Sets an item in this collection.
     *
     * @param value An item in this collection.
     */
    public void set(int index, OdsoFieldMapData value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        mItems.set(index, value);
    }

    /**
     * Returns an iterator object that can be used to iterate over all items in the collection.
     */
    public Iterator<OdsoFieldMapData> iterator()
    {
        return mItems.iterator();
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /**
     * Adds an object to the end of this collection.
     *
     * @param value The object to add. Cannot be {@code null}.
     */
    public int add(OdsoFieldMapData value)
    {
        ArgumentUtil.checkNotNull(value, "value");
        msArrayList.add(mItems, value);
        return mItems.size() - 1;
    }

    /**
     * Removes all elements from this collection.
     */
    public void clear()
    {
        mItems.clear();
    }

    /**
     * Removes the element at the specified index.
     *
     * @param index The zero-based index of the element.
     */
    public void removeAt(int index)
    {
        mItems.remove(index);
    }

    /// <summary>
    /// In the DOC file, a valid field map data collection must contain 30 elements and they 
    /// must have predefined merge field names in a specific order. 
    /// This method rearranges this contents of this collection so it becomes valid from the DOC format point of view.
    /// </summary>
    void makeValid()
    {
        if (getCount() == 0)
            return;

        // We will temporarily place all data into this array.
        OdsoFieldMapData[] validMap = new OdsoFieldMapData[VALID_MAP_LENGTH];

        for (OdsoFieldMapData fieldMapData : this)
        {
            // Take every item from the original collection and attempt to find its presrcribed position from its name and place in the temp array.
            if (fieldMapData.getType() != OdsoFieldMappingType.NULL)
            {
                /*PredefinedMergeFieldName*/int predefined = MailMergeEnum.stringToPredefinedMergeFieldName(fieldMapData.getMappedName());
                if (predefined != PredefinedMergeFieldName.INVALID)
                    validMap[(int)predefined] = fieldMapData;
            }
        }

        // Remaining null elements in the temp array should be filled with empty mappings.
        for (int i = 0; i < validMap.length; i++)
        {
            if (validMap[i] == null)
                validMap[i] = new OdsoFieldMapData();
        }

        // Now copy the valid temp array into this collection.
        this.clear();
        for (OdsoFieldMapData fieldMapData : validMap)
            this.add(fieldMapData);
    }

    private /*final*/ ArrayList<OdsoFieldMapData> mItems = new ArrayList<OdsoFieldMapData>();

    static final int VALID_MAP_LENGTH = 30;
}

