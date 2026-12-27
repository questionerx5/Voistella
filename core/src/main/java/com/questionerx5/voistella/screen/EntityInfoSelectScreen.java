package com.questionerx5.voistella.screen;

import com.questionerx5.voistella.Creature;
import com.questionerx5.voistella.Entity;
import com.questionerx5.voistella.Feature;
import com.questionerx5.voistella.Item;

public class EntityInfoSelectScreen extends SelectScreen{
    Entity[] entities;

    protected EntityInfoSelectScreen(BaseScreen superScreen, Entity[] entities){
        String[] choices = new String[entities.length];
        for(int i = 0; i < entities.length; i++){
            choices[i] = entities[i].glyph() + " " + entities[i].name();
        }
        super(superScreen, choices);
        this.entities = entities;
    }

    @Override
    protected BaseScreen action(int index){
        return entityScreen(superScreen, entities[index]);
    }

    public static BaseScreen entityScreen(BaseScreen superScreen, Entity entity){
        if(entity instanceof Creature c){
            return new CreatureInfoScreen(superScreen, c);
        }
        if(entity instanceof Item i){
            return new ItemInfoScreen(superScreen, i);
        }
        if(entity instanceof Feature f){
            return new FeatureInfoScreen(superScreen, f);
        }
        throw new RuntimeException("Unknown Entity subclass: " + entity.getClass());
    }
}
