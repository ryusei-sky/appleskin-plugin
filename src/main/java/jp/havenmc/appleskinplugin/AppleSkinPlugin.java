package jp.havenmc.appleskinplugin;

import jp.havenmc.appleskinplugin.listener.PlayerJoinListener;
import jp.havenmc.appleskinplugin.service.ChannelService;
import jp.havenmc.appleskinplugin.task.SyncTask;
import org.bukkit.plugin.java.JavaPlugin;

public final class AppleSkinPlugin extends JavaPlugin {

    private ChannelService channelService;
    private SyncTask syncTask;

    @Override
    public void onEnable() {
        channelService = new ChannelService(this);
        channelService.register();

        syncTask = new SyncTask(this);

        getServer().getPluginManager().registerEvents(
                new PlayerJoinListener(syncTask),
                this
        );

        syncTask.runTaskTimer(this, 1L, 1L);
    }

    @Override
    public void onDisable() {
        if (syncTask != null) {
            syncTask.cancel();
            syncTask.clear();
            syncTask = null;
        }

        if (channelService != null) {
            channelService.unregister();
            channelService = null;
        }
    }
}
