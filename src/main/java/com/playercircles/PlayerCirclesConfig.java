package com.playercircles;

import java.awt.Color;
import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Range;

@ConfigGroup("playercircles")
public interface PlayerCirclesConfig extends Config
{
	@ConfigSection(
		name = "3D circle",
		description = "Settings for the 3D disc rendered in the game world",
		position = 0
	)
	String appearanceSection = "appearance";

	@ConfigSection(
		name = "2D ring",
		description = "Settings for the 2D overlay ring drawn on screen",
		position = 1,
		closedByDefault = true
	)
	String twoDSection = "twoD";

	// ---- 3D circle ----

	@ConfigItem(
		keyName = "enable3d",
		name = "Enable 3D circle",
		description = "Render a 3D disc in the game world under players",
		section = appearanceSection,
		position = 0
	)
	default boolean enable3d()
	{
		return true;
	}

	@ConfigItem(
		keyName = "drawSelf",
		name = "Own player",
		description = "Draw 3D circle under your own character",
		section = appearanceSection,
		position = 1
	)
	default boolean drawSelf()
	{
		return true;
	}

	@ConfigItem(
		keyName = "drawFriends",
		name = "Friends",
		description = "Draw 3D circle under friends",
		section = appearanceSection,
		position = 2
	)
	default boolean drawFriends()
	{
		return true;
	}

	@ConfigItem(
		keyName = "drawClan",
		name = "Clan members",
		description = "Draw 3D circle under clan chat members",
		section = appearanceSection,
		position = 3
	)
	default boolean drawClan()
	{
		return true;
	}

	@ConfigItem(
		keyName = "drawTeam",
		name = "Friends chat members",
		description = "Draw 3D circle under members of your friends chat",
		section = appearanceSection,
		position = 4
	)
	default boolean drawTeam()
	{
		return true;
	}

	@ConfigItem(
		keyName = "drawParty",
		name = "Party members",
		description = "Draw 3D circle under RuneLite party members",
		section = appearanceSection,
		position = 5
	)
	default boolean drawParty()
	{
		return true;
	}

	@ConfigItem(
		keyName = "drawOthers",
		name = "All other players",
		description = "Draw 3D circle under all other players",
		section = appearanceSection,
		position = 6
	)
	default boolean drawOthers()
	{
		return false;
	}

	@ConfigItem(
		keyName = "drawOthersPvp",
		name = "Other players (PVP only)",
		description = "Draw 3D circle under non-categorised players only when in wilderness or a PVP world",
		section = appearanceSection,
		position = 7
	)
	default boolean drawOthersPvp()
	{
		return false;
	}

	@Alpha
	@ConfigItem(
		keyName = "selfColor",
		name = "Own color",
		description = "Shadow color for your own character",
		section = appearanceSection,
		position = 8
	)
	default Color selfColor()
	{
		return new Color(0, 255, 241, 85);
	}

	@Alpha
	@ConfigItem(
		keyName = "friendColor",
		name = "Friend color",
		description = "Shadow color for friends",
		section = appearanceSection,
		position = 9
	)
	default Color friendColor()
	{
		return new Color(0, 200, 83, 90);
	}

	@Alpha
	@ConfigItem(
		keyName = "clanColor",
		name = "Clan color",
		description = "Shadow color for clan members",
		section = appearanceSection,
		position = 10
	)
	default Color clanColor()
	{
		return new Color(33, 150, 243, 90);
	}

	@Alpha
	@ConfigItem(
		keyName = "teamColor",
		name = "Friends chat color",
		description = "Shadow color for friends chat members",
		section = appearanceSection,
		position = 11
	)
	default Color teamColor()
	{
		return new Color(255, 193, 7, 90);
	}

	@Alpha
	@ConfigItem(
		keyName = "partyColor",
		name = "Party color",
		description = "Shadow color for RuneLite party members",
		section = appearanceSection,
		position = 12
	)
	default Color partyColor()
	{
		return new Color(255, 128, 0, 90);
	}

	@Alpha
	@ConfigItem(
		keyName = "otherColor",
		name = "Others color",
		description = "Shadow color for other players",
		section = appearanceSection,
		position = 13
	)
	default Color otherColor()
	{
		return new Color(244, 67, 54, 90);
	}

	@Alpha
	@ConfigItem(
		keyName = "otherPvpColor",
		name = "Others (PVP) color",
		description = "Shadow color for other players in PVP zones",
		section = appearanceSection,
		position = 14
	)
	default Color otherPvpColor()
	{
		return new Color(244, 67, 54, 90);
	}

	@Range(min = 20, max = 200)
	@ConfigItem(
		keyName = "circleScale",
		name = "Circle size (%)",
		description = "Diameter of the circle as a percentage of one tile",
		section = appearanceSection,
		position = 15
	)
	default int circleScale()
	{
		return 85;
	}

	@ConfigItem(
		keyName = "discModel",
		name = "Disc shape",
		description = "Which shadow model to use. Shadow Pool (49398) has a rounder silhouette.",
		section = appearanceSection,
		position = 16
	)
	default DiscModel discModel()
	{
		return DiscModel.SHADOW_POOL;
	}

	@Range(min = 0, max = 32)
	@ConfigItem(
		keyName = "groundOffset",
		name = "Ground offset",
		description = "How many local units to float the disc above the terrain surface (0-32).",
		section = appearanceSection,
		position = 17
	)
	default int groundOffset()
	{
		return 12;
	}

	@ConfigItem(
		keyName = "outline",
		name = "Draw outline",
		description = "Draw a colored ring around the disc.",
		section = appearanceSection,
		position = 18
	)
	default boolean outline()
	{
		return true;
	}

	@Range(min = 1, max = 10)
	@ConfigItem(
		keyName = "outlineThickness",
		name = "Outline thickness",
		description = "Width of the outline ring (1 = thin, 10 = thick).",
		section = appearanceSection,
		position = 19
	)
	default int outlineThickness()
	{
		return 3;
	}

	@Alpha
	@ConfigItem(
		keyName = "selfOutlineColor",
		name = "Own outline color",
		description = "Outline color for your own character (3D mode)",
		section = appearanceSection,
		position = 20
	)
	default Color selfOutlineColor()
	{
		return new Color(0, 255, 241, 99);
	}

	@Alpha
	@ConfigItem(
		keyName = "friendOutlineColor",
		name = "Friend outline color",
		description = "Outline color for friends (3D mode)",
		section = appearanceSection,
		position = 21
	)
	default Color friendOutlineColor()
	{
		return new Color(0, 213, 88, 140);
	}

	@Alpha
	@ConfigItem(
		keyName = "clanOutlineColor",
		name = "Clan outline color",
		description = "Outline color for clan members (3D mode)",
		section = appearanceSection,
		position = 22
	)
	default Color clanOutlineColor()
	{
		return new Color(0, 142, 255, 140);
	}

	@Alpha
	@ConfigItem(
		keyName = "teamOutlineColor",
		name = "Friends chat outline color",
		description = "Outline color for friends chat members (3D mode)",
		section = appearanceSection,
		position = 23
	)
	default Color teamOutlineColor()
	{
		return new Color(255, 191, 0, 140);
	}

	@Alpha
	@ConfigItem(
		keyName = "partyOutlineColor",
		name = "Party outline color",
		description = "Outline color for RuneLite party members (3D mode)",
		section = appearanceSection,
		position = 24
	)
	default Color partyOutlineColor()
	{
		return new Color(255, 128, 0, 140);
	}

	@Alpha
	@ConfigItem(
		keyName = "otherOutlineColor",
		name = "Others outline color",
		description = "Outline color for other players (3D mode)",
		section = appearanceSection,
		position = 25
	)
	default Color otherOutlineColor()
	{
		return new Color(255, 23, 5, 140);
	}

	// ---- 2D ring ----

	@ConfigItem(
		keyName = "enable2d",
		name = "Enable 2D ring",
		description = "Draw a flat 2D circle on screen under players",
		section = twoDSection,
		position = 0
	)
	default boolean enable2d()
	{
		return false;
	}

	@ConfigItem(
		keyName = "drawSelf2d",
		name = "Own player",
		description = "Draw 2D ring under your own character",
		section = twoDSection,
		position = 1
	)
	default boolean drawSelf2d()
	{
		return true;
	}
	@ConfigItem(
		keyName = "trueTile",
		name = "True tile (own player)",
		description = "Snap your own circle to the server-confirmed tile instead of the interpolated position.",
		section = twoDSection,
		position = 2
	)
	default boolean trueTile()
	{
		return false;
	}

	@ConfigItem(
		keyName = "drawFriends2d",
		name = "Friends",
		description = "Draw 2D ring under friends",
		section = twoDSection,
		position = 3
	)
	default boolean drawFriends2d()
	{
		return true;
	}

	@ConfigItem(
		keyName = "drawClan2d",
		name = "Clan members",
		description = "Draw 2D ring under clan chat members",
		section = twoDSection,
		position = 4
	)
	default boolean drawClan2d()
	{
		return true;
	}

	@ConfigItem(
		keyName = "drawTeam2d",
		name = "Friends chat members",
		description = "Draw 2D ring under members of your friends chat",
		section = twoDSection,
		position = 5
	)
	default boolean drawTeam2d()
	{
		return true;
	}

	@ConfigItem(
		keyName = "drawParty2d",
		name = "Party members",
		description = "Draw 2D ring under RuneLite party members",
		section = twoDSection,
		position = 6
	)
	default boolean drawParty2d()
	{
		return true;
	}

	@ConfigItem(
		keyName = "drawOthers2d",
		name = "All other players",
		description = "Draw 2D ring under all other players",
		section = twoDSection,
		position = 7
	)
	default boolean drawOthers2d()
	{
		return false;
	}

	@ConfigItem(
		keyName = "drawOthersPvp2d",
		name = "Other players (PVP only)",
		description = "Draw 2D ring under non-categorised players only when in wilderness or a PVP world",
		section = twoDSection,
		position = 8
	)
	default boolean drawOthersPvp2d()
	{
		return false;
	}

	@Alpha
	@ConfigItem(
		keyName = "selfColor2d",
		name = "Own color",
		description = "Circle color for your own character (2D mode)",
		section = twoDSection,
		position = 9
	)
	default Color selfColor2d()
	{
		return new Color(0, 255, 241, 85);
	}

	@Alpha
	@ConfigItem(
		keyName = "friendColor2d",
		name = "Friend color",
		description = "Circle color for friends (2D mode)",
		section = twoDSection,
		position = 10
	)
	default Color friendColor2d()
	{
		return new Color(0, 200, 83, 90);
	}

	@Alpha
	@ConfigItem(
		keyName = "clanColor2d",
		name = "Clan color",
		description = "Circle color for clan members (2D mode)",
		section = twoDSection,
		position = 11
	)
	default Color clanColor2d()
	{
		return new Color(33, 150, 243, 90);
	}

	@Alpha
	@ConfigItem(
		keyName = "teamColor2d",
		name = "Friends chat color",
		description = "Circle color for friends chat members (2D mode)",
		section = twoDSection,
		position = 12
	)
	default Color teamColor2d()
	{
		return new Color(255, 193, 7, 90);
	}

	@Alpha
	@ConfigItem(
		keyName = "partyColor2d",
		name = "Party color",
		description = "Circle color for RuneLite party members (2D mode)",
		section = twoDSection,
		position = 13
	)
	default Color partyColor2d()
	{
		return new Color(255, 128, 0, 90);
	}

	@Alpha
	@ConfigItem(
		keyName = "otherColor2d",
		name = "Others color",
		description = "Circle color for other players (2D mode)",
		section = twoDSection,
		position = 14
	)
	default Color otherColor2d()
	{
		return new Color(244, 67, 54, 90);
	}

	@Alpha
	@ConfigItem(
		keyName = "otherPvpColor2d",
		name = "Others (PVP) color",
		description = "Circle color for other players in PVP zones (2D mode)",
		section = twoDSection,
		position = 15
	)
	default Color otherPvpColor2d()
	{
		return new Color(244, 67, 54, 90);
	}

	@ConfigItem(
		keyName = "outline2d",
		name = "Draw outline",
		description = "Draw a colored ring around the circle (2D mode).",
		section = twoDSection,
		position = 16
	)
	default boolean outline2d()
	{
		return true;
	}

	@Range(min = 1, max = 10)
	@ConfigItem(
		keyName = "outlineThickness2d",
		name = "Outline thickness",
		description = "Width of the outline ring (1 = thin, 10 = thick) (2D mode).",
		section = twoDSection,
		position = 17
	)
	default int outlineThickness2d()
	{
		return 3;
	}

	@ConfigItem(
		keyName = "dottedOutline2d",
		name = "Dashed outline",
		description = "Draw the outline as evenly-spaced short line segments instead of a solid line.",
		section = twoDSection,
		position = 18
	)
	default boolean dottedOutline2d()
	{
		return false;
	}

	@Range(min = 1, max = 5)
	@ConfigItem(
		keyName = "dotDensity2d",
		name = "Dash density",
		description = "Number of segments around the circle (1 = few, 5 = many). Automatically scales with camera zoom. Only used when Dashed outline is on.",
		section = twoDSection,
		position = 19
	)
	default int dotDensity2d()
	{
		return 3;
	}

	@Alpha
	@ConfigItem(
		keyName = "selfOutlineColor2d",
		name = "Own outline color",
		description = "Outline color for your own character (2D mode)",
		section = twoDSection,
		position = 20
	)
	default Color selfOutlineColor2d()
	{
		return new Color(0, 255, 241, 99);
	}

	@Alpha
	@ConfigItem(
		keyName = "friendOutlineColor2d",
		name = "Friend outline color",
		description = "Outline color for friends (2D mode)",
		section = twoDSection,
		position = 21
	)
	default Color friendOutlineColor2d()
	{
		return new Color(0, 213, 88, 140);
	}

	@Alpha
	@ConfigItem(
		keyName = "clanOutlineColor2d",
		name = "Clan outline color",
		description = "Outline color for clan members (2D mode)",
		section = twoDSection,
		position = 22
	)
	default Color clanOutlineColor2d()
	{
		return new Color(0, 142, 255, 140);
	}

	@Alpha
	@ConfigItem(
		keyName = "teamOutlineColor2d",
		name = "Friends chat outline color",
		description = "Outline color for friends chat members (2D mode)",
		section = twoDSection,
		position = 23
	)
	default Color teamOutlineColor2d()
	{
		return new Color(255, 191, 0, 140);
	}

	@Alpha
	@ConfigItem(
		keyName = "partyOutlineColor2d",
		name = "Party outline color",
		description = "Outline color for RuneLite party members (2D mode)",
		section = twoDSection,
		position = 24
	)
	default Color partyOutlineColor2d()
	{
		return new Color(255, 128, 0, 140);
	}

	@Alpha
	@ConfigItem(
		keyName = "otherOutlineColor2d",
		name = "Others outline color",
		description = "Outline color for other players (2D mode)",
		section = twoDSection,
		position = 25
	)
	default Color otherOutlineColor2d()
	{
		return new Color(255, 23, 5, 140);
	}

}