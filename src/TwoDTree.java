/*
DELIS DIMITRIOS  p3210043
DELI ELENI       p3200037
*/

import java.util.*;
import java.io.*;

public class TwoDTree {
	
	private class TreeNode {
		Point item; 		// an object of the class Point
		TreeNode l;			// pointer to left subtree
		TreeNode r;			// pointer to right subtree
		Rectangle rect;		// the rectangle that each point belongs to
		
		TreeNode(Point item, Rectangle rect){
			this.item = item;
			l = null;
            r = null;
			this.rect = rect;
		}
		
		public Point getItem() {				//return the point that belongs to the node
			return this.item;
		}
		
		public void setItem(Point item) {		//set the point in the node
			this.item = item;
		}
		
		public TreeNode getRight() {			//return the right child of the node
			return r;
		}
		
		public void setRight(TreeNode right) {	//set the right child of the node
			r = right;
		}
		
		public TreeNode getLeft() {				//return the left child of the node
			return l;
		}
		
		public void setLeft(TreeNode left) {	//set the left child of the node
			l = left;
		}
		
		public Rectangle getRectangle() {		//return the rectangle that the point of the node belongs to
			return this.rect;
		}
	}
	
	private TreeNode head;		//root of the tree
	private int cnt;			//counter used for method size()
	private TreeNode current;	
	private int level;			//used in order to know the level of the tree that we are (methods insert(),search())
	private boolean flag1;
	private int distance;		//distance between two points (method nearestNeighbor())
	private Point minPoint;		//point of the tree with minimum distance (method nearestNeighbor())
	private QueueImpl<Point> q;	//queue that contains the points of the tree that belong to a rectangle (method rangeSearch())
	
	public TwoDTree() {			// construct an empty tree
		head = null;
		cnt = 0;
	}
	
	public boolean isEmpty() { 	// is the tree empty?
		return (head == null);
	}
	
	public int size() { 		// number of points in the tree
		return cnt;
	}
	
	public void insert(Point p) {   // inserts the point p to the tree
		if (isEmpty()) {		
			head = new TreeNode(p, new Rectangle(0, 0, 100, 100));	//this is the root (head) of the tree
			cnt++;
		} else {
			if (!search(p)) {
				current = head;
				level = 0;			//first we are on the level 0 (root)
				flag1 = false;		//insertion not done
				while (!flag1) {	//if the insertion is not done yet
					if ((level % 2) == 0) {				// check the coordinate x
						if (p.x() < current.getItem().x()) {	
							if (current.getLeft() == null) {
								Rectangle rec = new Rectangle(current.getRectangle().xmin(), current.getRectangle().ymin(), current.getItem().x() - 1, current.getRectangle().ymax());	//create the rectangle that this point belongs to
								TreeNode newNode = new TreeNode(p, rec);	//create a node with the new point
								current.setLeft(newNode);					//insert this node to the left subtree
								cnt++;
								flag1 = true;			//insertion done!
							} else {					//go to the left subtree
								current = current.getLeft();
								level++;
							}
						} else {
							if (current.getRight() == null) {
								Rectangle rec = new Rectangle(current.getItem().x(), current.getRectangle().ymin(), current.getRectangle().xmax(), current.getRectangle().ymax());		//create the rectangle that this point belongs to
								TreeNode newNode = new TreeNode(p, rec);	//create a node with the new point
								current.setRight(newNode);					//insert this node to the right subtree
								cnt++;
								flag1 = true;			//insertion done!
							} else {					//go to the right subtree
								current = current.getRight();
								level++;
							}
						}
					} else if ((level % 2) == 1) {		// check the coordinate y
						if (p.y() < current.getItem().y()) {
							if (current.getLeft() == null) {
								Rectangle rec = new Rectangle(current.getRectangle().xmin(), current.getRectangle().ymin(), current.getRectangle().xmax(), current.getItem().y() - 1);	//create the rectangle that this point belongs to
								TreeNode newNode = new TreeNode(p, rec);	//create a node with the new point
								current.setLeft(newNode);					//insert this node to the left subtree
								cnt++;
								flag1 = true;			//insertion done!
							} else {					//go to the left subtree
								current = current.getLeft();
								level++;
							}
						} else {
							if (current.getRight() == null) {
								Rectangle rec = new Rectangle(current.getRectangle().xmin(), current.getItem().y(), current.getRectangle().xmax(), current.getRectangle().ymax());		//create the rectangle that this point belongs to
								TreeNode newNode = new TreeNode(p, rec);	//create a node with the new point
								current.setRight(newNode);					//insert this node to the right subtree
								cnt++;
								flag1 = true;			//insertion done!
							} else {					//go to the right subtree
								current = current.getRight();
								level++;
							}
						}
					}
				}//while
				
			} else {
				System.out.println("The tree contains already this point");
			}
		}
	}
	
	public boolean search(Point p) { 				// does the tree contain p?
		current = head;
		level = 0;			//first we are on the level 0 (root)
		flag1 = false;		//not found yet
		while (current != null) {		//if we have not searched until the last level of the tree
			if (current.getItem().x() == p.x() && current.getItem().y() == p.y()) {		//if we found the point
				flag1 = true;		//point found
				current = null;		//search done!
			} else {
				if ((level % 2) == 0) {				// check the coordinate x
					if (p.x() < current.getItem().x()) {	//go to the left subtree
						current = current.getLeft();
						level++;				
					} else {	   //go to the right subtree
						current = current.getRight();
						level++;
					}
				} else if ((level % 2) == 1) {		// check the coordinate y
					if (p.y() < current.getItem().y()) {	//go to the left subtree
						current = current.getLeft();
						level++;
					} else {	  //go to the right subtree
						current = current.getRight();
						level++;
					}
				}
			}
		}//while
		return flag1;
	}
	
	public Point nearestNeighbor(Point p) { 		// point in the tree that is closest to p (null if tree is empty)	
		if (isEmpty()) {
			return null;
		} else {
			distance = head.getItem().squareDistanceTo(p);
			minPoint = head.getItem();
			
			return nearestNeighborR(head, p);
		}		
	}
	
	public Point nearestNeighborR(TreeNode current, Point p) { 	
	
		if (current.getItem().squareDistanceTo(p) < distance) {		//if the current point is closest to p than the minPoint 
			distance = current.getItem().squareDistanceTo(p);		//change the minimum distance to the distance of current from p
			minPoint = current.getItem();							//change the minPoint to current
		}
		
		if (current.getLeft() != null) {
			int distance1 = current.getLeft().getRectangle().squareDistanceTo(p);	//distance of left child's rectangle from p
			if (distance > distance1){
				nearestNeighborR(current.getLeft(), p);
			}
		}
			
		if (current.getRight() != null) {
			int distance2 = current.getRight().getRectangle().squareDistanceTo(p);	//distance of right child's rectangle from p
			if (distance > distance2) {
				nearestNeighborR(current.getRight(), p);
			}
		}
			
		return minPoint;
	}
	
	public QueueImpl<Point> rangeSearch(Rectangle rect) { 	// Returns a list with the Points that are contained in the rectangle
		q = new QueueImpl<>();		//create an empty queue
		
		if (isEmpty())  {			//if the tree is empty
			return q;
		} else {
			return rangeSearchR(head, rect);
		}
	}
	
	public QueueImpl<Point> rangeSearchR(TreeNode current, Rectangle rect) { 	
		
		if (rect.contains(current.getItem())) {		//if the rectangle contains the current point then:
			q.put(current.getItem());				//put it in the queue
		}
			
		if (current.getLeft() != null) {
			if (current.getLeft().getRectangle().intersects(rect)){		//left child's rectangle intersects with rectngle
				rangeSearchR(current.getLeft(), rect);
			}
		}
			
		if (current.getRight() != null) {
			if (current.getRight().getRectangle().intersects(rect)) {	//right child's rectangle intersects with rectngle
				rangeSearchR(current.getRight(), rect);
			}
		}
		
		return q;
	}
	
	public static void main(String[] args) {
		String filename = args[0];			//get the name of the file from the user
		BufferedReader reader = null;
		String line;
		Point k;
		Point m;
		int N;
		int xCoor;
		int yCoor;
		int xminCoor;
		int xmaxCoor;
		int yminCoor;
		int ymaxCoor;
		int ans;
		
		TwoDTree tree = new TwoDTree();		//create an empty tree
		
		try {
			reader = new BufferedReader(new FileReader(new File(filename)));	//read the txt file
            line = reader.readLine();		//read the next line
			
			N = Integer.parseInt(line.trim());	//number of points from txt
			
			for (int i = 1 ; i <= N ; i++) {
				line = reader.readLine();		//read the next line
				
				if (line == null) {
					throw new NoSuchElementException("The points are less than " + N);
				}
				
				xCoor = Integer.parseInt(line.split(" ")[0].trim());   
				yCoor = Integer.parseInt(line.split(" ")[1].trim());
				if ((xCoor < 0) || (xCoor > 100) || (yCoor < 0) || (yCoor > 100)) {				//Invalid coordinates of point
					throw new NoSuchElementException("Invalid coordinates of point");
				}
				
				k = new Point(xCoor, yCoor);
				tree.insert(k);
			}
			
			line = reader.readLine();		//read the next line
			if (line != null) {
				throw new NoSuchElementException("The points are more than " + N);
			}
			
			while (true) {
				System.out.print("\n");		
				System.out.println("1. Compute the size of the tree");
				System.out.println("2. Insert a new point");
				System.out.println("3. Search if a given point exists in the tree");
				System.out.println("4. Provide a query rectangle");
				System.out.println("5. Provide a query point");
				System.out.println("6. Exit");
				System.out.print(">>> ");		
				
				Scanner in = new Scanner(System.in); 
				ans = Integer.parseInt(in.nextLine());
				
				while ((ans < 1) || (ans > 6)) {	//this choice does not belong to the menu
					System.out.print("Please choose again >>> ");
					ans = Integer.parseInt(in.nextLine());
				}
				
				if (ans == 1) {		//print the size of the tree
					System.out.println("The size of the tree is " + tree.size());
					
				} else if (ans == 2) {		//insert the point to the tree
					System.out.println("Give the coordinate x of the point");
					xCoor = Integer.parseInt(in.nextLine());
					
					System.out.println("Give the coordinate y of the point");
					yCoor = Integer.parseInt(in.nextLine());
					
					while ((xCoor < 0) || (xCoor > 100) || (yCoor < 0) || (yCoor > 100)) {				//Invalid coordinates of point
						System.out.println("Give the coordinate x of the point");
						xCoor = Integer.parseInt(in.nextLine());
					
						System.out.println("Give the coordinate y of the point");
						yCoor = Integer.parseInt(in.nextLine());
					}				
					k = new Point(xCoor, yCoor);
					tree.insert(k);
					
				} else if (ans == 3) {		//search this point in the tree
					System.out.println("Give the coordinate x of the point");
					xCoor = Integer.parseInt(in.nextLine());
					
					System.out.println("Give the coordinate y of the point");
					yCoor = Integer.parseInt(in.nextLine());
					
					while ((xCoor < 0) || (xCoor > 100) || (yCoor < 0) || (yCoor > 100)) {				//Invalid coordinates of point
						System.out.println("Give the coordinate x of the point");
						xCoor = Integer.parseInt(in.nextLine());
					
						System.out.println("Give the coordinate y of the point");
						yCoor = Integer.parseInt(in.nextLine());
					}
					k = new Point(xCoor, yCoor);
					
					if (tree.search(k)) {
						System.out.println("The point " + k.toString() + " exists in the tree");
					} else {
						System.out.println("The point " + k.toString() + " does not exist in the tree");
					}
					
				} else if (ans == 4) {		//print the points of the tree that belong to this rectangle
					System.out.println("Give the coordinates xmin and xmax of the rectangle");
					line = in.nextLine();
					xminCoor = Integer.parseInt(line.split(" ")[0]);
					xmaxCoor = Integer.parseInt(line.split(" ")[1]);
					
					System.out.println("Give the coordinates ymin and ymax of the rectangle");
					line = in.nextLine();
					yminCoor = Integer.parseInt(line.split(" ")[0]);
					ymaxCoor = Integer.parseInt(line.split(" ")[1]);
					
					while ((xminCoor < 0) || (xminCoor > 100) || (xmaxCoor < 0) || (xmaxCoor > 100) || (yminCoor < 0) || (yminCoor > 100) || (ymaxCoor < 0) || (ymaxCoor > 100)) {				//Invalid coordinates of point
						System.out.println("Give the coordinates xmin and xmax of the rectangle");
						line = in.nextLine();
						xminCoor = Integer.parseInt(line.split(" ")[0]);
						xmaxCoor = Integer.parseInt(line.split(" ")[1]);
					
						System.out.println("Give the coordinates ymin and ymax of the rectangle");
						line = in.nextLine();
						yminCoor = Integer.parseInt(line.split(" ")[0]);
						ymaxCoor = Integer.parseInt(line.split(" ")[1]);
					}
					
					Rectangle rec = new Rectangle(xminCoor, yminCoor, xmaxCoor, ymaxCoor);					
					tree.rangeSearch(rec).printQueue();
					
				} else if (ans == 5) {		//find the closest point of the tree from the point that the user gave
					System.out.println("Give the coordinate x of the point");
					xCoor = Integer.parseInt(in.nextLine());
					
					System.out.println("Give the coordinate y of the point");
					yCoor = Integer.parseInt(in.nextLine());
					
					while ((xCoor < 0) || (xCoor > 100) || (yCoor < 0) || (yCoor > 100)) {				//Invalid coordinates of point
						System.out.println("Give the coordinate x of the point");
						xCoor = Integer.parseInt(in.nextLine());
					
						System.out.println("Give the coordinate y of the point");
						yCoor = Integer.parseInt(in.nextLine());
					}
					k = new Point(xCoor, yCoor);
					m = tree.nearestNeighbor(k);
					
					if (m == null) {
						System.out.println("The tree is empty"); 
					} else {
						System.out.println("The nearest neighbor of the point " + k.toString() + " is the point " + m.toString() + " with distance " + k.distanceTo(m));
					}
					
				} else if (ans == 6) {		//exit
					break;
				}
			}//while
			 
		} catch (IOException e) {
			System.err.println("Error reading file");
		}
		
	}
}
