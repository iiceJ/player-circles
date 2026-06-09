package com.nightmareprayershuffled;

import java.awt.Color;
import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Range;

@ConfigGroup("nightmareprayershuffled")
public interface NightmarePrayerShuffledConfig extends Config
{
	@ConfigSection(
		name = "Prayer Highlight",
		description = "Options for the outline drawn around protection prayers",
		position = 0
	)
	String highlightSection = "highlight";

	@ConfigSection(
		name = "Text Overlay",
		description = "Options for the 'PRAYERS SHUFFLED' panel",
		position = 1
	)
	String textSection = "text";

	@ConfigSection(
		name = "InfoBox",
		description = "Options for the circular-arrows infobox indicator",
		position = 2
	)
	String infoBoxSection = "infobox";

	// ── Prayer highlight ──────────────────────────────────────────────────────

	@ConfigItem(
		keyName = "showPrayerHighlight",
		name = "Show prayer highlight",
		description = "Draw a coloured outline around the three protection prayers when the curse is active",
		section = highlightSection,
		position = 0
	)
	default boolean showPrayerHighlight()
	{
		return true;
	}

	@Alpha
	@ConfigItem(
		keyName = "highlightColor",
		name = "Highlight color",
		description = "Color (and opacity) of the outline drawn around the protection prayers",
		section = highlightSection,
		position = 1
	)
	default Color highlightColor()
	{
		return new Color(148, 0, 211, 220);
	}

	@Range(min = 1, max = 5)
	@ConfigItem(
		keyName = "strokeWidth",
		name = "Outline width",
		description = "Thickness of the prayer outline in pixels",
		section = highlightSection,
		position = 2
	)
	default int strokeWidth()
	{
		return 2;
	}

	// ── Text overlay ──────────────────────────────────────────────────────────

	@ConfigItem(
		keyName = "showTextOverlay",
		name = "Show text overlay",
		description = "Show a 'PRAYERS SHUFFLED' panel above the chatbox when the curse is active",
		section = textSection,
		position = 0
	)
	default boolean showTextOverlay()
	{
		return true;
	}

	@Alpha
	@ConfigItem(
		keyName = "panelColor",
		name = "Panel color",
		description = "Background color (and opacity) of the text overlay panel",
		section = textSection,
		position = 1
	)
	default Color panelColor()
	{
		return new Color(140, 0, 140, 200);
	}

	@ConfigItem(
		keyName = "textColor",
		name = "Text color",
		description = "Color of the 'PRAYERS SHUFFLED' text inside the panel",
		section = textSection,
		position = 2
	)
	default Color textColor()
	{
		return Color.WHITE;
	}

	@ConfigItem(
		keyName = "overlayFont",
		name = "Font",
		description = "Font used for the 'PRAYERS SHUFFLED' text",
		section = textSection,
		position = 3
	)
	default OverlayFont overlayFont()
	{
		return OverlayFont.RUNESCAPE;
	}

	// ── InfoBox ───────────────────────────────────────────────────────────────

	@ConfigItem(
		keyName = "showInfoBox",
		name = "Show infobox",
		description = "Show a circular-arrows indicator in the infobox area when prayers are shuffled",
		section = infoBoxSection,
		position = 0
	)
	default boolean showInfoBox()
	{
		return false;
	}

	@Alpha
	@ConfigItem(
		keyName = "infoBoxColor",
		name = "Infobox color",
		description = "Color (and opacity) of the circular-arrows infobox icon",
		section = infoBoxSection,
		position = 1
	)
	default Color infoBoxColor()
	{
		return new Color(148, 0, 211, 220);
	}
}
