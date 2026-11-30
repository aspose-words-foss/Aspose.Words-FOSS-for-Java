// Copyright (c) 2001-2022 Aspose Pty Ltd. All Rights Reserved.
// 10/07/2005 by Roman Korchagin

package com.aspose.words;

import java.util.*;
import java.util.List;

//This class is to be MANUALLY ported to Java.
//Java: java NodeList so differ from C# one because jaxen XPath selectNodes() returns ordinary java.util.List
//and this List used as backing for the NodeList.

/**
 * Represents a collection of nodes matching an XPath query executed using the {@link com.aspose.words.CompositeNode#selectNodes(java.lang.String)} method.
 * <p>
 * To learn more, visit the
 * <a href="https://docs.aspose.com/words/java/aspose-words-document-object-model/">
 * Aspose.Words Document Object Model (DOM)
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
 * {@link com.aspose.words.NodeList} is returned by {@link com.aspose.words.CompositeNode#selectNodes(java.lang.String)} and contains a collection of nodes matching the XPath query.
 * </p>
 * <p>
 * {@link com.aspose.words.NodeList} supports indexed access and iteration.
 * </p>
 * <note>
 * Treat the {@link com.aspose.words.NodeList} collection as a "snapshot" collection. {@link com.aspose.words.NodeList} starts as a "live" collection because the nodes are not actually retrieved when the XPath query is run. The nodes are only retrieved upon access and at this time the node and all nodes that precede it are cached forming a "snapshot" collection.
 * </note>
 * </p>
 */
public class NodeList<T extends Node> implements Iterable<T>
{
	/// <summary>
	/// Ctor.
	/// </summary>
	protected NodeList(java.util.List<Node> nodeList)
	{
		this.nodeList = nodeList;
	}

	/**
	 * Retrieves a node at the given index.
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
	 * @param index An index into the list of nodes.
	 * @return The corresponding {@link com.aspose.words.Node} value.
	 */
	public Node get(int index)
	{
		if (index < 0)
		{
			//Access from the end, convert the index into positive index.
			index = getCount() + index;

			//If still out of range, return null as per interface requirements.
			if (index < 0)
				return null;
		}
		if (index >= nodeList.size())
			return null;

		return nodeList.get(index);
	}

	/**
	 * Gets the number of nodes in the list.
	 *
	 * @return The number of nodes in the list.
	 */
	public int getCount()
	{
		return nodeList.size();
	}

	/**
	 * Copies all nodes from the collection to a new array of nodes.
	 * <p>
	 * <strong>
	 * Remarks:
	 * </strong>
	 * </p>
	 * <p>
	 * <p>
	 * You should not be adding/removing nodes while iterating over a collection of nodes because it invalidates the iterator and requires refreshes for live collections.
	 * </p>
	 * <p>
	 * To be able to add/remove nodes during iteration, use this method to copy nodes into a fixed-size array and then iterate over the array.
	 * </p>
	 * </p>
	 *
	 * @return An array of nodes.
	 */
	public Node[] toArray()
	{
		int count = getCount();
		Node[] result = new Node[count];
		for (int i = 0; i < count; i++)
			result[i] = this.get(i);

		return result;
	}

	/**
	 * Provides a simple "foreach" style iteration over the collection of nodes.
	 *
	 * @return An Iterator.
	 */
	public Iterator iterator()
	{
		return nodeList.iterator();
	}

	private List<Node> nodeList;
}
