// Copyright (c) 2001-2026 Aspose Pty Ltd. All Rights Reserved.
// 01/12/2023 by Edward Voronov

package com.aspose.words;

// ********* THIS FILE IS AUTO PORTED *********

import com.aspose.ms.System.Collections.msDictionary;
import java.util.Iterator;
import java.util.Map;
import java.util.LinkedHashMap;
import com.aspose.words.ref.Ref;


/**
 * Represents bibliography source contributors.
 */
public final class ContributorCollection implements Iterable<Contributor>
{
    ContributorCollection()
    {
    }

    void setContributor(/*ContributorType*/int type, Contributor contributor)
    {
        if (contributor != null)
            mContributors.put(type, contributor);
        else
            msDictionary.remove(mContributors, type);
    }

    /**
     * Gets the artist of a source.
     *
     * @return The artist of a source.
     */
    public Contributor getArtist() { return tryGetContributor(ContributorType.ARTIST); }
    /**
     * Sets the artist of a source.
     *
     * @param value The artist of a source.
     */
    public void setArtist(Contributor value) { setContributor(ContributorType.ARTIST, value); }

    /**
     * Gets the author of a source.
     *
     * @return The author of a source.
     */
    public Contributor getAuthor() { return tryGetContributor(ContributorType.AUTHOR); }
    /**
     * Sets the author of a source.
     *
     * @param value The author of a source.
     */
    public void setAuthor(Contributor value) { setContributor(ContributorType.AUTHOR, value); }

    /**
     * Gets the book author of a source.
     *
     * @return The book author of a source.
     */
    public Contributor getBookAuthor() { return tryGetContributor(ContributorType.BOOK_AUTHOR); }
    /**
     * Sets the book author of a source.
     *
     * @param value The book author of a source.
     */
    public void setBookAuthor(Contributor value) { setContributor(ContributorType.BOOK_AUTHOR, value); }

    /**
     * Gets the compiler of a source.
     *
     * @return The compiler of a source.
     */
    public Contributor getCompiler() { return tryGetContributor(ContributorType.COMPILER); }
    /**
     * Sets the compiler of a source.
     *
     * @param value The compiler of a source.
     */
    public void setCompiler(Contributor value) { setContributor(ContributorType.COMPILER, value); }

    /**
     * Gets the composer of a source.
     *
     * @return The composer of a source.
     */
    public Contributor getComposer() { return tryGetContributor(ContributorType.COMPOSER); }
    /**
     * Sets the composer of a source.
     *
     * @param value The composer of a source.
     */
    public void setComposer(Contributor value) { setContributor(ContributorType.COMPOSER, value); }

    /**
     * Gets the conductor of a source.
     *
     * @return The conductor of a source.
     */
    public Contributor getConductor() { return tryGetContributor(ContributorType.CONDUCTOR); }
    /**
     * Sets the conductor of a source.
     *
     * @param value The conductor of a source.
     */
    public void setConductor(Contributor value) { setContributor(ContributorType.CONDUCTOR, value); }

    /**
     * Gets the counsel of a source.
     *
     * @return The counsel of a source.
     */
    public Contributor getCounsel() { return tryGetContributor(ContributorType.COUNSEL); }
    /**
     * Sets the counsel of a source.
     *
     * @param value The counsel of a source.
     */
    public void setCounsel(Contributor value) { setContributor(ContributorType.COUNSEL, value); }

    /**
     * Gets the director of a source.
     *
     * @return The director of a source.
     */
    public Contributor getDirector() { return tryGetContributor(ContributorType.DIRECTOR); }
    /**
     * Sets the director of a source.
     *
     * @param value The director of a source.
     */
    public void setDirector(Contributor value) { setContributor(ContributorType.DIRECTOR, value); }

    /**
     * Gets the editor of a source.
     *
     * @return The editor of a source.
     */
    public Contributor getEditor() { return tryGetContributor(ContributorType.EDITOR); }
    /**
     * Sets the editor of a source.
     *
     * @param value The editor of a source.
     */
    public void setEditor(Contributor value) { setContributor(ContributorType.EDITOR, value); }

    /**
     * Gets the interviewee of a source.
     *
     * @return The interviewee of a source.
     */
    public Contributor getInterviewee() { return tryGetContributor(ContributorType.INTERVIEWEE); }
    /**
     * Sets the interviewee of a source.
     *
     * @param value The interviewee of a source.
     */
    public void setInterviewee(Contributor value) { setContributor(ContributorType.INTERVIEWEE, value); }

    /**
     * Gets the interviewer of a source.
     *
     * @return The interviewer of a source.
     */
    public Contributor getInterviewer() { return tryGetContributor(ContributorType.INTERVIEWER); }
    /**
     * Sets the interviewer of a source.
     *
     * @param value The interviewer of a source.
     */
    public void setInterviewer(Contributor value) { setContributor(ContributorType.INTERVIEWER, value); }

    /**
     * Gets the inventor of a source.
     *
     * @return The inventor of a source.
     */
    public Contributor getInventor() { return tryGetContributor(ContributorType.INVENTOR); }
    /**
     * Sets the inventor of a source.
     *
     * @param value The inventor of a source.
     */
    public void setInventor(Contributor value) { setContributor(ContributorType.INVENTOR, value); }

    /**
     * Gets the performer of a source.
     *
     * @return The performer of a source.
     */
    public Contributor getPerformer() { return tryGetContributor(ContributorType.PERFORMER); }
    /**
     * Sets the performer of a source.
     *
     * @param value The performer of a source.
     */
    public void setPerformer(Contributor value) { setContributor(ContributorType.PERFORMER, value); }

    /**
     * Gets the producer of a source.
     *
     * @return The producer of a source.
     */
    public Contributor getProducer() { return tryGetContributor(ContributorType.PRODUCER); }
    /**
     * Sets the producer of a source.
     *
     * @param value The producer of a source.
     */
    public void setProducer(Contributor value) { setContributor(ContributorType.PRODUCER, value); }

    /**
     * Gets the translator of a source.
     *
     * @return The translator of a source.
     */
    public Contributor getTranslator() { return tryGetContributor(ContributorType.TRANSLATOR); }
    /**
     * Sets the translator of a source.
     *
     * @param value The translator of a source.
     */
    public void setTranslator(Contributor value) { setContributor(ContributorType.TRANSLATOR, value); }

    /**
     * Gets the writer of a source.
     *
     * @return The writer of a source.
     */
    public Contributor getWriter() { return tryGetContributor(ContributorType.WRITER); }
    /**
     * Sets the writer of a source.
     *
     * @param value The writer of a source.
     */
    public void setWriter(Contributor value) { setContributor(ContributorType.WRITER, value); }

    Contributor getContributor(/*ContributorType*/int type)
    {
        return mContributors.get(type);
    }

    private Contributor tryGetContributor(/*ContributorType*/int type)
    {
        Contributor contributor = null;
        Ref<Contributor> referenceToContributor = new Ref<Contributor>(contributor);
        msDictionary.tryGetValue(mContributors, type, /*out*/ referenceToContributor);
        contributor = referenceToContributor.get();
        return contributor;
    }

    ContributorCollection deepClone()
    {
        ContributorCollection lhs = new ContributorCollection();

        for (/*ContributorType*/int contributorType : (Iterable</*ContributorType*/Integer>) getContributorTypes())
            lhs.setContributor(contributorType, getContributor(contributorType).deepClone());

        return lhs;
    }

    boolean isEmpty() { return mContributors.size() == 0; }

    Iterable<Integer> getContributorTypes() { return mContributors.keySet(); }

    /**
     *
     * @deprecated Reserved for internal use.
     */
    @ReservedForInternalUse @Deprecated
    public Iterator<Contributor> /*IEnumerable<Contributor>.*/iterator()
    {
        return mContributors.values().iterator();
    }

    //JAVA-deleted non-generic namesake:
    //Iterator iterator()

    private /*final*/ Map<Integer, Contributor> mContributors = new LinkedHashMap<Integer, Contributor>();
}

