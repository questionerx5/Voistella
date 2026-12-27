package com.questionerx5.voistella.content;

import com.github.tommyettinger.ds.ObjectObjectMap;
import com.questionerx5.voistella.ActionSupplier;
import com.questionerx5.voistella.Attack;
import com.questionerx5.voistella.Effect;
import com.questionerx5.voistella.EquipSlot;
import com.questionerx5.voistella.Palette;
import com.questionerx5.voistella.component.item.EquippableComponent;
import com.questionerx5.voistella.component.item.PotionComponent;
import com.questionerx5.voistella.data.ItemData;

public class Items{
    private static ObjectObjectMap<String, ItemData> items;
    public static ItemData get(String id){
        initItems();
        ItemData result = items.get(id);
        if(result == null){
            throw new RuntimeException("No item with id " + id);
        }
        return result;
    }
    private static void initItems(){
        if(items == null){
            items = new ObjectObjectMap<>();
            items.put("test:junk",
                new ItemData(',', Palette.BROWN, "junk")
            );
            items.put("test:sword",
                new ItemData(')', Palette.WHITE, "sword")
                .setEquippableComponent(new EquippableComponent(new Attack(6), EquipSlot.WEAPON))
            );
            items.put("test:bow",
                new ItemData(')', Palette.BROWN, "bow")
                .setEquippableComponent(new EquippableComponent(new Attack(2, 4.5), EquipSlot.WEAPON))
            );
            items.put("test:potion_health",
                new ItemData('!', Palette.RED, "health potion")
                .setPotionComponent(new PotionComponent(new Effect(ActionSupplier.HEAL(10))))
            );
            items.put("test:potion_regen",
                new ItemData('!', Palette.MAGENTA, "regen potion")
                .setPotionComponent(new PotionComponent(new Effect(20, ActionSupplier.HEAL(1))))
            );
            items.put("test:potion_delayed_health",
                new ItemData('!', Palette.SALMON, "delayed health potion")
                .setPotionComponent(new PotionComponent(new Effect(10, null, ActionSupplier.HEAL(20))))
            );
        }
    }

    private Items(){}
}
