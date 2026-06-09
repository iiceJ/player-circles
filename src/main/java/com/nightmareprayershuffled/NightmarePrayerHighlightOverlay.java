package com.nightmareprayershuffled;

import java.awt.BasicStroke;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Stroke;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.api.EnumComposition;
import net.runelite.api.EnumID;
import net.runelite.api.ItemComposition;
import net.runelite.api.ParamID;
import net.runelite.api.gameval.InterfaceID;
import net.runelite.api.gameval.VarbitID;
import net.runelite.api.widgets.Widget;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;

public class NightmarePrayerHighlightOverlay extends Overlay
{
	// Level requirements uniquely identify the three protection prayers in the normal prayer book
	private static final int PROTECT_FROM_MAGIC_LEVEL = 37;
	private static final int PROTECT_FROM_MISSILES_LEVEL = 40;
	private static final int PROTECT_FROM_MELEE_LEVEL = 43;

	// Ruinous Powers prayer book (varbit value 1) has no protection prayers
	private static final int RUINOUS_POWERS_PRAYERBOOK = 1;

	private final Client client;
	private final NightmarePrayerShuffledPlugin plugin;
	private final NightmarePrayerShuffledConfig config;

	@Inject
	NightmarePrayerHighlightOverlay(Client client, NightmarePrayerShuffledPlugin plugin, NightmarePrayerShuffledConfig config)
	{
		this.client = client;
		this.plugin = plugin;
		this.config = config;
		setPosition(OverlayPosition.DYNAMIC);
		setLayer(OverlayLayer.ABOVE_WIDGETS);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		if (!plugin.prayersShuffled || !config.showPrayerHighlight())
		{
			return null;
		}

		// Ruinous Powers has no standard protection prayers
		int prayerbook = client.getVarbitValue(VarbitID.PRAYERBOOK);
		if (prayerbook == RUINOUS_POWERS_PRAYERBOOK)
		{
			return null;
		}

		// Prayer book tab must be open
		Widget prayerbookRoot = client.getWidget(InterfaceID.PRAYERBOOK, 0);
		if (prayerbookRoot == null || prayerbookRoot.isHidden())
		{
			return null;
		}

		// Select the right enum — players may have Deadeye and/or Mystic Vigour unlocked
		boolean deadeye = client.getVarbitValue(VarbitID.PRAYER_DEADEYE_UNLOCKED) != 0;
		boolean vigour = client.getVarbitValue(VarbitID.PRAYER_MYSTIC_VIGOUR_UNLOCKED) != 0;
		int enumId;
		if (deadeye && vigour)
		{
			enumId = EnumID.PRAYERS_NORMAL_DEADEYE_MYSTIC_VIGOUR;
		}
		else if (deadeye)
		{
			enumId = EnumID.PRAYERS_NORMAL_DEADEYE;
		}
		else if (vigour)
		{
			enumId = EnumID.PRAYERS_NORMAL_MYSTIC_VIGOUR;
		}
		else
		{
			enumId = EnumID.PRAYERS_NORMAL;
		}

		EnumComposition prayerEnum = client.getEnum(enumId);

		Stroke originalStroke = graphics.getStroke();
		graphics.setStroke(new BasicStroke(config.strokeWidth()));
		graphics.setColor(config.highlightColor());

		for (int key : prayerEnum.getKeys())
		{
			int itemId = prayerEnum.getIntValue(key);
			ItemComposition prayerObj = client.getItemDefinition(itemId);
			int level = prayerObj.getIntValue(ParamID.OC_PRAYER_LEVEL);

			if (level == PROTECT_FROM_MAGIC_LEVEL
				|| level == PROTECT_FROM_MISSILES_LEVEL
				|| level == PROTECT_FROM_MELEE_LEVEL)
			{
				Widget prayerWidget = client.getWidget(prayerObj.getIntValue(ParamID.OC_PRAYER_COMPONENT));
				if (prayerWidget != null && !prayerWidget.isHidden())
				{
					Rectangle bounds = prayerWidget.getBounds();
					graphics.drawRect(bounds.x, bounds.y, bounds.width, bounds.height);
				}
			}
		}

		graphics.setStroke(originalStroke);
		return null;
	}
}
