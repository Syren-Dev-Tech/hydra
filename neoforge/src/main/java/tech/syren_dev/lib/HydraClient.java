package tech.syren_dev.lib.hydra;

import tech.syren_dev.lib.hydra.cache.HydraCache;

/**
 * Main Hydra client entrypoint
 */
public final class HydraClient {
    public static void init() {
        HydraCache.registerReloadListener();
    }
}
