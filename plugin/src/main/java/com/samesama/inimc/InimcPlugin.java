package com.samesama.inimc;

import org.bukkit.plugin.java.JavaPlugin;

public final class InimcPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        // プラグイン起動時の処理
        getLogger().info("プラグインが有効化されました！");
    }

    @Override
    public void onDisable() {
        // プラグイン停止時の処理
        getLogger().info("プラグインが無効化されました。");
    }
}