package com.orbplugin.utils;

import com.orbplugin.OrbPlugin;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public final class ItemUtils {
    private static final String KEY = "soulbound";

    private ItemUtils() {}

    public static void setSoulbound(ItemStack item, OrbPlugin plugin) {
        if (item == null) return;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;
        NamespacedKey key = new NamespacedKey(plugin, KEY);
        meta.getPersistentDataContainer().set(key, PersistentDataType.BYTE, (byte)1);
        item.setItemMeta(meta);
    }

    public static boolean isSoulbound(ItemStack item, OrbPlugin plugin) {
        if (item == null) return false;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return false;
        NamespacedKey key = new NamespacedKey(plugin, KEY);
        return meta.getPersistentDataContainer().has(key, PersistentDataType.BYTE);
    }
}
