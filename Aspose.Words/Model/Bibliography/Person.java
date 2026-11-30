// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 08/06/2023 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.ms;
import com.aspose.ms.System.msObject;
import com.aspose.ms.System.msString;

/**
 * Represents individual (a person) bibliography source contributor.
 */
public final class Person
{
    /**
     * Initialize a new instance of the {@link com.aspose.words.Person} class.
     *
     * @param last The last name.
     * @param first The last name.
     * @param middle The last name.
     */
    public Person(String last, String first, String middle)
    {
        setLast(last);
        setFirst(first);
        setMiddle(middle);
    }

    /**
     * Gets the last name of a person.
     *
     * @return The last name of a person.
     */
    public String getLast() { return mLast; };
    /**
     * Sets the last name of a person.
     *
     * @param value The last name of a person.
     */
    public void setLast(String value) { mLast = value; };

    private String mLast;

    /**
     * Gets the first name of a person.
     *
     * @return The first name of a person.
     */
    public String getFirst() { return mFirst; };
    /**
     * Sets the first name of a person.
     *
     * @param value The first name of a person.
     */
    public void setFirst(String value) { mFirst = value; };

    private String mFirst;

    /**
     * Gets the middle name of a person.
     *
     * @return The middle name of a person.
     */
    public String getMiddle() { return mMiddle; };
    /**
     * Sets the middle name of a person.
     *
     * @param value The middle name of a person.
     */
    public void setMiddle(String value) { mMiddle = value; };

    private String mMiddle;

    Person deepClone()
    {
        return new Person(getLast(), getFirst(), getMiddle());
    }

    // moved from PersonEqualityComparer for Java porting
    public /*override*/ boolean equals(Object obj)
    {
        if (msObject.referenceEquals(null, obj))
            return false;
        if (msObject.referenceEquals(this, obj))
            return true;
        Person person = ms.as(obj, Person.class);
        return (person != null) && equals(person);
    }

    private boolean equals(Person other)
    {
        return (msString.equals(getLast(), other.getLast())) &&
               (msString.equals(getFirst(), other.getFirst())) &&
               (msString.equals(getMiddle(), other.getMiddle()));
    }

    public /*override*/ int hashCode()
    {
        /*unchecked*/
        {
            int hashCode = getLast() != null ? getLast().hashCode() : 0;
            hashCode = (hashCode * 397) ^ (getFirst() != null ? getFirst().hashCode() : 0);
            hashCode = (hashCode * 397) ^ (getMiddle() != null ? getMiddle().hashCode() : 0);
            return hashCode;
        }
    }
}

