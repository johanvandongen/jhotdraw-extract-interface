/*
 * @(#)IPolygonFigure.java
 *
 * Project:		JHotdraw - a GUI framework for technical drawings
 *				http://www.jhotdraw.org
 *				http://jhotdraw.sourceforge.net
 * License:		Lesser GNU Public License (LGPL)
 *				http://www.opensource.org/licenses/lgpl-license.html
 */

package org.jhotdraw.contrib;

import org.jhotdraw.framework.Connector;
import org.jhotdraw.framework.Figure;
import org.jhotdraw.framework.HandleEnumeration;
import org.jhotdraw.util.StorableInput;
import org.jhotdraw.util.StorableOutput;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Polygon;
import java.awt.Rectangle;
import java.util.Iterator;
import java.io.IOException;

/**
 * Interface extracted from PolygonFigure.
 */
public interface IPolygonFigure extends Figure {

	public Rectangle displayBox();

	public boolean isEmpty();

	public HandleEnumeration handles();

	public void basicDisplayBox(Point origin, Point corner);

	/**
	 * @return a copy of the internal polygon
	 **/
	public Polygon getPolygon();

	public void setInternalPolygon(Polygon newPolygon);

	public Polygon getInternalPolygon();

	public Point center();

	public Iterator points();

	public int pointCount();

	public void basicMoveBy(int dx, int dy);

	public void drawBackground(Graphics g);

	public void drawFrame(Graphics g);

	public boolean containsPoint(int x, int y);

	public Connector connectorAt(int x, int y);

	/**
	 * Adds a node to the list of points.
	 */
	public void addPoint(int x, int y);

	/**
	 * Changes the position of a node.
	 */
	public void setPointAt(Point p, int i);

	/**
	 * Insert a node at the given point.
	 */
	public void insertPointAt(Point p, int i);

	public void removePointAt(int i);

	/**
	 * Scale and rotate relative to anchor
	 **/
	public void scaleRotate(Point anchor, Polygon originalPolygon, Point p);

	/**
	 * Remove points that are nearly colinear with others
	 **/
	public void smoothPoints();

	/**
	 * Splits the segment at the given point if a segment was hit.
	 * @return the index of the segment or -1 if no segment was hit.
	 */
	public int splitSegment(int x, int y);

	public Point pointAt(int i);

	/**
	 * Return the point on the polygon that is furthest from the center
	 **/
	public Point outermostPoint();

	/**
	 * Gets the segment that is hit by the given point.
	 * @return the index of the segment or -1 if no segment was hit.
	 */
	public int findSegment(int x, int y);

	public Point chop(Point p);

	public void write(StorableOutput dw);

	public void read(StorableInput dr) throws IOException;
}
