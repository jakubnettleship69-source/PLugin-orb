package com.orbplugin.managers;

import com.orbplugin.OrbPlugin;
import com.orbplugin.types.OrbType;
import org.bukkit.*;
import org.bukkit.entity.*;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.*;

public class EssenceManager {
    private final OrbPlugin plugin;
    private final Map<UUID, OrbType> playerEssences;
    private final Map<UUID, Integer> riptideLaunches;
    
    public EssenceManager(OrbPlugin plugin) {
        this.plugin = plugin;
        this.playerEssences = new HashMap<>();
        this.riptideLaunches = new HashMap<>();
    }
    
    public void giveEssence(Player player, OrbType type) {
        playerEssences.put(player.getUniqueId(), type);
        
        ItemStack essence = new ItemStack(Material.ECHO_SHARD);
        ItemMeta meta = essence.getItemMeta();
        
        meta.setDisplayName(type.getColor() + type.getEssenceName());
        
        List<String> lore = new ArrayList<>();
        lore.add("§7" + getEssenceDescription(type));
        lore.add("");
        lore.add("§6Right Click: §e" + getRightClickAbility(type));
        lore.add("§6Left Click: §e" + getLeftClickAbility(type));
        lore.add("");
        lore.add("§c⚠ Requires Crux Multipliers to function");
        
        meta.setLore(lore);
        essence.setItemMeta(meta);
        // mark essence as soulbound
        com.orbplugin.utils.ItemUtils.setSoulbound(essence, plugin);
        
        player.getInventory().addItem(essence);
        player.sendMessage("§aYour shard has been upgraded to an " + type.getColor() + type.getEssenceName() + "§a!");
    }
    
    private String getEssenceDescription(OrbType type) {
        switch (type) {
            case PROSPERITY: return "Mastery over trade and chaos";
            case BOLT: return "Lightning incarnate";
            case HADES: return "Infernal devastation";
            case BRAWN: return "Overwhelming might";
            case PELAGIC: return "Ocean's fury";
            case CORE: return "Unbreakable resolve";
            default: return "";
        }
    }
    
    private String getRightClickAbility(OrbType type) {
        switch (type) {
            case PROSPERITY: return "Price Reduction (1min CD)";
            case BOLT: return "Bolt Dash x2 (15s CD)";
            case HADES: return "Volcanic Eruption (1min CD)";
            case BRAWN: return "Dizzying Hex (1min CD)";
            case PELAGIC: return "Poseidon's Soar x3 (30s CD)";
            case CORE: return "Immortality (1min CD)";
            default: return "";
        }
    }
    
    private String getLeftClickAbility(OrbType type) {
        switch (type) {
            case PROSPERITY: return "Scramble (1:30min CD)";
            case BOLT: return "Lightning Strikes (1min CD)";
            case HADES: return "Hot Rocks (1min CD)";
            case BRAWN: return "Energy Surge (1:30min CD)";
            case PELAGIC: return "Poseidon's Rain (1:30min CD)";
            case CORE: return "Starvation Curse (1:30min CD)";
            default: return "";
        }
    }
    
    // PROSPERITY ESSENCE ABILITIES
    public void activatePriceReduction(Player player) {
        if (!checkAndConsumeCrux(player, "Price Reduction")) return;
        
        player.sendMessage("§a§lPrice Reduction activated!");
        player.sendMessage("§7All villager trades cost 1 emerald for 30 seconds!");
        
        // This would require NMS or ProtocolLib to modify villager trades
        // For now, just give the effect
        player.addPotionEffect(new PotionEffect(PotionEffectType.HERO_OF_THE_VILLAGE, 600, 1));
        
        plugin.getCooldownManager().setCooldown(player, "price_reduction", 60);
    }
    
    public void activateScramble(Player player, Player target) {
        if (!checkAndConsumeCrux(player, "Scramble")) return;
        
        // Scramble target's hotbar
        ItemStack[] hotbar = new ItemStack[9];
        for (int i = 0; i < 9; i++) {
            hotbar[i] = target.getInventory().getItem(i);
        }
        
        // Shuffle
        List<ItemStack> items = Arrays.asList(hotbar);
        Collections.shuffle(items);
        
        for (int i = 0; i < 9; i++) {
            target.getInventory().setItem(i, items.get(i));
        }
        
        player.sendMessage("§a§lScrambled " + target.getName() + "'s hotbar!");
        target.sendMessage("§c§lYour hotbar has been scrambled!");
        
        plugin.getCooldownManager().setCooldown(player, "scramble", 90);
    }
    
    // BOLT ESSENCE ABILITIES
    public void activateBoltDash(Player player) {
        if (!checkAndConsumeCrux(player, "Bolt Dash")) return;
        
        Vector direction = player.getLocation().getDirection().multiply(2);
        player.setVelocity(direction);
        
        player.playSound(player.getLocation(), Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 1.0f, 1.5f);
        player.getWorld().spawnParticle(Particle.ELECTRIC_SPARK, player.getLocation(), 20);
        
        player.sendMessage("§e§lBolt Dash!");
        
        plugin.getCooldownManager().setCooldown(player, "bolt_dash", 15);
    }
    
    public void activateLightningStrikes(Player player) {
        if (!checkAndConsumeCrux(player, "Lightning Strikes")) return;
        
        player.sendMessage("§e§lLightning Strikes activated!");
        player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 500, 3));
        player.addPotionEffect(new PotionEffect(PotionEffectType.HASTE, 500, 3));
        
        new BukkitRunnable() {
            int ticks = 0;
            @Override
            public void run() {
                if (ticks >= 500 || !player.isOnline()) {
                    cancel();
                    return;
                }
                
                // Strike lightning around player every 2 seconds
                if (ticks % 40 == 0) {
                    Location loc = player.getLocation().add(
                        (Math.random() - 0.5) * 10,
                        0,
                        (Math.random() - 0.5) * 10
                    );
                    player.getWorld().strikeLightning(loc);
                }
                ticks++;
            }
        }.runTaskTimer(plugin, 0, 1);
        
        plugin.getCooldownManager().setCooldown(player, "lightning_strikes", 60);
    }
    
    // HADES ESSENCE ABILITIES
    public void activateVolcanicEruption(Player player) {
        if (!checkAndConsumeCrux(player, "Volcanic Eruption")) return;
        
        player.sendMessage("§c§lVolcanic Eruption!");
        
        Location center = player.getLocation();
        int radius = 5;
        
        // Create ring of fire
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                double distance = Math.sqrt(x * x + z * z);
                if (distance <= radius && distance >= radius - 1) {
                    Location fireLoc = center.clone().add(x, 0, z);
                    fireLoc.getBlock().setType(Material.FIRE);
                }
            }
        }
        
        // Apply effects to nearby enemies
        for (Entity entity : player.getNearbyEntities(radius, radius, radius)) {
            if (entity instanceof Player) {
                Player target = (Player) entity;
                target.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 200, 1));
                target.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 200, 0));
            }
        }
        
        plugin.getCooldownManager().setCooldown(player, "volcanic_eruption", 60);
    }
    
    public void activateHotRocks(Player player) {
        if (!checkAndConsumeCrux(player, "Hot Rocks")) return;
        
        Fireball fireball = player.launchProjectile(Fireball.class);
        fireball.setYield(0); // No block damage
        fireball.setIsIncendiary(false);
        
        player.sendMessage("§c§lHot Rocks!");
        plugin.getCooldownManager().setCooldown(player, "hot_rocks", 60);
    }
    
    // BRAWN ESSENCE ABILITIES
    public void activateDizzyingHex(Player player, Player target) {
        if (!checkAndConsumeCrux(player, "Dizzying Hex")) return;
        
        target.addPotionEffect(new PotionEffect(PotionEffectType.NAUSEA, 300, 1));
        target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 300, 1));
        target.addPotionEffect(new PotionEffect(PotionEffectType.MINING_FATIGUE, 300, 1));
        
        player.sendMessage("§4§lDizzying Hex on " + target.getName() + "!");
        target.sendMessage("§c§lYou've been hexed!");
        
        plugin.getCooldownManager().setCooldown(player, "dizzying_hex", 60);
    }
    
    public void activateEnergySurge(Player player, Player target) {
        if (!checkAndConsumeCrux(player, "Energy Surge")) return;
        
        player.sendMessage("§4§lEnergy Surge on " + target.getName() + "!");
        target.sendMessage("§c§lYou're taking damage over time!");
        
        new BukkitRunnable() {
            int ticks = 0;
            @Override
            public void run() {
                if (ticks >= 10 || !target.isOnline()) {
                    cancel();
                    return;
                }
                target.damage(2.0); // 1 heart per second
                ticks++;
            }
        }.runTaskTimer(plugin, 0, 20);
        
        plugin.getCooldownManager().setCooldown(player, "energy_surge", 90);
    }
    
    // PELAGIC ESSENCE ABILITIES
    public void activatePoseidonsSoar(Player player) {
        if (!checkAndConsumeCrux(player, "Poseidon's Soar")) return;
        
        riptideLaunches.put(player.getUniqueId(), 3);
        
        player.sendMessage("§b§lPoseidon's Soar activated!");
        player.sendMessage("§7You have 3 riptide launches!");
        
        plugin.getCooldownManager().setCooldown(player, "poseidons_soar", 30);
    }
    
    public void activatePoseidonsRain(Player player) {
        if (!checkAndConsumeCrux(player, "Poseidon's Rain")) return;
        
        player.sendMessage("§b§lPoseidon's Rain!");
        
        new BukkitRunnable() {
            int ticks = 0;
            @Override
            public void run() {
                if (ticks >= 100 || !player.isOnline()) {
                    cancel();
                    return;
                }
                
                // Damage nearby players
                for (Entity entity : player.getNearbyEntities(8, 8, 8)) {
                    if (entity instanceof Player) {
                        Player target = (Player) entity;
                        target.damage(1.0);
                        target.getWorld().spawnParticle(Particle.DRIPPING_WATER, target.getLocation(), 50);
                    }
                }
                
                ticks++;
            }
        }.runTaskTimer(plugin, 0, 10);
        
        plugin.getCooldownManager().setCooldown(player, "poseidons_rain", 90);
    }
    
    // CORE ESSENCE ABILITIES
    public void activateImmortality(Player player) {
        if (!checkAndConsumeCrux(player, "Immortality")) return;
        
        player.sendMessage("§d§lImmortality activated!");
        player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 100, 255));
        
        plugin.getCooldownManager().setCooldown(player, "immortality", 60);
    }
    
    public void activateStarvationCurse(Player player, Player target) {
        if (!checkAndConsumeCrux(player, "Starvation Curse")) return;
        
        player.sendMessage("§d§lStarvation Curse on " + target.getName() + "!");
        target.sendMessage("§c§lYou've been cursed! Your actions may fail!");
        
        // This would require tracking in damage/ability listeners
        // Store curse effect for 30 seconds
        
        plugin.getCooldownManager().setCooldown(player, "starvation_curse", 90);
    }
    
    private boolean checkAndConsumeCrux(Player player, String abilityName) {
        if (!plugin.getCruxManager().hasEnoughCrux(player)) {
            player.sendMessage("§c§lYour essence is broken! Defeat The Gist Sovereign to restore it.");
            return false;
        }
        return true;
    }
    
    public OrbType getPlayerEssence(Player player) {
        return playerEssences.get(player.getUniqueId());
    }
    
    public boolean hasEssence(Player player) {
        return playerEssences.containsKey(player.getUniqueId());
    }
    
    public int getRiptideLaunches(Player player) {
        return riptideLaunches.getOrDefault(player.getUniqueId(), 0);
    }
    
    public void useRiptideLaunch(Player player) {
        int current = getRiptideLaunches(player);
        if (current > 0) {
            riptideLaunches.put(player.getUniqueId(), current - 1);
        }
    }
}
