package com.questionerx5.voistella.screen;

import java.util.Map.Entry;

import com.github.tommyettinger.ds.ObjectList;
import com.github.yellowstonegames.press.SquidInput;
import com.questionerx5.voistella.Creature;
import com.questionerx5.voistella.Item;
import com.questionerx5.voistella.Main;
import com.questionerx5.voistella.Palette;

public class CreatureInfoScreen extends BaseScreen{
    private BaseScreen superScreen;
    private ObjectList<String> display;

    public CreatureInfoScreen(BaseScreen superScreen, Creature creature){
        super(superScreen.game);
        this.superScreen = superScreen;

        // TODO this stuff is gonna need to change as i add more things
        // TODO: This lets you see the stats of things you can't see; most notable with health
        display = new ObjectList<>();
        display.add(creature.glyph() + " " + creature.name());
        display.add("It has " + creature.health() + "/" + creature.maxHealth() + " health.");
        display.add("It does " + creature.attack().damage + " damage with its attacks.");
        for(Entry<Enum<?>, Item> equipped : creature.equippedItems().entrySet()){
            display.add("It has " + equipped.getValue().articleName(false) + " equipped (" + equipped.getKey().toString().toLowerCase() + " slot).");
        }
        if(creature.isAlly()){
            display.add("It is allied with you.");
        }
    }

    @Override
    public void render(float delta){
        game.fillRect(0, 0, Main.COLUMNS, Main.ROWS, Palette.DARK_GREY);
        int y = 1;
        for(String line : display){
            game.drawText(1, y, line);
            y++;
        }
        game.drawText(1, y, "Press Enter or Escape to return.");
    }

    @Override
    public BaseScreen handle(char key, boolean alt, boolean ctrl, boolean shift){
        if(key == SquidInput.ENTER || key == SquidInput.ESCAPE){
            return superScreen;
        }
        return this;
    }
}
