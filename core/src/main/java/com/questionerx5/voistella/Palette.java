package com.questionerx5.voistella;

import com.github.yellowstonegames.core.DescriptiveColorRgb;
import com.github.tommyettinger.ds.ObjectIntMap;

public class Palette{
    private Palette(){}

    public static final int
    BLACK = DescriptiveColorRgb.describe("#000000"),
    DARKER_GREY = DescriptiveColorRgb.describe("#202020"),
    DARK_GREY = DescriptiveColorRgb.describe("#3f3f3f"),
    GREY = DescriptiveColorRgb.describe("#7f7f7f"),
    LIGHT_GREY = DescriptiveColorRgb.describe("#bfbfbf"),
    WHITE = DescriptiveColorRgb.describe("#ffffff"),

    RED = DescriptiveColorRgb.describe("#ff0000"),
    SALMON = DescriptiveColorRgb.describe("#ff7f7f"),
    ORANGE = DescriptiveColorRgb.describe("#ff7f00"),
    YELLOW = DescriptiveColorRgb.describe("#ffff00"),
    BROWN = DescriptiveColorRgb.describe("#825132"),
    LIME = DescriptiveColorRgb.describe("#00ff00"),
    GREEN = DescriptiveColorRgb.describe("#007f00"),
    CYAN = DescriptiveColorRgb.describe("#00ffff"),
    BLUE = DescriptiveColorRgb.describe("#0000ff"),
    MAGENTA = DescriptiveColorRgb.describe("#ff00ff"),

    STAMINA = SALMON,
    MANA = DescriptiveColorRgb.describe("#3fbfff"),

    ERROR = SALMON,
    WARN = DescriptiveColorRgb.describe("#FFFF7F")
    ;

    public static final ObjectIntMap<String> colors;
    static {
        colors = new ObjectIntMap<>();
        colors.put("black", BLACK);
        colors.put("darker grey", DARKER_GREY);
        colors.put("dark grey", DARK_GREY);
        colors.put("grey", GREY);
        colors.put("light grey", LIGHT_GREY);
        colors.put("white", WHITE);

        colors.put("red", RED);
        colors.put("salmon", SALMON);
        colors.put("orange", ORANGE);
        colors.put("yellow", YELLOW);
        colors.put("brown", BROWN);
        colors.put("lime", LIME);
        colors.put("green", GREEN);
        colors.put("cyan", CYAN);
        colors.put("blue", BLUE);
        colors.put("magenta", MAGENTA);

        colors.put("stamina", STAMINA);
        colors.put("mana", MANA);

        colors.put("error", ERROR);
        colors.put("warn", WARN);
    } 
}
