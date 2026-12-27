package com.questionerx5.voistella.screen;

import java.util.Map.Entry;

import com.github.tommyettinger.ds.ObjectList;
import com.github.yellowstonegames.grid.Coord;
import com.questionerx5.voistella.Creature;
import com.questionerx5.voistella.Entity;

public class LookScreen extends TargetScreen{
    private Creature player;

    public LookScreen(BaseScreen superScreen, int offX, int offY, Creature player){
        this.player = player;
        ObjectList<Coord> targetables = new ObjectList<>();
        for(Coord c : player.memEntities().values()){
            if(!targetables.contains(c)){
                targetables.add(c);
            }
        }
        super(superScreen, player.pos(), targetables, offX, offY);
    }

    @Override
    protected BaseScreen select(Coord target){
        ObjectList<Entity> entities = new ObjectList<>();
        for(Entry<Entity, Coord> memory : player.memEntities().entrySet()){
            if(memory.getValue() == target){
                entities.add(memory.getKey());
            }
        }
        if(entities.isEmpty()){
            player.messageError("There's nothing there.");
            return superScreen;
        }
        if(entities.size() == 1){
            return EntityInfoSelectScreen.entityScreen(superScreen, entities.get(0)); 
        }
        return new EntityInfoSelectScreen(superScreen, entities.toArray(new Entity[0]));
    }

    @Override
    protected boolean valid(Coord target){
        return true;
    }
}
