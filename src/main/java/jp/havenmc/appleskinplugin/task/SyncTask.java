package jp.havenmc.appleskinplugin.task;

import jp.havenmc.appleskinplugin.service.ChannelService;
import org.bukkit.GameRules;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class SyncTask extends BukkitRunnable {

    private final JavaPlugin plugin;

    private final Map<UUID, Float> saturationMap = new HashMap<>();
    private final Map<UUID, Float> exhaustionMap = new HashMap<>();
    private final Map<UUID, Boolean> naturalRegenerationMap = new HashMap<>();

    public SyncTask(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            update(player);
        }
    }

    private void update(Player player) {
        UUID uuid = player.getUniqueId();

        float saturation = player.getSaturation();
        Float previousSaturation = saturationMap.get(uuid);

        if (previousSaturation == null || Float.compare(previousSaturation, saturation) != 0) {
            player.sendPluginMessage(
                    plugin,
                    ChannelService.SATURATION,
                    ByteBuffer.allocate(Float.BYTES).putFloat(saturation).array()
            );
            saturationMap.put(uuid, saturation);
        }

        float exhaustion = player.getExhaustion();
        Float previousExhaustion = exhaustionMap.get(uuid);

        if (previousExhaustion == null || Float.compare(previousExhaustion, exhaustion) != 0) {
            player.sendPluginMessage(
                    plugin,
                    ChannelService.EXHAUSTION,
                    ByteBuffer.allocate(Float.BYTES).putFloat(exhaustion).array()
            );
            exhaustionMap.put(uuid, exhaustion);
        }

        boolean naturalRegeneration = Boolean.TRUE.equals(
                player.getWorld().getGameRuleValue(GameRules.NATURAL_HEALTH_REGENERATION)
        );

        Boolean previousNaturalRegeneration = naturalRegenerationMap.get(uuid);

        if (previousNaturalRegeneration == null || previousNaturalRegeneration != naturalRegeneration) {
            player.sendPluginMessage(
                    plugin,
                    ChannelService.NATURAL_REGENERATION,
                    new byte[]{(byte) (naturalRegeneration ? 1 : 0)}
            );
            naturalRegenerationMap.put(uuid, naturalRegeneration);
        }
    }

    public void onPlayerJoin(Player player) {
        removeCache(player);
    }

    public void onPlayerQuit(Player player) {
        removeCache(player);
    }

    private void removeCache(Player player) {
        UUID uuid = player.getUniqueId();

        saturationMap.remove(uuid);
        exhaustionMap.remove(uuid);
        naturalRegenerationMap.remove(uuid);
    }

    public void clear() {
        saturationMap.clear();
        exhaustionMap.clear();
        naturalRegenerationMap.clear();
    }
}
