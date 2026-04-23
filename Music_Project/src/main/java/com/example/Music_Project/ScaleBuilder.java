package com.example.Music_Project;

/**
 * ScaleBuilder builds scales given a root note and a major or minor instructions
 *
 * @author Jayden Thomas
 * @since 3/2/26
 */

public class ScaleBuilder
{
    // Represents a chromatic scale with which to build scales using sharps
    private final static String[] CHROMATIC_SHARPS = {"C","C#","D","D#","E","F","F#","G","G#","A","A#","B","C","C#","D","D#","E","F","F#","G","G#","A","A#","B","C"};

    // Represents a chromatic scale with which to build scales using flats
    private final static String[] CHROMATIC_FLATS = {"C","Db","D","Eb","E","F","Gb","G","Ab","A","Bb","B","C","Db","D","Eb","E","F","Gb","G","Ab","A","Bb","B","C"};

    // MAJOR_INTERVALS and MINOR_INTERVALS represent the necessary combinations of whole steps (represented by true)
    // and half steps (represented by false) needed to construct the major and minor scales respectively
    private final static Boolean[] MAJOR_INTERVALS= {true, true, false, true, true, true, false};

    private final static Boolean[] MINOR_INTERVALS= {true, false, true, true, false, true, true};

    // Array that holds the notes of the scale
    private String[] scale;
    //holds the root note of the scale
    private String root;

    // Stands for Constructed Root (holds the base keys when necessary)
    private String conRoot;
    private boolean major;
    private String[] chromatic;

    ScaleBuilder(String rootNote, Boolean major)
    {
        this.root = rootNote;
        this.major = major;
        scale = scaleConstructor(root);


    }

    /**
     * Constructs a scale given a root note
     * @param rootNote is the note from which to start building the scale
     * @return an array of strings containing the notes in the scale
     */
    private String[] scaleConstructor(String rootNote)
    {
        conRoot = root;
        // Checks to see if the root note is a "normal" root note (doesn't have extra flats or sharps)
        String normalKeys = "*F *Bb *Eb *Ab *Db *G *D *A *E *B *C ";
        int index = normalKeys.indexOf("*" + rootNote + " ");
        // If its a normal root note then just send the scale to appropriate scale builder
        if(index != -1)
            if(major)
                return majorScaleBuilder(rootNote);
            else
                return minorScaleBuilder(rootNote);

        String[] keys = {"F", "G", "D", "A", "E", "B", "C"};
        // Find the "base key" (the regular key that has to have sharps or flats added to it)
        String baseKey = "";
        for(int i = 0; i < keys.length; i++)
        {
            if(rootNote.contains(keys[i]))
                baseKey = keys[i];
        }
        conRoot = baseKey;
        // create the initial scale based on baseKey that will be converted to correct scale
        String[] scaleConstruct;
        if(major)
            scaleConstruct =  majorScaleBuilder(baseKey);
        else
            scaleConstruct =  minorScaleBuilder(baseKey);
        // convert scale based on baseKey to desired scale by repeatedly flattening or sharpening notes in scale
        while(!baseKey.equals(rootNote))
        {
            if(rootNote.contains("b")) // if the root note contains flats then add flats to scaleConstruct till it matches
            {
                scaleConstruct = alterScale(false, scaleConstruct);
                baseKey = flatNote(baseKey);
            }
            else // if the root note contains sharps then add sharps to scaleConstruct until it matches
            {
                scaleConstruct = alterScale(true, scaleConstruct);
                baseKey = sharpNote(baseKey);
            }
        }
        return scaleConstruct;
    }

    private String[] majorScaleBuilder(String rootx)
    {
        // sharps is true if the key signature of the scale is sharp and false if it is flat
        boolean sharps = (!conRoot.equals("F") && !conRoot.contains("b")) && !((!major && (conRoot.equals("C")) || (!major && (conRoot.equals("G")) || (!major && (conRoot.equals("D"))))));
        // Chooses the appropriate chromatic scale needed to construct final scale
        if(sharps)
            chromatic = CHROMATIC_SHARPS;
        else
            chromatic = CHROMATIC_FLATS;

        String con[] = new String[8];
        // Find starting note in chromatic scale
        int Index = 0;
        while(!rootx.equals(chromatic[Index]))
            Index++;
        // build scale from appropriate intervals
        con[0] = rootx;
        for(int i = 0; i < MAJOR_INTERVALS.length; i++)
        {
            if(MAJOR_INTERVALS[i])
            {
                Index += 2;
            }
            else
            {
                Index += 1;
            }
            con[i + 1] = chromatic[Index];
        }

        return con;
    }

    private String[] minorScaleBuilder(String rootx)
    {
        // sharps is true if the key signature of the scale is sharp and false if it is flat
        boolean sharps = (!conRoot.equals("F") && !conRoot.contains("b")) && !((!major && (conRoot.equals("C")) || (!major && (conRoot.equals("G")) || (!major && (conRoot.equals("D"))))));
        // Chooses the appropriate chromatic scale needed to construct final scale
        if(sharps)
            chromatic = CHROMATIC_SHARPS;
        else
            chromatic = CHROMATIC_FLATS;
        String con[] = new String[8];
        int Index = 0;
        // Find starting note in chromatic scale
        while(!rootx.equals(chromatic[Index]))
            Index++;
        // build scale from appropriate intervals
        con[0] = rootx;
        for(int i = 0; i < MINOR_INTERVALS.length; i++)
        {
            if(MINOR_INTERVALS[i])
            {
                Index += 2;
            }
            else
            {
                Index += 1;
            }
            con[i + 1] = chromatic[Index];
        }

        return con;
    }

    private String sharpNote(String note)
    {
        if(note.contains("b"))
            return note.substring(0, note.length() - 1);
        else
            return note + "#";
    }

    private String flatNote(String note)
    {
        if(note.contains("#"))
            return note.substring(0, note.length() - 1);
        else
            return note + "b";
    }



    /**
     * Helper method for scaleConstructor that sharpens every note in a scale if @param sharp
     * and flattens every note otherwise
     * @param sharp is true if scale will be sharpened by one half step otherwise it will be flattened by a half step
     * @param altScale represents the scale to be altered
     * @return the final altered scale raised or lowered by a half step
     */
    private String[] alterScale(boolean sharp, String[] altScale)
    {
        if(sharp)
        {
            for(int i = 0; i < altScale.length; i++)
                altScale[i] = sharpNote(altScale[i]);
        }
        else
        {
            for (int i = 0; i < altScale.length; i++)
                altScale[i] = flatNote(altScale[i]);
        }
        return altScale;
    }


    public String[] getScale()
    {
        return scale;
    }

    public String getRoot()
    {
        return root;
    }

    public Boolean isMajor()
    {
        return major;
    }

    public String majorOrMinor()
    {
        if(major)
            return "Major";
        return "Minor";
    }

    @Override
    public String toString()
    {
        String str = "";
        for(String s: scale)
            str += " " + s;
        return str;
    }
}
