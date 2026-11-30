// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 25/12/2003 by Roman Korchagin

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Text.RegularExpressions.Regex;
import java.util.ArrayList;
import java.util.Iterator;


/**
 * Represents a contiguous area in a document.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/working-with-ranges/">
 * Working with Ranges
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
 * The document is represented by a tree of nodes and the nodes provide operations to work with the tree, but some operations are easier to perform if the document is treated as a contiguous sequence of text.
 * </p>
 * <p>
 * {@link com.aspose.words.Range} is a "facade" interface that provide methods that treat the document or portions of the document as "flat" text regardless of the fact that the document nodes are stored in a tree-like object model.
 * </p>
 * <p>
 * {@link com.aspose.words.Range} does not contain any text or nodes, it is merely a view or "window" over a fragment of a document.
 * </p>
 * </p>
 */
public class Range implements Iterable<Node>
{
    /// <summary>
    /// Currently range attaches to a single node, but in the future it would be nice
    /// to allow ranges for any arbitrary fragment of a document.
    /// </summary>
    Range(Node node)
    {
        mNode = node;
    }

    /**
     * Gets the text of the range.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The returned string includes all control and special characters as described in {@link com.aspose.words.ControlChar}.
     * </p>
     * </p>
     *
     * @return The text of the range.
     */
    public String getText() { return mNode.getText(); }

    /**
     * Returns a {@link com.aspose.words.Range#getFormFields()} collection that represents all form fields in the range.
     *
     * @return A {@link com.aspose.words.Range#getFormFields()} collection that represents all form fields in the range.
     */
    public FormFieldCollection getFormFields()
    {
        if (mFormFields == null)
            mFormFields = new FormFieldCollection(mNode);

        return mFormFields;
    }

    /**
     * Returns a {@link com.aspose.words.Range#getBookmarks()} collection that represents all bookmarks in the range.
     *
     * @return A {@link com.aspose.words.Range#getBookmarks()} collection that represents all bookmarks in the range.
     */
    public BookmarkCollection getBookmarks()
    {
        if (mBookmarks == null)
            mBookmarks = new BookmarkCollection(mNode);

        return mBookmarks;
    }

    /**
     * Returns a {@link com.aspose.words.Range#getFields()} collection that represents all fields in the range.
     *
     * @return A {@link com.aspose.words.Range#getFields()} collection that represents all fields in the range.
     */
    public FieldCollection getFields()
    {
        if (mFields == null)
            mFields = new FieldCollection(mNode);

        return mFields;
    }

    /**
     * Returns a {@link com.aspose.words.Range#getStructuredDocumentTags()} collection that represents all structured document tags in the range.
     *
     * @return A {@link com.aspose.words.Range#getStructuredDocumentTags()} collection that represents all structured document tags in the range.
     */
    public StructuredDocumentTagCollection getStructuredDocumentTags()
    {
        if (mStructuredDocumentTags == null)
            mStructuredDocumentTags = new StructuredDocumentTagCollection(mNode);

        return mStructuredDocumentTags;
    }

    /**
     * Deletes all characters of the range.
     */
    public void delete()
    {
        // We do want to delete all content from the range.
        if (mNode.isComposite())
            ((CompositeNode)mNode).removeAllChildren();

        // If this is not a detached node or document, we do want to remove the node itself from the tree.
        if (mNode.getParentNode() != null)
            mNode.getParentNode().removeChild(mNode);
    }

    /**
     * Replaces all occurrences of a specified character string pattern with a replacement string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The pattern will not be used as regular expression. Please use {@link com.aspose.words.Range#replace(java.util.regex.Pattern, java.lang.String)} if you need regular expressions.
     * </p>
     * <p>
     * Used case-insensitive comparison.
     * </p>
     * <p>
     * Method is able to process breaks in both pattern and replacement strings.
     * </p>
     * You should use special meta-characters if you need to work with breaks:
     * <ul>
     * <li>
     * <b>&p</b> - paragraph break
     * </li>
     * <li>
     * <b>&b</b> - section break
     * </li>
     * <li>
     * <b>&m</b> - page break
     * </li>
     * <li>
     * <b>&l</b> - manual line break
     * </li>
     * </ul>
     * Use method {@link com.aspose.words.Range#replace(java.lang.String, java.lang.String, com.aspose.words.FindReplaceOptions)} to have more flexible customization.
     * </p>
     * <p>
     * <strong>
     * Examples:
     * </strong>
     * </p>
     * <p>
     * <pre>
     * {@code
     * Document doc = new Document();
     * DocumentBuilder builder = new DocumentBuilder(doc);
     * builder.Writeln("Numbers 1, 2, 3");
     *
     * // Inserts paragraph break after Numbers.
     * doc.Range.Replace("Numbers", "Numbers&p", new FindReplaceOptions());
     * }
     * </pre>
     * </p>
     *
     * @param pattern A string to be replaced.
     * @param replacement A string to replace all occurrences of pattern.
     * @return The number of replacements made.
     */
    public int replace(String pattern, String replacement) throws Exception
    {
        return replace(pattern, replacement, new FindReplaceOptions());
    }

    /// <summary>
    /// Replaces all occurrences of a character pattern specified by a regular expression with another string.
    /// </summary>
    /// <remarks>
    /// <p>Replaces the whole match captured by the regular expression.</p>
    /// <p>Method is able to process breaks in both pattern and replacement strings.</p>
    /// You should use special meta-characters if you need to work with breaks:
    /// <list type="bullet">
    /// <item><b>&amp;p</b> - paragraph break</item>
    /// <item><b>&amp;b</b> - section break</item>
    /// <item><b>&amp;m</b> - page break</item>
    /// <item><b>&amp;l</b> - manual line break</item>
    /// </list>
    /// Use method <see cref="Range.Replace(Regex, string, FindReplaceOptions)"/> to have more flexible customization.
    /// </remarks>
    /// <param name="pattern">A regular expression pattern used to find matches.</param>
    /// <param name="replacement">A string to replace all occurrences of pattern.</param>
    /// <returns>The number of replacements made.</returns>
    /// <example>
    /// <code>
    /// Document doc = new Document();
    /// DocumentBuilder builder = new DocumentBuilder(doc);
    /// builder.Writeln("a1, b2, c3");
    ///
    /// // Replaces each number with paragraph break.
    /// doc.Range.Replace(new Regex(@"\d+"), "&amp;p");
    /// </code>
    /// </example>
    //JAVA: method is internalized
	int replaceInternal(Regex pattern, String replacement) throws Exception
    {
        return replaceInternal(pattern, replacement, new FindReplaceOptions());
    }

	//JAVA-added public wrapper for internalized method
	/**
	 * Replaces all occurrences of a character pattern specified by a regular expression with another string.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * Replaces the whole match captured by the regular expression.
	 * </p>
	 * <p>
	 * Method is able to process breaks in both pattern and replacement strings.
	 * </p>
	 * You should use special meta-characters if you need to work with breaks:
	 * <ul>
	 * <li>
	 * <b>&p</b> - paragraph break
	 * </li>
	 * <li>
	 * <b>&b</b> - section break
	 * </li>
	 * <li>
	 * <b>&m</b> - page break
	 * </li>
	 * <li>
	 * <b>&l</b> - manual line break
	 * </li>
	 * </ul>
	 * Use method {@link com.aspose.words.Range#replace(java.util.regex.Pattern, java.lang.String, com.aspose.words.FindReplaceOptions)} to have more flexible customization.
	 * </p>
	 * <p>
	 * <strong>
	 * Examples:
	 * </strong>
	 * </p>
	 * <p>
	 * <pre>
	 * {@code
	 * Document doc = new Document();
	 * DocumentBuilder builder = new DocumentBuilder(doc);
	 * builder.Writeln("a1, b2, c3");
	 *
	 * // Replaces each number with paragraph break.
	 * doc.Range.Replace(new Regex(@"\d+"), "&p");
	 * }
	 * </pre>
	 * </p>
	 *
	 * @param pattern A regular expression pattern used to find matches.
	 * @param replacement A string to replace all occurrences of pattern.
	 * @return The number of replacements made.
	 */
	public int replace(java.util.regex.Pattern pattern, String replacement) throws Exception
	{
		return replaceInternal(Regex.fromJava(pattern), replacement);
	}

    /**
     * Replaces all occurrences of a specified character string pattern with a replacement string.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The pattern will not be used as regular expression. Please use {@link com.aspose.words.Range#replace(java.util.regex.Pattern, java.lang.String, com.aspose.words.FindReplaceOptions)} if you need regular expressions.
     * </p>
     * <p>
     * Method is able to process breaks in both pattern and replacement strings.
     * </p>
     * You should use special meta-characters if you need to work with breaks:
     * <ul>
     * <li>
     * <b>&p</b> - paragraph break
     * </li>
     * <li>
     * <b>&b</b> - section break
     * </li>
     * <li>
     * <b>&m</b> - page break
     * </li>
     * <li>
     * <b>&l</b> - manual line break
     * </li>
     * <li>
     * <b>&&</b> - & character
     * </li>
     * </ul>
     * </p>
     * <p>
     * <strong>
     * Examples:
     * </strong>
     * </p>
     * <p>
     * <pre>
     * {@code
     * Document doc = new Document();
     * DocumentBuilder builder = new DocumentBuilder(doc);
     * builder.Writeln("Numbers 1, 2, 3");
     *
     * // Inserts paragraph break after Numbers.
     * doc.Range.Replace("Numbers", "Numbers&p", new FindReplaceOptions());
     * }
     * </pre>
     * </p>
     *
     * @param pattern A string to be replaced.
     * @param replacement A string to replace all occurrences of pattern.
     * @param options {@link com.aspose.words.FindReplaceOptions} object to specify additional options.
     * @return The number of replacements made.
     */
    public int replace(String pattern, String replacement, FindReplaceOptions options) throws Exception
    {
        if (options.getLegacyMode())
        {
            FindReplaceLegacy fr = new FindReplaceLegacy(mNode, pattern, replacement, options.getMatchCase(), options.getFindWholeWordsOnly());
            return fr.replace();
        }
        else
        {
            FindReplace fr = new FindReplace(mNode, pattern, replacement, options);
            return fr.replace();
        }
    }

    /// <summary>
    /// Replaces all occurrences of a character pattern specified by a regular expression with another string.
    /// </summary>
    /// <remarks>
    /// <p>Replaces the whole match captured by the regular expression.</p>
    /// <p>Method is able to process breaks in both pattern and replacement strings.</p>
    /// You should use special meta-characters if you need to work with breaks:
    /// <list type="bullet">
    /// <item><b>&amp;p</b> - paragraph break</item>
    /// <item><b>&amp;b</b> - section break</item>
    /// <item><b>&amp;m</b> - page break</item>
    /// <item><b>&amp;l</b> - manual line break</item>
    /// <item><b>&amp;&amp;</b> - &amp; character</item>
    /// </list>
    /// </remarks>
    /// <param name="pattern">A regular expression pattern used to find matches.</param>
    /// <param name="replacement">A string to replace all occurrences of pattern.</param>
    /// <param name="options"><see cref="FindReplaceOptions"/> object to specify additional options.</param>
    /// <returns>The number of replacements made.</returns>
    /// <example>
    /// <code>
    /// Document doc = new Document();
    /// DocumentBuilder builder = new DocumentBuilder(doc);
    /// builder.Writeln("a1, b2, c3");
    ///
    /// // Replaces each number with paragraph break.
    /// doc.Range.Replace(new Regex(@"\d+"), "&amp;p", new FindReplaceOptions());
    /// </code>
    /// </example>
    //JAVA: method is internalized
	int replaceInternal(Regex pattern, String replacement, FindReplaceOptions options) throws Exception
    {
        if (options.getLegacyMode())
        {
            FindReplaceLegacy fr = new FindReplaceLegacy(mNode, pattern, replacement, options.getReplacingCallback(),
                (options.getDirection() == FindReplaceDirection.FORWARD));
            return fr.replace();
        }
        else
        {
            FindReplace fr = new FindReplace(mNode, pattern, replacement, options);
            return fr.replace();
        }
    }

	//JAVA-added public wrapper for internalized method
	/**
	 * Replaces all occurrences of a character pattern specified by a regular expression with another string.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * Replaces the whole match captured by the regular expression.
	 * </p>
	 * <p>
	 * Method is able to process breaks in both pattern and replacement strings.
	 * </p>
	 * You should use special meta-characters if you need to work with breaks:
	 * <ul>
	 * <li>
	 * <b>&p</b> - paragraph break
	 * </li>
	 * <li>
	 * <b>&b</b> - section break
	 * </li>
	 * <li>
	 * <b>&m</b> - page break
	 * </li>
	 * <li>
	 * <b>&l</b> - manual line break
	 * </li>
	 * <li>
	 * <b>&&</b> - & character
	 * </li>
	 * </ul>
	 * </p>
	 * <p>
	 * <strong>
	 * Examples:
	 * </strong>
	 * </p>
	 * <p>
	 * <pre>
	 * {@code
	 * Document doc = new Document();
	 * DocumentBuilder builder = new DocumentBuilder(doc);
	 * builder.Writeln("a1, b2, c3");
	 *
	 * // Replaces each number with paragraph break.
	 * doc.Range.Replace(new Regex(@"\d+"), "&p", new FindReplaceOptions());
	 * }
	 * </pre>
	 * </p>
	 *
	 * @param pattern A regular expression pattern used to find matches.
	 * @param replacement A string to replace all occurrences of pattern.
	 * @param options {@link com.aspose.words.FindReplaceOptions} object to specify additional options.
	 * @return The number of replacements made.
	 */
	public int replace(java.util.regex.Pattern pattern, String replacement,FindReplaceOptions options) throws Exception
	{
		return replaceInternal(Regex.fromJava(pattern), replacement, options);
	}

    /**
     * Updates the values of document fields in this range.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * When you open, modify and then save a document, Aspose.Words does not update fields automatically, it keeps them intact. Therefore, you would usually want to call this method before saving if you have modified the document programmatically and want to make sure the proper (calculated) field values appear in the saved document.
     * </p>
     * <p>
     * There is no need to update fields after executing a mail merge because mail merge is a kind of field update and automatically updates all fields in the document.
     * </p>
     * <p>
     * This method does not update all field types. For the detailed list of supported field types, see the Programmers Guide.
     * </p>
     * <p>
     * This method does not update fields that are related to the page layout algorithms (e.g. PAGE, PAGES, PAGEREF). In the Aspose.Words FOSS version these fields are never updated.
     * </p>
     * <p>
     * To update fields in the whole document use {@link com.aspose.words.Document#updateFields()}.
     * </p>
     * </p>
     */
    public void updateFields() throws Exception
    {
        FieldUpdater.updateFields(mNode);
    }

    /**
     * Unlinks fields in this range.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Replaces all the fields in this range with their most recent results.
     * </p>
     * <p>
     * To unlink fields in the whole document use {@link com.aspose.words.Range#unlinkFields()}.
     * </p>
     * </p>
     */
    public void unlinkFields() throws Exception
    {
        FieldUnlinker.unlinkFields(mNode);
    }

    /**
     * Changes field type values {@link com.aspose.words.FieldChar#getFieldType()} of {@link com.aspose.words.FieldStart}, {@link com.aspose.words.FieldSeparator}, {@link com.aspose.words.FieldEnd} in this range so that they correspond to the field types contained in the field codes.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * Use this method after document changes that affect field types.
     * </p>
     * <p>
     * To change field type values in the whole document use {@link com.aspose.words.Document#normalizeFieldTypes()}.
     * </p>
     * </p>
     */
    public void normalizeFieldTypes()
    {
        ArrayList<Field> fieldCollection = FieldExtractor.extractToCollection(mNode);

        for (Field field : fieldCollection)
          field.determineFieldType();
    }

    /**
     * Constructs a new fully formed document that contains the range.
     */
    public Document toDocument() throws Exception
    {
        return RangeDocumentBuilder.build(this);
    }

    public Iterator<Node> iterator()
    {
        if (mNode.getNodeType() == NodeType.STRUCTURED_DOCUMENT_TAG_RANGE_START)
        {
            NodeCollection childNodes = ((StructuredDocumentTagRangeStart)mNode).getChildNodes();

            return new RangeEnumerator(new NodeRange(childNodes.get(0), childNodes.get(childNodes.getCount() - 1)));
        }

        if (!mNode.isComposite())
            return new RangeEnumerator(new NodeRange(mNode, mNode));

        if (mNode.getNodeType() == NodeType.SECTION)
            return new RangeEnumerator(new NodeRange(((Section)mNode).getBody(), ((Section)mNode).getBody().getLastChild()));

        return new RangeEnumerator(new NodeRange(((CompositeNode)mNode).getFirstChild(), ((CompositeNode)mNode).getLastChild()));
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    /// <summary>
    /// Node that is attached to the range.
    /// Currently range attaches to a single node, but in the future it would be nice
    /// to allow ranges for any arbitrary fragment of a document.
    /// </summary>
    Node getNode() { return mNode; }

    /**
     * Gets a collection of revisions (tracked changes) that exist in this range.
     * <p>
     * <strong>
     * Remarks:
     * </strong>
     * </p>
     * <p>
     * <p>
     * The returned collection is a "live" collection, which means if you remove parts of a document that contain revisions, the deleted revisions will automatically disappear from this collection.
     * </p>
     * </p>
     *
     * @return A collection of revisions (tracked changes) that exist in this range.
     */
    public RevisionCollection getRevisions()
    {
        if (mRevisionsCache == null)
            mRevisionsCache = new RevisionCollection(mNode);

        return mRevisionsCache;
    }

    private /*final*/ Node mNode;
    private FormFieldCollection mFormFields;
    private BookmarkCollection mBookmarks;
    private FieldCollection mFields;
    private StructuredDocumentTagCollection mStructuredDocumentTags;
    private RevisionCollection mRevisionsCache;
}

