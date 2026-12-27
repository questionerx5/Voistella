package com.questionerx5.voistella.worldgen;

import com.github.yellowstonegames.grid.Coord;
import com.questionerx5.voistella.Creature;
import com.questionerx5.voistella.Level;
import com.questionerx5.voistella.World;
import com.questionerx5.voistella.content.*;
import com.questionerx5.voistella.data.CreatureData;

public class WorldConstructor{
    private WorldConstructor(){}

    public static World generate(CreatureData player){
        return linkLevelBuilders(
            new LevelBuilder(30, 30)
            .addStartRoom(new FixedRoomSupplier("""
                ##########
                #........#
                #.##..#..#
                #........#
                #........#
                #..#..#..#
                #..####..#
                #........#
                ##########"""))
            .addRooms(100, new BoxRoomSupplier(2, 2, 4, 4), new BoxRoomSupplier(2, 2, 4, 4), new BoxRoomSupplier(6, 6, 8, 8))
            .addLoops()
            .placeEntitiesNonBlocking(Items.get("test:potion_health"), 7)
            .placeEntitiesNonBlocking(Items.get("test:potion_regen"), 7)
            .placeEntitiesNonBlocking(Items.get("test:potion_delayed_health"), 7)
            .placePlayer(player)
            .placeEntities(Creatures.get("test:fungus"), 5)
            .placeEntities(Creatures.get("test:bat"), 5)
            .placeEntities(Creatures.get("test:zombie"), 1)
            .randomStairs(),

            new LevelBuilder(25, 25)
            .addStartRoom(new BoxRoomSupplier(8, 8))
            .addRooms(50, new BoxRoomSupplier(3, 3, 7, 7))
            .addLoops()
            .placeEntities(Creatures.get("test:fungus"), 50)
            .placeEntities(Creatures.getCopy("test:helper").setAlly(true), 1)
            .placeEntities(Creatures.get("test:scaredy_cat"), 3)
            .randomStairs(),

            new LevelBuilder(30, 30)
            .addStartRoom(new FixedRoomSupplier("""
                    #############
                    #...........#
                    #.####.####.#
                    #.#.......#.#
                    #.#.#####.#.#
                    #.#.#...#.#.#
                    #.#.......#.#
                    #.#.#...#.#.#
                    #.#.#####.#.#
                    #.#.......#.#
                    #.####.####.#
                    #...........#
                    #############""")
                .addEntity(new PlacedEntity(Creatures.get("test:zombie"), Coord.get(5, 5)))
                .addEntity(new PlacedEntity(Creatures.get("test:zombie"), Coord.get(5, 6)))
                .addEntity(new PlacedEntity(Creatures.get("test:zombie"), Coord.get(5, 7)))
                .addEntity(new PlacedEntity(Creatures.get("test:zombie"), Coord.get(6, 5)))
                .addEntity(new PlacedEntity(Creatures.getCopy("test:goblin")
                    .setEquipment(Items.get("test:bow")), Coord.get(6, 6)))
                .addEntity(new PlacedEntity(Creatures.get("test:zombie"), Coord.get(6, 7)))
                .addEntity(new PlacedEntity(Creatures.get("test:zombie"), Coord.get(7, 5)))
                .addEntity(new PlacedEntity(Creatures.get("test:zombie"), Coord.get(7, 6)))
                .addEntity(new PlacedEntity(Creatures.get("test:zombie"), Coord.get(7, 7)))
            )
            .addRooms(150, new BoxRoomSupplier(2, 2, 4, 4))
            .addLoops()
            .placeEntities(Creatures.get("test:zombie"), 15)
            .placeEntities(Creatures.getCopy("test:helper").setAlly(true), 1)
            .randomStairs(),

            new LevelBuilder(50, 50)
            .addStartRoom(new CaveRoomSupplier(48, 48))
            .addRooms(50, new CaveRoomSupplier(15, 15))
            .addLoops()
            .placeEntitiesNonBlocking(Items.get("test:junk"), 50)
            .placeEntities(Creatures.get("test:bat"), 20)
            .placeEntities(Creatures.get("test:rogue"), 5)
            .placeEntities(Creatures.get("test:stealer"), 25)
            .placeEntities(Creatures.getCopy("test:goblin").setEquipment(Items.get("test:bow")), 5)
            .randomStairs()
        );
    }

    private static Creature player;
    /** @return the player entity from the last call to linkLevelBuilders() */
    public static Creature player(){
        return player;
    }
    
    public static World linkLevelBuilders(LevelBuilder... builders){
        Level[] levels = new Level[builders.length];
        for(int i = 0; i < builders.length; i++){
            levels[i] = builders[i].build("Level " + i);
        }
        player = builders[0].player();
        for(int i = 0; i < builders.length; i++){
            if(i != 0){
                for(Coord stairsUp : builders[i].stairsUp()){
                    Features.stairsUp(levels[i], stairsUp, levels[i - 1], builders[i - 1].stairsDown().get(0));
                }
            }
            if(i != builders.length - 1){
                for(Coord stairsDown : builders[i].stairsDown()){
                    Features.stairsDown(levels[i], stairsDown, levels[i + 1], builders[i + 1].stairsUp().get(0));
                }
            }
        }
        Features.gameEnder(levels[levels.length - 1], levels[levels.length - 1].openPoint());
        return new World(levels);
    }
}