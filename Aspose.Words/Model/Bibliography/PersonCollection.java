// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 08/06/2023 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import java.util.Iterator;
import java.util.ArrayList;


/**
 * Represents a list of persons who are bibliography source contributors.
 */
public final class PersonCollection extends Contributor implements Iterable<Person>
{
    /**
     * Initialize a new instance of the {@link com.aspose.words.PersonCollection} class.
     */
    public PersonCollection()
    {

    }

    /// <summary>
    /// Initialize a new instance of the <see cref="PersonCollection"/> class.
    /// </summary>
    public PersonCollection(Iterable<Person> persons)
    {
        for (Person person : persons)
            add(person);
    }

    /**
     * Initialize a new instance of the {@link com.aspose.words.PersonCollection} class.
     */
    public PersonCollection(/*params*/ Person... persons)
    {
        for (Person person : persons)
            add(person);
    }

    /**
     * Adds a {@link com.aspose.words.Person} to the collection.
     *
     * @param person The person to add to the collection.
     */
    public void add(Person person)
    {
        mPersons.add(person);
    }

    /**
     * Removes the person from the collection.
     *
     * @param person The person to remove from the collection.
     */
    public boolean remove(Person person)
    {
        return mPersons.remove(person);
    }

    /**
     * Removes the person at the specified index.
     *
     * @param index The zero-based index of the person to remove.
     */
    public void removeAt(int index)
    {
        mPersons.remove(index);
    }

    /**
     * Removes all items from the collection.
     */
    public void clear()
    {
        mPersons.clear();
    }

    /**
     * Determines whether the collection contains a specific person.
     *
     * @param person The person to locate in the collection.
     */
    public boolean contains(Person person)
    {
        return mPersons.contains(person);
    }

    /**
     * Gets the number of persons contained in the collection.
     *
     * @return The number of persons contained in the collection.
     */
    public int getCount() { return mPersons.size(); }

    /**
     * Gets a person at the specified index.
     *
     * @param index An index into the collection.
     * @return A person at the specified index.
     */
    public Person get(int index) { return mPersons.get(index); }
    /**
     * Sets a person at the specified index.
     *
     * @param index An index into the collection.
     * @param value A person at the specified index.
     */
    public void set(int index, Person value) { mPersons.set(index, value); }

    /*override*/ Contributor deepClone()
    {
        PersonCollection lhs = new PersonCollection();

        for (Person person : mPersons)
            lhs.add(person.deepClone());

        return lhs;
    }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Iterator<Person> /*IEnumerable<Person>.*/iterator()
    {
        return mPersons.iterator();
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    private /*final*/ ArrayList<Person> mPersons = new ArrayList<Person>();
}

