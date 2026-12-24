package com.questionerx5.voistella.screen;

import com.github.yellowstonegames.grid.Coord;
import com.questionerx5.voistella.Creature;
import com.questionerx5.voistella.Skill;
import com.questionerx5.voistella.Tile.TileFlag;
import com.questionerx5.voistella.action.SkillAction;

public class SkillTargetScreen extends TargetScreen{
    private Creature player;
    private Skill skill;
    private boolean lineBlocked;

    public SkillTargetScreen(BaseScreen superScreen, int offX, int offY, Creature player, Skill skill){
        this.player = player;
        this.skill = skill;
        super(superScreen, player.pos(), offX, offY);
    }

    @Override
    protected BaseScreen select(Coord target){
        if(lineBlocked){
            player.messageError("There's no clear line there.");
            return superScreen;
        }
        player.setNextAction(new SkillAction(skill, target));
        return superScreen;
    }

    @Override
    protected boolean valid(Coord target){
        lineBlocked = false;
        for(Coord point : line){
            if(player.level().tile(point).testFlag(TileFlag.BLOCKING)){
                lineBlocked = true;
                break;
            }
        }
        return !lineBlocked;
    }
}
