package com.questionerx5.voistella;
// look there's nowhere better to put this
// TODO: Go through files, make formatting consistent (no spaces between identifier and left curly parenthesis, not sure for newline at EOF)

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.github.tommyettinger.ds.IntDeque;
import com.github.yellowstonegames.core.DescriptiveColorRgb;
import com.github.yellowstonegames.press.SquidInput;
import com.questionerx5.voistella.screen.BaseScreen;
import com.questionerx5.voistella.screen.StartScreen;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends Game{
    public static final int ROWS = 30;
    public static final int COLUMNS = 80;
    public static final float ROW_SCALE = 1.8f;
    public static final float COLUMN_SCALE = 1f;

    private static final int FONT_QUALITY = 72;
    private static final int FONT_SIZE = 40;

    public SpriteBatch batch;
    public OrthographicCamera camera;
    public FitViewport viewport;
    public FitViewport uiViewport;
    public BitmapFont font;
    public Texture pixel;
    public SquidInput input;

    private BaseScreen screen;

    @Override
    public void create(){
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        viewport = new FitViewport(COLUMNS * COLUMN_SCALE, ROWS * ROW_SCALE, camera);
        uiViewport = new FitViewport(COLUMNS * COLUMN_SCALE, ROWS * ROW_SCALE);
        pixel = new Texture("one singular pixel.png");

        input = new SquidInput((key, alt, ctrl, shift) -> {
            BaseScreen nextScreen = screen.handle(key, alt, ctrl, shift);
            if(nextScreen != null){
                this.screen = nextScreen;
                setScreen(nextScreen);
            }
        });
        Gdx.input.setInputProcessor(input);

        // Setup font.
        // TODO: Switch to TextraTypist?
        // ...it'd be Font::markup, then reading the Layout's glyphs.
        // or just figure out the needed multiplier to make the font line up exactly with the grid.
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("IosevkaFixed-Extended.ttf"));
        FreeTypeFontParameter parameter = new FreeTypeFontParameter();
        parameter.size = FONT_QUALITY;
        font = generator.generateFont(parameter);
        generator.dispose();
        font.setUseIntegerPositions(false);
        font.getData().setScale(viewport.getWorldHeight() / ROW_SCALE / Gdx.graphics.getHeight() / FONT_QUALITY * FONT_SIZE);
        font.setFixedWidthGlyphs(parameter.characters);

        this.screen = new StartScreen(this);
        setScreen(this.screen);
    }

    @Override
    public void render(){
        if(input.hasNext()){
            input.drain();
        }

        ScreenUtils.clear(Color.BLACK);

        screen.setCamera();
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        batch.begin();
        super.render();
        batch.end();

        uiViewport.apply();
        batch.setProjectionMatrix(uiViewport.getCamera().combined);
        batch.begin();
        if(screen != null) screen.renderUi(Gdx.graphics.getDeltaTime());
        batch.end();
    }

    @Override
    public void dispose(){
        batch.dispose();
        font.dispose();
        pixel.dispose();
    }

    // TODO: Have this use a camera (so I don't need to pass in left/top of screen into TargetScreens)

    /** Fills a grid square with a solid color.
     * @param color The color, as an int from {@link com.github.yellowstonegames.core.DescriptiveColorRgb}
     */
    public void fillCell(float x, float y, int color){
        fillRect(x, y, 1, 1, color);
    }
    /**
     * Fills a rectangle with a solid color.
     * @param color The color, as an int from {@link com.github.yellowstonegames.core.DescriptiveColorRgb}
     */
    public void fillRect(float x, float y, float width, float height, int color){
        batch.setPackedColor(DescriptiveColorRgb.toFloat(color));
        batch.draw(pixel, x * COLUMN_SCALE, (ROWS - y - height) * ROW_SCALE, width * COLUMN_SCALE, height * ROW_SCALE);
    }

    /** Draws a character at the given grid coordinates; does not set color. */
    private void drawCharUncolored(float x, float y, char glyph){
        font.draw(batch, Character.toString(glyph),
            (x + 0.5f) * COLUMN_SCALE - font.getSpaceXadvance() / 2,
            (ROWS - y - 1 + 0.5f) * ROW_SCALE + font.getCapHeight() / 2);
    }

    /** Draws the given character at the given grid coordinates, in white. */
    public void drawChar(float x, float y, char glyph){
        drawChar(x, y, glyph, Palette.WHITE);
    }
    /** Draws the given character at the given grid coordinates.
     * @param color The color, as an int from {@link com.github.yellowstonegames.core.DescriptiveColorRgb}
     */
    public void drawChar(float x, float y, char glyph, int color){
        Color.rgba8888ToColor(font.getColor(), color);
        drawCharUncolored(x, y, glyph);
    }
    
    /** Draws the given String starting at the given grid coordinates, in white. */
    public void drawText(float x, float y, String string){
        drawText(x, y, string, Palette.WHITE);
    }
    /** Draws the given String starting at the given grid coordinates. */
    public void drawText(float x, float y, String string, int initialColor){
        IntDeque colorStack = new IntDeque();
        Color.rgba8888ToColor(font.getColor(), initialColor);
        int lineNum = 0;
        for(String line : string.split("\\n")){
            int charsDrawn = 0;
            for(int i = 0; i < line.length(); i++){
                // yes, this is reinventing the wheel
                if(line.charAt(i) == '['){
                    if(i != line.length() - 1 && line.charAt(i + 1) == '['){
                        drawCharUncolored(x + charsDrawn, y + lineNum, '[');
                        charsDrawn++;
                        i++;
                        continue;
                    }
                    int closePos = line.indexOf(']', i);
                    if(closePos != -1){
                        if(closePos == i + 1){ // Empty tag = undo last color
                            Color.rgba8888ToColor(font.getColor(), colorStack.pop());
                            i = closePos;
                            continue;
                        }
                        else{
                            String colorString = line.substring(i + 1, closePos);
                            if(Palette.colors.containsKey(colorString)){
                                colorStack.push(Color.rgba8888(font.getColor()));
                                Color.rgba8888ToColor(font.getColor(), Palette.colors.get(colorString));
                                i = closePos;
                                continue;
                            }
                            else{
                                // Try to read a hex value?
                            }
                        }
                    }
                }
                drawCharUncolored(x + charsDrawn, y + lineNum, line.charAt(i));
                charsDrawn++;
            }
            lineNum++;
        }
    }
}