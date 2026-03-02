package com.bord.dice.modthedice.lib;

import java.util.ArrayList;
import java.util.List;

import com.bord.dice.modthedice.finders.InOrderFinder;
import com.bord.dice.modthedice.finders.InOrderMultiFinder;
import com.bord.dice.modthedice.finders.MatchFinderExprEditor;
import com.bord.dice.modthedice.patcher.PatchingException;

import javassist.CannotCompileException;
import javassist.CtBehavior;

public class LineFinder {

    private LineFinder() {}

    public static final int[] findAllInOrder(CtBehavior ctMethodToPatch, Matcher finalMatch) throws CannotCompileException, PatchingException {
        return findAllInOrder(ctMethodToPatch, new ArrayList<>(), finalMatch);
    }

    public static final int[] findAllInOrder(CtBehavior ctMethodToPatch, List<Matcher> expectedMatches, Matcher finalMatch) throws CannotCompileException, PatchingException {
        MatchFinderExprEditor editor = new InOrderMultiFinder(expectedMatches, finalMatch);
        ctMethodToPatch.instrument(editor);
        if (!editor.didFindLocation()) {
            throw new PatchingException(ctMethodToPatch, "Location matching given description could not be found for patch");
        }
        return editor.getFoundLocations();
    }

    public static final int[] findInOrder(CtBehavior ctMethodToPatch, Matcher finalMatch) throws CannotCompileException, PatchingException {
        return findInOrder(ctMethodToPatch, new ArrayList<>(), finalMatch);
    }

    public static final int[] findInOrder(CtBehavior ctMethodToPatch, List<Matcher> expectedMatches, Matcher finalMatch) throws CannotCompileException, PatchingException {
        MatchFinderExprEditor editor = new InOrderFinder(expectedMatches, finalMatch);
        ctMethodToPatch.instrument(editor);
        if (!editor.didFindLocation()) {
            throw new PatchingException(ctMethodToPatch, "Location matching given description could not be found for patch");
        }
        return editor.getFoundLocations();
    }

}
