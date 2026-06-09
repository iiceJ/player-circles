package com.nightmareprayershuffled;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import net.runelite.client.ui.overlay.infobox.InfoBox;

class NightmarePrayerShuffleInfoBox extends InfoBox
{
	private final NightmarePrayerShuffledPlugin plugin;
	private final NightmarePrayerShuffledConfig config;

	NightmarePrayerShuffleInfoBox(NightmarePrayerShuffledPlugin plugin, NightmarePrayerShuffledConfig config)
	{
		super(buildIcon(config.infoBoxColor()), plugin);
		this.plugin = plugin;
		this.config = config;
		setTooltip("Prayers Shuffled!");
	}

	@Override
	public String getText()
	{
		return "";
	}

	@Override
	public Color getTextColor()
	{
		return Color.WHITE;
	}

	@Override
	public boolean render()
	{
		return plugin.prayersShuffled && config.showInfoBox();
	}

	/**
	 * Builds the circular-arrows sync icon at 36×36 px using 4× supersampling
	 * for crisp antialiasing. The background gradient is derived from the
	 * configured base colour so the colour picker in config works correctly.
	 */
	static BufferedImage buildIcon(Color baseColor)
	{
		final int ICON_SIZE = 36;
		final int SS = 4;
		final int size = ICON_SIZE * SS;

		final BufferedImage big = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		final Graphics2D g = big.createGraphics();
		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
		g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

		final float cx = size / 2f;
		final float cy = size / 2f;
		final float circleR = (size / 2f) - (1f * SS);

		// Derive three gradient stops from the configured colour via HSB
		final int alpha = baseColor.getAlpha();
		final float[] hsb = Color.RGBtoHSB(
			baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue(), null);

		final Color highlight = withAlpha(Color.getHSBColor(
			hsb[0],
			Math.max(0f, hsb[1] - 0.15f),
			Math.min(1f, hsb[2] + 0.25f)), alpha);
		final Color base = new Color(
			baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue(), alpha);
		final Color edge = withAlpha(Color.getHSBColor(
			hsb[0],
			Math.min(1f, hsb[1] + 0.05f),
			Math.max(0f, hsb[2] - 0.25f)), alpha);

		// Radial gradient background — off-centre focal point for a subtle 3-D look
		final RadialGradientPaint bg = new RadialGradientPaint(
			new Point2D.Float(cx - circleR * 0.35f, cy - circleR * 0.35f),
			circleR * 2f,
			new float[]{0f, 0.55f, 1f},
			new Color[]{highlight, base, edge});
		g.setPaint(bg);
		g.fill(new Ellipse2D.Float(cx - circleR, cy - circleR, circleR * 2, circleR * 2));

		// Thin dark rim so the icon reads clearly on any background
		final float[] edgeHsb = Color.RGBtoHSB(edge.getRed(), edge.getGreen(), edge.getBlue(), null);
		final Color rim = withAlpha(Color.getHSBColor(
			edgeHsb[0],
			Math.min(1f, edgeHsb[1] + 0.05f),
			Math.max(0f, edgeHsb[2] - 0.20f)), alpha);
		g.setColor(rim);
		g.setStroke(new BasicStroke(0.75f * SS));
		g.draw(new Ellipse2D.Float(
			cx - circleR + 0.4f * SS, cy - circleR + 0.4f * SS,
			(circleR - 0.4f * SS) * 2, (circleR - 0.4f * SS) * 2));

		// Two sync arcs with tangent-aligned arrowheads
		g.setColor(Color.WHITE);
		final float arcR = 9.5f * SS;
		final float strokeW = 4f * SS;
		g.setStroke(new BasicStroke(strokeW, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		drawSyncArc(g, cx, cy, arcR, 165, -110, strokeW); // top arc
		drawSyncArc(g, cx, cy, arcR, 345, -110, strokeW); // bottom arc
		g.dispose();

		// Downsample to final 36×36
		final BufferedImage icon = new BufferedImage(ICON_SIZE, ICON_SIZE, BufferedImage.TYPE_INT_ARGB);
		final Graphics2D g2 = icon.createGraphics();
		g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
		g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2.drawImage(big, 0, 0, ICON_SIZE, ICON_SIZE, null);
		g2.dispose();
		return icon;
	}

	/**
	 * Draws one arc plus an arrowhead whose tip sits exactly on the arc's
	 * end point, pointing along the arc's tangent (direction of travel).
	 * Java2D arc convention: 0° = east, counter-clockwise positive;
	 * negative extent sweeps clockwise on screen.
	 */
	private static void drawSyncArc(Graphics2D g, float cx, float cy, float r,
		double startDeg, double extentDeg, float strokeW)
	{
		g.draw(new Arc2D.Float(cx - r, cy - r, r * 2, r * 2,
			(float) startDeg, (float) extentDeg, Arc2D.OPEN));

		final double endRad = Math.toRadians(startDeg + extentDeg);
		final double ex = cx + r * Math.cos(endRad);
		final double ey = cy - r * Math.sin(endRad); // screen Y is flipped

		// Tangent (direction of travel) and outward normal at the arc end
		final double tx = Math.sin(endRad);
		final double ty = Math.cos(endRad);
		final double nx = Math.cos(endRad);
		final double ny = -Math.sin(endRad);

		final double len = strokeW * 2.6;    // arrowhead length along tangent
		final double half = strokeW * 1.55;  // arrowhead half-width along normal

		final Path2D.Double head = new Path2D.Double();
		head.moveTo(ex + tx * len, ey + ty * len);                // tip
		head.lineTo(ex + nx * half, ey + ny * half);              // outer base corner
		head.lineTo(ex - nx * half * 0.9, ey - ny * half * 0.9); // inner base corner
		head.closePath();
		g.fill(head);
	}

	/** Returns the given colour with its alpha component replaced. */
	private static Color withAlpha(Color c, int alpha)
	{
		return new Color(c.getRed(), c.getGreen(), c.getBlue(), alpha);
	}
}
