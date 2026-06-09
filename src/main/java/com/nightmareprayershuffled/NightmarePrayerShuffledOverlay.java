package com.nightmareprayershuffled;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import javax.inject.Inject;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.OverlayPriority;
import net.runelite.client.ui.overlay.components.PanelComponent;
import net.runelite.client.ui.overlay.components.TitleComponent;

public class NightmarePrayerShuffledOverlay extends Overlay
{
	private final NightmarePrayerShuffledPlugin plugin;
	private final NightmarePrayerShuffledConfig config;
	private final PanelComponent panelComponent = new PanelComponent();

	@Inject
	NightmarePrayerShuffledOverlay(NightmarePrayerShuffledPlugin plugin, NightmarePrayerShuffledConfig config)
	{
		this.plugin = plugin;
		this.config = config;
		setPosition(OverlayPosition.ABOVE_CHATBOX_RIGHT);
		setPriority(OverlayPriority.HIGH);
		setLayer(OverlayLayer.ABOVE_SCENE);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		if (!plugin.prayersShuffled || !config.showTextOverlay())
		{
			return null;
		}

		// Apply the configured font before rendering so TitleComponent picks it up
		Font font = config.overlayFont().getFont();
		Font originalFont = graphics.getFont();
		graphics.setFont(font);

		panelComponent.getChildren().clear();
		panelComponent.setBackgroundColor(config.panelColor());

		panelComponent.getChildren().add(TitleComponent.builder()
			.text("PRAYERS SHUFFLED")
			.color(config.textColor())
			.build());

		Dimension result = panelComponent.render(graphics);

		// Restore original font so downstream overlays are not affected
		graphics.setFont(originalFont);

		return result;
	}
}
