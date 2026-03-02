package com.bord.dice.modthedice.patches.lwjgl3;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.bord.dice.modthedice.lib.SpirePatch2;
import com.bord.dice.modthedice.patches.HandleCrash;

@SpirePatch2(
    clz = Lwjgl3Application.class,
    method = "cleanup"
)
public class CloseMTSWindow
{
    public static void Postfix()
    {
        HandleCrash.maybeExit();
    }
}
