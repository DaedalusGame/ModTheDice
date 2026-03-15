package com.bord.dice.modthedice.patches.dice;

import com.badlogic.gdx.graphics.Color;
import com.bord.dice.modthedice.lib.SpirePatch2;
import com.bord.dice.modthedice.lib.SpireReturn;
import com.tann.dice.gameplay.content.gen.pipe.regex.prnPart.PRNSidePos;
import com.tann.dice.gameplay.leaderboard.Leaderboard;


public class DisableLeaderboard {
    @SpirePatch2(
        clz = Leaderboard.class,
        method = "disableSubmit"
    )
    public static class DisableSubmit {
        public static SpireReturn<Boolean> Prefix()
        {
            return SpireReturn.Return(true);
        }
    }

    @SpirePatch2(
        clz = Leaderboard.class,
        method = "postScore"
    )
    public static class ClearPostMethod {
        public static SpireReturn<Void> Prefix()
        {
            return SpireReturn.Return();
        }

        /*public static void Replace(String name, final int score, final Runnable onSuccess, final Runnable onFail)
        {
            //NOOP
        }*/
    }
}
