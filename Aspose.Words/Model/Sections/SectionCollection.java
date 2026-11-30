// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 11/07/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Collections.msArrayList;


/**
 * A collection of {@link com.aspose.words.Section} objects in the document.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-sections/">
 * Working with Sections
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
 * A Microsoft Word document can contain multiple sections. To create a section in a Microsoft Word, select the Insert/Break command and select a break type. The break specifies whether section starts on a new page or on the same page.
 * </p>
 * <p>
 * Programmatically inserting and removing sections can be used to customize documents produced during mail merge. If a document needs to have different content or parts of the content depending on some criteria, then you can create a "master" document that contains multiple sections and delete some of the sections before or after mail merge.
 * </p>
 * </p>
 */
public class SectionCollection extends NodeCollection<Section>
{
    SectionCollection(CompositeNode parent)
    {
    	super(parent, NodeType.SECTION, false);
	
    }

    /**
     * Retrieves a section at the given index.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The index is zero-based.
     * </p>
     * <p>
     * Negative indexes are allowed and indicate access from the back of the collection. For example -1 means the last item, -2 means the second before last and so on.
     * </p>
     * <p>
     * If index is greater than or equal to the number of items in the list, this returns a null reference.
     * </p>
     * <p>
     * If index is negative and its absolute value is greater than the number of items in the list, this returns a null reference.
     * </p>
     * </p>
     *
     * @param index An index into the list of sections.
     * @return The corresponding {@link com.aspose.words.Section} value.
     */
    public /*new*/ Section get(int index) { return (Section)super.get(index); }

    /**
     * Copies all sections from the collection to a new array of sections.
     *
     * @return An array of sections.
     */
    public /*new*/ Section[] toArray()
    {
        return msArrayList.toArray(this.<Section>toList(), new Section[0]);
    }
}

