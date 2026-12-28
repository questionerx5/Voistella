package com.questionerx5.voistella;

import com.github.yellowstonegames.grid.Coord;
import com.github.yellowstonegames.text.Messaging;
import com.github.yellowstonegames.text.Pronoun;

public abstract class Entity extends Actor{
    protected Coord pos;
    public Coord pos(){
        return pos;
    }
    public void setPos(Coord pos){
        this.pos = pos;
        if(level == null){
            return;
        }
        updateCreatureSights();
    }
    protected void updateCreatureSights(){
        // Update sights of all creatures.
        for(Creature creature : level.creatures()){
            creature.memAddEntity(this);
        }
    }

    protected char glyph;
    public char glyph(){
        return glyph;
    }

    // Color, as an int from DescriptiveColorRgb.
    protected int color;
    public int color(){
        return color;
    }

    protected String name;
    protected boolean unique = false;
    public String name(){
        return name;
    }
    private boolean indefiniteArticleDetermined = false;
    private boolean usesAn = false;
    private static final String ARTICLES = "aeiouAEIOU";
    public void setUsesAn(boolean usesAn){
        this.usesAn = usesAn;
        this.indefiniteArticleDetermined = true;
    }
    public String articleName(boolean definite){
        if(!indefiniteArticleDetermined){
            usesAn = ARTICLES.contains(Character.toString(name.charAt(0)));
        }
        return (unique ? "" : (definite ? "the " : (usesAn ? "an " : "a "))) + name;
    }

    protected Level level;
    public Level level(){
        return level;
    }
    public boolean inWorld(){
        return level != null;
    }
    public void setLevel(Level level, Coord pos){
        if(this.level != null){
            removeFromLevel(this.level);
        }
        this.level = level;
        setPos(pos); //TODO: before or after the if statement? (could have setPos call this instead of the other way around)
        if(level != null){
            addToLevel(level);
        } 
    }
    protected abstract void removeFromLevel(Level level);
    protected abstract void addToLevel(Level level);

    public Entity(){
        setId();
    }

    public void displayEvent(DisplayEvent event){
        level.addEvent(event);
    } 

    public void emitMessage(String message, boolean definite, Creature target, boolean targetDefinite, String... extra){
        for(Creature creature : level.creatures()){
            // Don't message creatures that don't care about messages.
            if(!creature.receivesMessages()){
                continue;
            }
            boolean canSeeActor = creature == this || creature.canSee(this.pos);
            boolean canSeeTarget = creature == target || creature.canSee(target.pos);
            // Don't message the viewer if they can't see the actor or the target.
            if(!canSeeActor && !canSeeTarget){
                continue;
            }
            creature.message(Messaging.transform(
                message,
                canSeeActor ? this.articleName(definite) : "something",
                creature == this ? Pronoun.SECOND_PERSON_SINGULAR : Pronoun.NO_GENDER,
                canSeeTarget ? target.articleName(targetDefinite): "something",
                creature == target ? Pronoun.SECOND_PERSON_SINGULAR : Pronoun.NO_GENDER,
                extra
            ));
        }
    }
    public void emitMessage(String message, boolean definite, String... extra){
        for(Creature creature : level.creatures()){
            // Don't message creatures that don't care about messages.
            if(!creature.receivesMessages()){
                continue;
            }
            if(creature != this && !creature.canSee(this.pos)){
                continue;
            }
            //apparently there's no Messaging.transform() without a target and with an extra. squidsquad devs,
            String text = Messaging.transform(
                message,
                this.articleName(definite),
                creature == this ? Pronoun.SECOND_PERSON_SINGULAR : Pronoun.NO_GENDER
            );
            if(extra != null && extra.length > 0){
                for (int i = 0; i < extra.length; i++){
                    text = text.replaceFirst("~", extra[i]);
                }
            }
            creature.message(text);
        }
    }
}