package com.questionerx5.voistella.screen;

import com.questionerx5.voistella.Creature;
import com.questionerx5.voistella.Skill;

public class SkillSelectScreen extends SelectScreen{
    private Creature player;
    private int offX, offY;
    
    public SkillSelectScreen(BaseScreen superScreen, Creature player, int offX, int offY){
        String[] choices = new String[player.skills().size()];
        for(int i = 0; i < choices.length; i++){
            choices[i] = player.skills().get(i).name() + " (" + player.skills().get(i).costs(player) + ")";
        }
        super(superScreen, choices);
        this.player = player;
        this.offX = offX;
        this.offY = offY;
    }

    @Override
    protected BaseScreen action(int index){
        Skill skill = player.skills().get(index);
        if(!skill.castable(player)){
            player.messageError(skill.noncastableReason(player));
            return superScreen;
        }
        return new SkillTargetScreen(superScreen, offX, offY, player, player.skills().get(index));
    }
}
