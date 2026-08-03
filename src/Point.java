/*
DELIS DIMITRIOS  p3210043
DELI ELENI       p3200037
*/

import java.lang.Math;

public class Point {
	
	int x;
	int y;
	int dx;
	int dy;
	
	Point(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int x() {			// return the x-coordinate
		return this.x;
	}
	
	public int y() {			// return the y-coordinate
		return this.y;
	}
	
	public double distanceTo(Point z) {			// Euclidean distance between two points
		dx = this.x - z.x();
		dy = this.y - z.y();
		return Math.sqrt(dx * dx + dy * dy);
	}
	
	public int squareDistanceTo(Point z) {		// square of the Euclidean distance between two points
		dx = this.x - z.x();
		dy = this.y - z.y();
		return dx * dx + dy * dy;
	}
	
	public String toString() {					// string representation: (x, y)
		return "(" + x() + ", " + y() + ")";
	}
}
