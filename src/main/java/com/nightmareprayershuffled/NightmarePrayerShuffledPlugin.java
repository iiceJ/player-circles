package com.nightmareprayershuffled;

import com.google.inject.Provides;
import javax.inject.Inject;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.events.ChatMessage;
import net.runelite.api.events.GameStateChanged;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ConfigChanged;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;
import net.runelite.client.ui.overlay.infobox.InfoBoxManager;

@PluginDescriptor(
	name = "Nightmare Prayer Shuffle Indicator",
	description = "Shows an indicator when The Nightmare or Phosani's Nightmare has shuffled your prayers",
	tags = {"nightmare", "phosani", "prayer", "shuffle", "boss", "pvm", "ashihama"}
)
public class NightmarePrayerShuffledPlugin extends Plugin
{
	static final String CURSE_START = "The Nightmare has cursed you, shuffling your prayers!";
	static final String CURSE_END = "You feel the effects of the nightmare's curse wear off";

	@Inject
	private Client client;

	@Inject
	private OverlayManager overlayManager;

	@Inject
	private InfoBoxManager infoBoxManager;

	@Inject
	private NightmarePrayerShuffledOverlay overlay;

	@Inject
	private NightmarePrayerHighlightOverlay highlightOverlay;

	@Inject
	private NightmarePrayerShuffledConfig config;

	private NightmarePrayerShuffleInfoBox infoBox;

	boolean prayersShuffled = false;

	@Provides
	NightmarePrayerShuffledConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(NightmarePrayerShuffledConfig.class);
	}

	@Override
	protected void startUp()
	{
		overlayManager.add(overlay);
		overlayManager.add(highlightOverlay);
		infoBox = new NightmarePrayerShuffleInfoBox(this, config);
		infoBoxManager.addInfoBox(infoBox);
	}

	@Override
	protected void shutDown()
	{
		overlayManager.remove(overlay);
		overlayManager.remove(highlightOverlay);
		infoBoxManager.removeInfoBox(infoBox);
		infoBox = null;
		prayersShuffled = false;
	}

	@Subscribe
	public void onConfigChanged(ConfigChanged event)
	{
		if (!event.getGroup().equals("nightmareprayershuffled") || infoBox == null)
		{
			return;
		}
		// Rebuild the infobox icon whenever its color changes
		if (event.getKey().equals("infoBoxColor"))
		{
			infoBox.setImage(NightmarePrayerShuffleInfoBox.buildIcon(config.infoBoxColor()));
			infoBoxManager.updateInfoBoxImage(infoBox);
		}
	}

	@Subscribe
	public void onChatMessage(ChatMessage event)
	{
		if (event.getType() != ChatMessageType.GAMEMESSAGE)
		{
			return;
		}

		String message = event.getMessage();

		if (message.contains(CURSE_START))
		{
			prayersShuffled = true;
		}
		else if (message.contains(CURSE_END))
		{
			prayersShuffled = false;
		}
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged event)
	{
		// Reset if the player logs out or the world loads (e.g. boss phases and curse is cancelled)
		if (event.getGameState() == GameState.LOADING
			|| event.getGameState() == GameState.LOGIN_SCREEN
			|| event.getGameState() == GameState.HOPPING)
		{
			prayersShuffled = false;
		}
	}
}
