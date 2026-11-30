// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 26/05/2005 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.HashSetGeneric;
import com.aspose.Pair;
import com.aspose.ms.System.msObject;
import com.aspose.ms.System.msInt;


/**
 * Represents formatting of a list.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-lists/">
 * Working with Lists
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
 * A list in a Microsoft Word document is a set of list formatting properties. Each list can have up to 9 levels and formatting properties, such as number style, start value, indent, tab position etc are defined separately for each level.
 * </p>
 * <p>
 * A {@link com.aspose.words.List} object always belongs to the {@link com.aspose.words.ListCollection} collection.
 * </p>
 * <p>
 * To create a new list, use the Add methods of the {@link com.aspose.words.ListCollection} collection.
 * </p>
 * <p>
 * To modify formatting of a list, use {@link com.aspose.words.ListLevel} objects found in the {@link com.aspose.words.List#getListLevels()} collection.
 * </p>
 * <p>
 * To apply or remove list formatting from a paragraph, use {@link com.aspose.words.ListFormat}.
 * </p>
 * </p>
 *
 * @see com.aspose.words.ListCollection
 * @see com.aspose.words.ListLevel
 * @see com.aspose.words.ListFormat
 */
// TODO: When overriding Equals, you must also override GetHashCode to guarantee correct behavior with hashtables.
public class List implements Comparable<List>, Cloneable
{
    /// <summary>
    /// Ctor.
    /// </summary>
    /// <param name="document">Need to know the parent document because a list is only valid in a context of a document.</param>
    /// <param name="listId">List id once assigned is never changed later, so assign at ctor.</param>
    List(DocumentBase document, int listId)
    {
        mDocument = document;
        mListId = listId;
    }

    /// <summary>
    /// Ctor to create a list used to maintain LISTNUM or AUTONUM field functionality.
    /// </summary>
    List(ListDef listDef, int listId)
    {
        mListDefCache = listDef;
        mDocument = listDef.getDocument();
        mListDefId = listDef.getListDefId();
        mListId = listId;
    }

    /// <summary>
    /// Creates a clone of the list with a new listId.
    /// The new list still refers to the original list definition.
    /// </summary>
    List deepClone(DocumentBase document, int listId)
    {
        List lhs = (List)memberwiseClone();

        lhs.mDocument = document;
        lhs.mListId = listId;
        lhs.mListDefCache = null;

        lhs.mOverrides = new ListLevelOverrideCollection();
        for (ListLevelOverride item : mOverrides)
            lhs.mOverrides.add(item.deepClone(document));

        return lhs;
    }

    /**
     * Compares with the specified list.
     */
    public boolean equals(List list)
    {
        return equalsCore(list, new HashSetGeneric<Pair>());
    }

    /**
     * Determines whether the specified object is equal in value to the current object.
     */
    public /*override*/ boolean equals(Object obj)
    {
        if (msObject.referenceEquals(null, obj))
            return false;
        if (msObject.referenceEquals(this, obj))
            return true;
        if (List.class != obj.getClass())
            return false;

        return equals((List)obj);
    }

    /**
     * Calculates hash code for this list object.
     */
    public /*override*/ int hashCode()
    {
        int hashCode = getListDef().hashCode();
        hashCode = (hashCode * 397) ^ getOverrides().hashCode();
        return hashCode;
    }

    /// <summary>
    /// Core method for comparing with the specified list.
    /// </summary>
    /// <param name="list">List that will be compared with this list.</param>
    /// <param name="alreadyComparedLinkedStyles">HashSet for collecting already compared styles to avoid dead loops.</param>
    boolean equalsCore(List list, HashSetGeneric<Pair> alreadyComparedLinkedStyles)
    {
        if (list == null)
            return false;

        if (!getListDef().equalsCore(list.getListDef(), alreadyComparedLinkedStyles))
            return false;

        if (!getOverrides().equalsCore(list.getOverrides(), alreadyComparedLinkedStyles))
            return false;

        return true;
    }

    /// <summary>
    /// Don't use this method if list is already added to list collection.
    /// </summary>
    void setListId(int listId)
    {
        mListId = listId;
    }

    ListLevelOverrideCollection getOverrides() { return mOverrides; }

    /**
     * Gets the unique identifier of the list.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * You do not normally need to use this property. But if you use it, you normally do so in conjunction with the {@link com.aspose.words.ListCollection#getListByListId(int)} method to find a list by its identifier.
     * </p>
     * </p>
     *
     * @return The unique identifier of the list.
     */
    public int getListId() { return mListId; }

    /**
     * Gets the owner document.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * A list always has a parent document and is valid only in the context of that document.
     * </p>
     * </p>
     *
     * @return The owner document.
     */
    public DocumentBase getDocument() { return mDocument; }

    /**
     * Returns {@code true} when the list contains 9 levels; {@code false} when 1 level.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The lists that you create with Aspose.Words are always multi-level lists and contain 9 levels.
     * </p>
     * <p>
     * Microsoft Word 2003 and later always create multi-level lists with 9 levels. But in some documents, created with earlier versions of Microsoft Word you might encounter lists that have 1 level only.
     * </p>
     * </p>
     *
     * @return {@code true} when the list contains 9 levels; {@code false} when 1 level.
     */
    public boolean isMultiLevel() { return (getListDef().getListType() != ListType.SINGLE_LEVEL); }

    /**
     * Gets the collection of list levels for this list.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Use this property to access and modify formatting individual to each level of the list.
     * </p>
     * </p>
     *
     * @return The collection of list levels for this list.
     */
    public ListLevelCollection getListLevels() { return getListDef().getTerminalListDef().getLevels(); }

    /// <summary>
    /// This never returns null. If a list points to a non-existant list definition,
    /// a new default list definition is created automatically on first access.
    /// </summary>
    ListDef getListDef()
    {
        if (mListDefCache == null)
            mListDefCache = mDocument.getLists().fetchListDefByListDefId(mListDefId);

        return mListDefCache;
    }

    /// <summary>
    /// Clears cache of ListDef.
    /// </summary>
    void clearListDefCache()
    {
        mListDefCache = null;
    }

    /**
     * Specifies whether list should be restarted at each section. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This option is supported only in RTF, DOC and DOCX document formats.
     * </p>
     * <p>
     * This option will be written to DOCX only if {@link com.aspose.words.OoxmlCompliance} is higher then {@link com.aspose.words.OoxmlCompliance#ECMA_376_2006}.
     * </p>
     * </p>
     *
     * @return The corresponding {@code boolean} value.
     */
    public boolean isRestartAtEachSection() { return getListDef().isRestartAtEachSection(); }
    /**
     * Specifies whether list should be restarted at each section. Default value is {@code false}.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * This option is supported only in RTF, DOC and DOCX document formats.
     * </p>
     * <p>
     * This option will be written to DOCX only if {@link com.aspose.words.OoxmlCompliance} is higher then {@link com.aspose.words.OoxmlCompliance#ECMA_376_2006}.
     * </p>
     * </p>
     *
     * @param value The corresponding {@code boolean} value.
     */
    public void isRestartAtEachSection(boolean value)
    {
        getListDef().isRestartAtEachSection(value);
        if (value)
            OoxmlComplianceInfo.markAsHasDocxExtensionsOf(getDocument().fetchDocument(), MsWordVersionCore.WORD_2013);
    }

    /**
     * Returns {@code true} if this list is a definition of a list style.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When this property is {@code true}, the {@link com.aspose.words.List#getStyle()} property returns the list style that this list defines.
     * </p>
     * <p>
     * By modifying properties of a list that defines a list style, you modify the properties of the list style.
     * </p>
     * <p>
     * A list that is a definition of a list style cannot be applied directly to paragraphs to make them numbered.
     * </p>
     * </p>
     *
     * @see com.aspose.words.List#getStyle()
     * @see com.aspose.words.List#isListStyleReference()
     * @return {@code true} if this list is a definition of a list style.
     */
    public boolean isListStyleDefinition() { return getListDef().isListStyleDefinition(); }

    /**
     * Returns {@code true} if this list is a reference to a list style.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Note, modifying properties of a list that is a reference to list style has no effect. The list formatting specified in the list style itself always takes precedence.
     * </p>
     * </p>
     *
     * @see com.aspose.words.List#getStyle()
     * @see com.aspose.words.List#isListStyleDefinition()
     * @return {@code true} if this list is a reference to a list style.
     */
    public boolean isListStyleReference() { return getListDef().isListStyleReference(); }

    /**
     * Gets the list style that this list references or defines.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * If this list is not associated with a list style, the property will return {@code null}.
     * </p>
     * <p>
     * A list could be a reference to a list style, in this case {@link com.aspose.words.List#isListStyleReference()} will be {@code true}.
     * </p>
     * <p>
     * A list could be a definition of a list style, in this case {@link com.aspose.words.List#isListStyleDefinition()} will be {@code true}. Such a list cannot be applied to paragraphs in the document directly.
     * </p>
     * </p>
     *
     * @return The list style that this list references or defines.
     */
    public Style getStyle()
    {
        // In the model, ListDef does not refer to the Nil style, it can refer to the NoList style.
        // But for the public interface it is better if we return null in this case.
        if (getListDef().getListStyleIstd() != StyleIndex.NO_LIST)
            return getListDef().getStyle();
        else
            return null;
    }

    /// <summary>
    /// The identifier of the list definition this list refers to.
    /// Be careful to set this only to list definition identifiers that are valid within this document.
    /// </summary>
    int getListDefId() { return mListDefId; }
    void setListDefId(int value) { mListDefId = value; }

    /// <summary>
    /// Gets or sets a durable identifier of the list.
    /// </summary>
    /// <dev>
    /// [MS-DOCX] 2.8.2.1 durableId attribute.
    /// </dev>
    int getDurableId() { return mDurableId; };
    void setDurableId(int value) { mDurableId = value; };

    private int mDurableId;

    /// <summary>
    /// Returns override object if present for the specified list level.
    /// If there is no override for the specified list level, returns null.
    /// </summary>
    ListLevelOverride getOverride(int level)
    {
        for (ListLevelOverride levelOverride : getOverrides())
        {
            if (levelOverride.getListLevel().getLevelNumber() == level)
                return levelOverride;
        }
        return null;
    }

    /// <summary>
    /// Returns the "start at" override object if present for the specified list level.
    /// If there is no override for the specified list level, returns null.
    /// </summary>
    private ListLevelOverride getStartAtOverride(int level)
    {
        for (ListLevelOverride levelOverride : getOverrides())
        {
            if ((levelOverride.getListLevel().getLevelNumber() == level) && levelOverride.IsStartAt)
                return levelOverride;
        }
        return null;
    }

    /// <summary>
    /// Returns the "formatting" override object if present for the specified list level.
    /// If there is no override for the specified list level, returns null.
    /// </summary>
    ListLevelOverride getFormattingOverride(int level)
    {
        // FIX 17717. When ListDef.ListType is singleLevel, get 0-th levelOverride.ListLevel, regardless the requested level.
        int overrideLvlNumber = isMultiLevel() ? level : 0;

        for (ListLevelOverride levelOverride : getOverrides())
        {
            if ((levelOverride.getListLevel().getLevelNumber() == overrideLvlNumber) && levelOverride.IsFormatting)
                return levelOverride;
        }
        return null;
    }

    boolean isStartAtOverridden(int level)
    {
        return (getStartAtOverride(level) != null);
    }

    /// <summary>
    /// Determines the start number according to list level overrides and list definition.
    /// </summary>
    int getStartAtOverrideAware(int level)
    {
        ListLevelOverride over = getStartAtOverride(level);
        if (over != null)
            return over.getStartAtReal();

        // FIX 15226, 17658. We must rely on TerminalListDef Levels in a common situation.
        // But in the case, when StyleReference ListDef has its own ListLevels, we must rely on
        // the own ListLevels.
        ListLevelCollection listLevels = getListDef().getListLevels();

        // FIX 21255. Rely on TerminalListDef levels when we have no list levels.
        if (listLevels.getCount() == 0)
            listLevels = getListDef().getTerminalListDef().getLevels();

        return listLevels.fetchListLevel(level).getStartAt();
    }

    ListLevel getListLevelOverrideAware(int level)
    {
        ListLevelOverride over = getFormattingOverride(level);
        return (over != null) ? over.getListLevel() : getListLevels().fetchListLevel(level);
    }

    /// <summary>
    /// Returns <c>true</c> if expected List are same actual List.
    /// </summary>
    /// <remarks>
    /// AM. We already have new List.Equals(List) implementation.
    /// I tried to switch to new method but failed to do this as it's something wrong
    /// with copying list referenced styles.
    /// </remarks>
    static boolean areSameLegacyLists(List expected, List actual)
    {
        boolean equalStyle = true;
        if (expected.getListLevels().getCount() != actual.getListLevels().getCount())
            return false;
        for (int i = 0; i < expected.getListLevels().getCount(); i++)
        {
            if(!ListLevel.areSameLegacyListLevels(expected.getListLevels().get(i), actual.getListLevels().get(i)))
            {
                equalStyle = false;
                break;
            }
        }
        return equalStyle;
    }

    /**
     * Compares the specified list to the current list.
     */
    public int compareTo(List other)
    {
        return msInt.compareTo(getListId(), other.getListId());
    }

    /**
     * Returns true if the current list and the given list are created from the same template.
     */
    public boolean hasSameTemplate(List other)
    {
        return (getListDefId() == other.getListDefId());
    }

    private DocumentBase mDocument;
    private int mListId;
    private int mListDefId;
    /// <summary>
    /// Cached pointer to list definition for speed.
    /// </summary>
    private ListDef mListDefCache;
    private ListLevelOverrideCollection mOverrides = new ListLevelOverrideCollection();

    //JAVA-added .Net MemberwiseClone emulation
    protected Object memberwiseClone()
    {
        try { return clone(); }
        catch (CloneNotSupportedException e) { throw new IllegalStateException(e); }
    }
}

