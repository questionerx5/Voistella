package com.questionerx5.voistella.screen;

import com.github.tommyettinger.ds.ObjectList;
import com.github.yellowstonegames.press.SquidInput;
import com.questionerx5.voistella.Feature;
import com.questionerx5.voistella.Main;
import com.questionerx5.voistella.Palette;

public class FeatureInfoScreen extends BaseScreen{
    private BaseScreen superScreen;
    private ObjectList<String> display;

    public FeatureInfoScreen(BaseScreen superScreen, Feature feature){
        super(superScreen.game);
        this.superScreen = superScreen;

        display = new ObjectList<>();
        display.add(feature.glyph() + " " + feature.name());
        if(feature.levelChangeComponent != null){
            display.add("This leads to " + feature.levelChangeComponent.level.name() + ".");
        }
        if(feature.winComponent != null){
            display.add("This is your goal!");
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
