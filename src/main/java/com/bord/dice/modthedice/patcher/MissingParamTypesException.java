package com.bord.dice.modthedice.patcher;

import com.bord.dice.modthedice.lib.SpirePatch;
import javassist.CtClass;

public class MissingParamTypesException extends Exception
{
    public MissingParamTypesException(CtClass patchClass, SpirePatch patch)
    {
        super(String.format("Patch %s\nPatching %s.%s:\nHas overloads and no paramtypes defined", patchClass.getName(), patch.cls(), patch.method()));
    }
}
