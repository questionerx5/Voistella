package com.questionerx5.voistella.content;

import com.github.yellowstonegames.grid.Coord;
import com.questionerx5.voistella.Feature;
import com.questionerx5.voistella.Level;
import com.questionerx5.voistella.Palette;
import com.questionerx5.voistella.component.feature.LevelChangeComponent;
import com.questionerx5.voistella.component.feature.WinComponent;

public class Features{ // TODO: this is questionable when i don't have FeatureData
    public static Feature gameEnder(Level level, Coord pos){
        Feature feature = new Feature(level, pos, 'O', Palette.LIME, "victory podium");
        level.addFeature(feature);
        feature.winComponent = new WinComponent();
        return feature;
    }
    public static Feature stairsDown(Level level, Coord pos, Level destinationLevel, Coord destinationCoord){
        Feature feature = new Feature(level, pos, '>', Palette.WHITE, "stairs leading down");
        level.addFeature(feature);
        feature.levelChangeComponent = new LevelChangeComponent(destinationCoord, destinationLevel, false);
        return feature;
    }
    public static Feature stairsUp(Level level, Coord pos, Level destinationLevel, Coord destinationCoord){
        Feature feature = new Feature(level, pos, '<', Palette.WHITE, "stairs leading up");
        level.addFeature(feature);
        feature.levelChangeComponent = new LevelChangeComponent(destinationCoord, destinationLevel, true);
        return feature;
    }

    private Features(){}
}
