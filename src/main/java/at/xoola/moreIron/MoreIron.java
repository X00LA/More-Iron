package at.xoola.moreIron;

import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.WorldLoadEvent;
import org.bukkit.generator.BlockPopulator;
import org.bukkit.generator.LimitedRegion;
import org.bukkit.generator.WorldInfo;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Random;

public final class MoreIron extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        // Plugin startup logic
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onWorldLoad(WorldLoadEvent event) {
        World world = event.getWorld();
        // Füge den eigenen Populator hinzu
        world.getPopulators().add(new OrePopulator());
    }

    public static class OrePopulator extends BlockPopulator {
        @Override
        public void populate(WorldInfo worldInfo, Random random, int chunkX, int chunkZ, LimitedRegion limitedRegion) {
            // Pre-1.17 iron ore generation settings
            generateOre(Material.IRON_ORE, 64, 9, 20, worldInfo, random, chunkX, chunkZ, limitedRegion);
            // Use the same settings for copper
            generateOre(Material.COPPER_ORE, 64, 9, 20, worldInfo, random, chunkX, chunkZ, limitedRegion);
        }

        public void generateOre(Material oreType, int maxY, int veinSize, int veinsPerChunk, WorldInfo worldInfo, Random random, int chunkX, int chunkZ, LimitedRegion limitedRegion) {
            for (int i = 0; i < veinsPerChunk; i++) {
                int x = chunkX * 16 + random.nextInt(16);
                int y = random.nextInt(maxY - worldInfo.getMinHeight()) + worldInfo.getMinHeight();
                int z = chunkZ * 16 + random.nextInt(16);

                // Use a simple random walk to create a vein
                for (int j = 0; j < veinSize; j++) {
                    if (y >= worldInfo.getMaxHeight() || y < worldInfo.getMinHeight()) continue;

                    if (limitedRegion.isInRegion(x, y, z)) {
                        Material type = limitedRegion.getType(x, y, z);
                        if (type == Material.STONE || type == Material.DEEPSLATE || type == Material.ANDESITE || type == Material.DIORITE || type == Material.GRANITE || type == Material.TUFF) {
                            limitedRegion.setType(x, y, z, oreType);
                        }
                    }

                    // Move to a nearby block
                    x += random.nextInt(3) - 1; // -1, 0, or 1
                    y += random.nextInt(3) - 1;
                    z += random.nextInt(3) - 1;
                }
            }
        }
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
