package com.nightmareprayershuffled;

import java.awt.Font;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.runelite.client.ui.FontManager;

@Getter
@RequiredArgsConstructor
public enum OverlayFont
{
	RUNESCAPE("RuneScape"),
	RUNESCAPE_SMALL("RuneScape Small"),
	RUNESCAPE_BOLD("RuneScape Bold");

	private final String displayName;

	@Override
	public String toString()
	{
		return displayName;
	}

	public Font getFont()
	{
		switch (this)
		{
			case RUNESCAPE_SMALL:
				return FontManager.getRunescapeSmallFont();
			case RUNESCAPE_BOLD:
				return FontManager.getRunescapeBoldFont();
			default:
				return FontManager.getRunescapeFont();
		}
	}
}
