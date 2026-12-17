//NOTE: You may NOT use reflection in this project (nothing from java.lang.reflect)

import org.junit.*;
import static org.junit.Assert.*;
//^ This is something good to learn, btw. 
//It's a "static import" meaning you can
//use any static methods (and variables) 
//from this class as if they were part of 
//the current file instead. This allows
//you to call assertEquals() as if it was
//a method in your test class below.

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Comparator;
import java.util.TreeSet; //this is a SortedSet
import java.util.ArrayList;
import java.util.Collection;

/**
 *  Test suite for the Java PriorityQueue class.
 *  @author YOUR_NAME_HERE
 */
public class MyTestsPQ {
	/**
	 *  This is a template for a SINGLE test.
	 */
	@Test(timeout=2000)
	public void testTemplate() {
		/*
		Important parts of every _Unit_ Test:
		
		- Any setup you need. Example:
			I created an empty tree.
		- A scenario to test. Example:
			I added 1 item.
		- A thing to check. Example:
			I want to make sure the size is correct.
		- A pass/fail event. Example:
			The test passes if the size is 1.
		
		
		Important parts of a _JUnit_ Test:
		
		- Unique method for each test. Use meaningful
		names like testSizeEmpty() for testing the size
		of something when it is empty.
		
		- @Test before the method signature,
		this indicates that this is a test case.
		
		- The (timeout=2000) which prevents an
		infinite loop (by stopping after 2sec).
		
		- Pass/Fail events are triggered by an
		"assertX()" method call. E.g. assertEquals().
		For a full list of assert methods see:
		https://junit.org/junit4/javadoc/latest/org/junit/Assert.html
		
		*/
	}
	
	/**
	 *  Runner for the unit tests.
	 *  
	 *  @param args not used
	 */
	public static void main(String args[]) {
		org.junit.runner.JUnitCore.main("MyTestsPQ");
	}
}