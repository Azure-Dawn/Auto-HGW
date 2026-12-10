package dev.azure.dawn.autohgw;

import net.labymod.api.event.Subscribe;
import net.labymod.api.event.client.input.KeyEvent;
import net.labymod.api.event.client.input.KeyEvent.State;

public class AutoHGWTickListener {

  private final AutoHGWAddon addon;

  public AutoHGWTickListener(AutoHGWAddon addon) {
    this.addon = addon;
  }

  @Subscribe
  public void onKeyPress(KeyEvent event) {
    if (event.state() != State.PRESS) {
      return;
    }

    AutoHGWConfiguration configuration = this.addon.configuration();
    if (!configuration.enabled().get()) {
      return;
    }

    // Avoid triggering the shortcut while a screen or text field is active.
    if (this.addon.labyAPI().minecraft().minecraftWindow().isScreenOpened()) {
      return;
    }

    if (configuration.hgwKey().get() == null
        || !configuration.hgwKey().get().equals(event.key())) {
      return;
    }

    // Send exactly "HGW" without a slash, prefix, or additional text.
    if (this.addon.labyAPI().minecraft().chatExecutor() != null) {
      this.addon.labyAPI().minecraft().chatExecutor().chat("HGW");
    }
  }
}
