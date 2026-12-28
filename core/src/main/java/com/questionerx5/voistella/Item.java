package com.questionerx5.voistella;

import com.github.yellowstonegames.grid.Coord;
import com.questionerx5.voistella.action.Action;
import com.questionerx5.voistella.action.WaitAction;
import com.questionerx5.voistella.component.item.*;

public class Item extends Entity{
    public EquippableComponent equippableComponent; // TODO: This doesn't seem very sustainable? Maybe check actual ECS implementations.
    public PotionComponent potionComponent;

    public Item(Level level, Coord pos, char glyph, int color, String name){
        setLevel(level, pos);
        this.glyph = glyph;
        this.color = color;
        this.name = name;
    }
    
    @Override
    protected int speed(){
        return -1;
    }

    @Override
    protected void removeFromLevel(Level level){
        level.removeItem(this);
    }
    @Override
    protected void addToLevel(Level level){
        level.addItem(this);
    }

    @Override
    public Action getAction(){
        return new WaitAction();
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Item other = (Item) obj;
        if (id != other.id)
            return false;
        return true;
    }
}