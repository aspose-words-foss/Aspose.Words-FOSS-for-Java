// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 15/01/2013 by Ivan Lyagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.NoSuchElementException;
import com.aspose.Debug;
import java.util.Iterator;
import java.util.ArrayList;
import com.aspose.ms.System.Collections.msArrayList;


/**
 * A collection of {@link com.aspose.words.Field} objects that represents the fields in the specified range.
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
 * <p>
 * An instance of this collection iterates fields which start fall within the specified range.
 * </p>
 * <p>
 * The {@link com.aspose.words.FieldCollection} collection does not own the fields it contains, rather, is just a selection of fields.
 * </p>
 * <p>
 * The {@link com.aspose.words.FieldCollection} collection is "live", i.e. changes to the children of the node object that it was created from are immediately reflected in the fields returned by the {@link com.aspose.words.FieldCollection} properties and methods.
 * </p>
 * </p>
 */
public class FieldCollection implements Iterable<Field>
{
    /// <summary>
    /// Ctor.
    /// </summary>
    /// <param name="parent"></param>
    FieldCollection(Node parent)
    {
        mFieldStarts = parent.isComposite()
            ? ((CompositeNode)parent).getChildNodes(NodeType.FIELD_START, true)
            : EmptyNodeCollection.createEmpty();
    }

    FieldCollection(NodeRange nodeRange) throws Exception
    {
        mFieldStarts = new NodeCollection(nodeRange.getDocument(), new FieldMatcher(nodeRange), true);
    }

    /**
     * Returns the number of the fields in the collection.
     *
     * @return The number of the fields in the collection.
     */
    public int getCount() { return mFieldStarts.getCount(); }

    /**
     * Returns a field at the specified index.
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
     * @param index An index into the collection.
     * @return A field at the specified index.
     */
    public Field get(int index)
    {
        FieldStart fieldStart = (FieldStart)mFieldStarts.get(index);
        return (fieldStart != null) ? fieldStart.getField() : null;
    }

    /**
     * Removes the specified field from this collection and from the document.
     *
     * @param field A field to remove.
     */
    public void remove(Field field) throws Exception
    {
        if (field == null)
            throw new NullPointerException("Value cannot be null.\r\nParameter name: " + "field");

        field.remove();
    }

    /**
     * Removes a field at the specified index from this collection and from the document.
     *
     * @param index An index into the collection.
     */
    public void removeAt(int index) throws Exception
    {
        FieldStart fieldStart = (FieldStart)mFieldStarts.get(index);
        if (fieldStart == null)
            throw new IllegalArgumentException("Specified argument was out of the range of valid values.\r\nParameter name: " + "index");

        remove(fieldStart);
    }

    /// <summary>
    /// Removes the whole field by the specified field start.
    /// </summary>
    /// <param name="fieldStart"></param>
    private static void remove(FieldStart fieldStart) throws Exception
    {
        Debug.assertTrue(fieldStart != null);

        FieldEnd fieldEnd = FieldBundle.getFieldBundle(fieldStart).getEnd();
        NodeRemover.remove(fieldStart, fieldEnd);
    }

    /**
     * Removes all fields of this collection from the document and from this collection itself.
     */
    public void clear() throws Exception
    {
        // Fields can be nested to each other so we can not rely on their count like we do for BookmarkCollection.
        while (true) // Break inside.
        {
            FieldStart fieldStart = (FieldStart)mFieldStarts.get(0);
            if (fieldStart == null)
                break;

            remove(fieldStart);
        }
    }

    /**
     * Returns an enumerator object.
     */
    public Iterator<Field> iterator()
    {
        return new FieldEnumerator(mFieldStarts);
    }

    /// <summary>
    /// Returns an enumerator object.
    /// </summary>
    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    private final static class FieldEnumerator implements Iterator<Field>
    {
        FieldEnumerator(NodeCollection fieldStarts)
        {
            mFieldStartsEnumerator = fieldStarts.iterator();
        }

        public void dispose()
        {
            // Nothing to dispose.
        }

        
        public Field next()
        {
        	/*JAVA-added try/catch to wrap a checked exception into unchecked one*/
        	try
        	{
            	FieldStart fieldStart = (FieldStart)mFieldStartsEnumerator.next();
            	return fieldStart.getField();
        	}
        	catch (Exception e)
        	{
        		throw new RuntimeException(e);
        	}
        }

        //JAVA-deleted Namesake Explicit Interface Implementation property:
        //Object IEnumerator.Current

        public boolean hasNext()
        {
        	/*JAVA-added try/catch to wrap a checked exception into unchecked one*/
        	try
        	{
            	return mFieldStartsEnumerator.hasNext();
        	}
        	catch (Exception e)
        	{
        		throw new RuntimeException(e);
        	}
        }

        private /*final*/ Iterator<Node> mFieldStartsEnumerator;

    //JAVA-added for IEnumerator emulation
    public void remove() 
    {
        throw new UnsupportedOperationException();
    }
    }

    /// <summary>
    /// This is a live collection of field start nodes.
    /// </summary>
    private /*final*/ NodeCollection mFieldStarts;

    private static class FieldMatcher extends NodeMatcher
    {
        FieldMatcher(NodeRange range) throws Exception
        {
            mNodeRange = range;
            updateFieldsCache();
        }

        /// <summary>
        /// Returns true if the specified node matches the appropriate FieldStart node.
        /// </summary>
        /*override*/ boolean isMatch(Node node) throws Exception
        {
            if (mInitialChangeCount != getDocument().getTreeChangeCount())
                updateFieldsCache();

            if (mRangeIsEmpty || (node.getNodeType() != NodeType.FIELD_START))
                return false;

            return mFieldNodes.contains(node);
        }

        private void updateFieldsCache() throws Exception
        {
            mInitialChangeCount = getDocument().getTreeChangeCount();

            mFieldNodes.clear();

            mRangeIsEmpty = mNodeRange.isEmpty() || mNodeRange.isVoid() ||
                            mNodeRange.getStart().getNode().isRemoved() ||
                            mNodeRange.getEnd().getNode().isRemoved();

            if (mRangeIsEmpty)
                return;

            ArrayList<Field> fields = FieldExtractor.extractToCollection(mNodeRange);
            for (Field field : fields)
                msArrayList.add(mFieldNodes, field.getStart());
        }

        /*override*/ boolean isSkipMarkupNodes() { return true; }

        private Document getDocument() { return mNodeRange.getDocument().fetchDocument(); }

        private boolean mRangeIsEmpty;
        private int mInitialChangeCount;
        private /*final*/ ArrayList<Node> mFieldNodes = new ArrayList<Node>();
        private /*final*/ NodeRange mNodeRange;
    }
}

