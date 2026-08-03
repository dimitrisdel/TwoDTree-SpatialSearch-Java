/*
DELIS DIMITRIOS  p3210043
DELI ELENI       p3200037
*/

import java.lang.Math;

public class Rectangle {
	int xmin;
	int ymin;
	int xmax;
	int ymax;
	int dx;
	int dy;
	boolean flag;
	
	Rectangle(int xmin, int ymin, int xmax, int ymax) {
		this.xmin = xmin;
		this.ymin = ymin;
		this.xmax = xmax;
		this.ymax = ymax;
	}
	
	public int xmin() {		// minimum x-coordinate of rectangle
		return this.xmin;
	}
	
	public int ymin() {		// minimum y-coordinate of rectangle
		return this.ymin;
	}
	
	public int xmax() {		// maximum x-coordinate of rectangle
		return this.xmax;
	}
	
	public int ymax() {		// maximum y-coordinate of rectangle
		return this.ymax;
	}
		
	public boolean contains(Point p) {		//does p belong to the rectangle?
		flag = false;
		if ((p.x() >= this.xmin) && (p.x() <= this.xmax) && (p.y() >= this.ymin) && (p.y() <= this.ymax)) {
			flag = true;
		} 
		return flag;
	}
	
	public boolean intersects(Rectangle that) {		// do the two rectangles intersect?
		flag = true;
		if ((this.ymin > that.ymax()) || (this.ymax < that.ymin()) || (this.xmin > that.xmax()) || (this.xmax < that.xmin())) {
			flag = false;
		}
		return flag;
	}
	
	public double distanceTo(Point p) {		// Euclidean distance from p to closest point in rectangle
		return Math.sqrt(squareDistanceTo(p));
	}
	
	public int squareDistanceTo(Point p) {	// square of Euclidean distance from p to closest point in rectangle
		if (contains(p)) {					//if the point is inside the rectangle
			return 0;
		} else if ((p.x() < this.xmin) && (p.y() > this.ymax)) {		//if the point is top left of the rectangle
			dx = this.xmin - p.x();
			dy = this.ymax - p.y(); 
		} else if ((p.x() >= this.xmin) && (p.x() <= this.xmax) && (p.y() > this.ymax)) {	//if the point is top centre of the rectangle
			dx = 0;
			dy = this.ymax - p.y();
		} else if ((p.x() > this.xmax) && (p.y() > this.ymax)) {		//if the point is top right of the rectangle
			dx = this.xmax - p.x();
			dy = this.ymax - p.y(); 
		} else if ((p.x() < this.xmin) && (p.y() < this.ymin)) {		//if the point is bottom left of the rectangle
			dx = this.xmin - p.x();
			dy = this.ymin - p.y(); 
		} else if ((p.x() >= this.xmin) && (p.x() <= this.xmax) && (p.y() < this.ymin)) {	//if the point is bottom centre of the rectangle
			dx = 0;
			dy = this.ymin - p.y();
		} else if ((p.x() > this.xmax) && (p.y() < this.ymin)) {			//if the point is bottom right of the rectangle
			dx = this.xmax - p.x();
			dy = this.ymin - p.y(); 
		} else if ((p.x() < this.xmin) && (p.y() >= this.ymin) && (p.y() <= this.ymax)) {	//if the point is centre left of the rectangle
			dx = this.xmin - p.x();
			dy = 0;
		} else if ((p.x() > this.xmax) && (p.y() >= this.ymin) && (p.y() <= this.ymax)) {	//if the point is centre right of the rectangle
			dx = this.xmax - p.x();
			dy = 0;
		}
		
		return dx * dx + dy * dy;
	}
	
	public String toString() {				// string representation: [xmin, xmax] × [ymin, ymax]
		return "[" + xmin() + ", " + xmax() + "] x [" + ymin() + ", " + ymax() + "]";
	}
}
