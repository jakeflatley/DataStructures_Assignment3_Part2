package edu.monmouth.hw3;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;

import edu.monmouth.owner.*;
import edu.monmouth.vehicle.*;

public class HW3 
{
	public static void main(String[] args)
	{
		if(args.length != HW3Constants.ARGS) 
		{
			System.err.println("Give the names of a properties file and a data file");
			System.exit(HW3Constants.BADARGS);
		}

		Properties props = loadProperties(args[HW3Constants.PROPERTIESINDEX]);

		String redirectFile = getProperty(props, HW3Constants.REDIRECTPROPERTY);
		redirect(redirectFile);

		System.out.println("--- Property list ---");
		props.list(System.out);

		String keyValueDelimiter = getProperty(props, HW3Constants.KEYVALUEPROPERTY);
		String fieldDelimiter = getProperty(props, HW3Constants.FIELDPROPERTY);

		checkVehicles();

		Map<Owner, Vehicle> ownerMap = new HashMap<Owner, Vehicle>();
		readData(args[HW3Constants.DATAINDEX], keyValueDelimiter, fieldDelimiter, ownerMap);

		testMap(ownerMap);
		
		//part 2
		System.out.println("\nAssignment 3 - Part 2");
		testStack(ownerMap);
	}
	private static Properties loadProperties(String fileName)
	{
		Properties props = new Properties();
		try 
		{
			FileInputStream in = new FileInputStream(fileName);
			props.load(in);
			in.close();
		} 
		catch(IOException ioe) 
		{
			System.err.println("Cannot read properties file " + fileName + " " + ioe.getMessage());
			System.exit(HW3Constants.BADPROPERTIES);
		}
		return props;
	}
	private static String getProperty(Properties props, String name)
	{
		String value = props.getProperty(name);
		if(value == null || value.length() == 0) 
		{
			System.err.println("Property " + name + " was not found or is empty");
			System.exit(HW3Constants.MISSINGPROPERTY);
		}
		return value;
	}
	private static void redirect(String fileName)
	{
		try 
		{
			PrintStream redirectStream = new PrintStream(fileName);
			System.setOut(redirectStream);
			System.setErr(redirectStream);
		} 
		catch(FileNotFoundException fnfe) 
		{
			System.err.println("Cannot redirect stderr and stdout " + fnfe.getMessage());
			fnfe.printStackTrace();
			System.exit(HW3Constants.BADREDIRECT);
		}
	}
	private static void checkVehicles()
	{
		System.out.println("\n--- equals() and hashCode() consistency ---");
		try 
		{
			Vehicle boat1 = new Boat(PowerTypes.GASOLINE, 12);
			Vehicle boat2 = new Boat(PowerTypes.GASOLINE, 12);
			Vehicle boat3 = new Boat(PowerTypes.FUELOIL, 900);

			Vehicle car1 = new Car(PowerTypes.GASOLINE, 10);
			Vehicle car2 = new Car(PowerTypes.GASOLINE, 10);
			Vehicle car3 = new Car(PowerTypes.DEISEL, 4);

			Vehicle plane1 = new Plane(PowerTypes.DEISEL, 270);
			Vehicle plane2 = new Plane(PowerTypes.DEISEL, 270);
			Vehicle plane3 = new Plane(PowerTypes.DEISEL, 2);

			checkEquivalent("Boat", boat1, boat2);
			checkInequivalent("Boat", boat1, boat3);
			checkEquivalent("Car", car1, car2);
			checkInequivalent("Car", car1, car3);
			checkEquivalent("Plane", plane1, plane2);
			checkInequivalent("Plane", plane1, plane3);
		} 
		catch(BoatException be) 
		{
			System.err.println(be.getMessage());
			be.printStackTrace();
		} 
		catch(CarException ce) 
		{
			System.err.println(ce.getMessage());
			ce.printStackTrace();
		} 
		catch(IllegalArgumentException iae) 
		{
			System.err.println(iae.getMessage());
			iae.printStackTrace();
		}
	}
	private static void checkEquivalent(String type, Vehicle first, Vehicle second)
	{
		boolean sameEquals = first.equals(second);
		boolean sameHash = first.hashCode() == second.hashCode();
		System.out.println(type + " equivalent:   equals=" + sameEquals + " hashCodes=" 
				+ first.hashCode() + " and " + second.hashCode() + " -> " + (sameEquals && sameHash ? "PASS" : "FAIL"));
	}
	private static void checkInequivalent(String type, Vehicle first, Vehicle second)
	{
		boolean sameEquals = first.equals(second);
		boolean sameHash = first.hashCode() == second.hashCode();
		System.out.println(type + " inequivalent: equals=" + sameEquals + " hashCodes=" 
				+ first.hashCode() + " and " + second.hashCode() + " -> " + (!sameEquals && !sameHash ? "PASS" : "FAIL"));
	}
	private static void readData(String fileName, String keyValueDelimiter, String fieldDelimiter, Map<Owner, Vehicle> ownerMap)
	{
		try 
		{
			BufferedReader reader = new BufferedReader(new FileReader(fileName));
			String line = reader.readLine();
			while(line != null) 
			{
				try 
				{
					addEntry(line, keyValueDelimiter, fieldDelimiter, ownerMap);
				} 
				catch(OwnerException oe) 
				{
					System.err.println(oe.getMessage() + ", line discarded: " + line);
				} 
				catch(BoatException be) 
				{
					System.err.println(be.getMessage() + ", line discarded: " + line);
				} 
				catch(CarException ce) 
				{
					System.err.println(ce.getMessage() + ", line discarded: " + line);
				} 
				catch(IllegalArgumentException iae) 
				{
					System.err.println(iae.getMessage() + ", line discarded: " + line);
				}
				line = reader.readLine();
			}
			reader.close();
		} 
		catch(IOException ioe) 
		{
			System.err.println("Cannot read " + fileName + " " + ioe.getMessage());
			System.exit(HW3Constants.BADDATAFILE);
		}
	}
	private static void addEntry(String line, String keyValueDelimiter, String fieldDelimiter, Map<Owner, Vehicle> ownerMap) 
			throws OwnerException, BoatException, CarException
	{
		String[] parts = line.split(keyValueDelimiter, -1);
		if(parts.length != HW3Constants.PARTS) 
		{
			throw new IllegalArgumentException("Wrong number of parts (" + parts.length + ")");
		}

		String[] ownerFields = parts[HW3Constants.OWNERPART].split(fieldDelimiter, -1);
		String[] vehicleFields = parts[HW3Constants.VEHICLEPART].split(fieldDelimiter, -1);
		if(ownerFields.length != HW3Constants.OWNERFIELDS) 
		{
			throw new IllegalArgumentException("Wrong number of Owner fields (" + ownerFields.length + ")");
		}
		if(vehicleFields.length != HW3Constants.VEHICLEFIELDS) 
		{
			throw new IllegalArgumentException("Wrong number of Vehicle fields (" + vehicleFields.length + ")");
		}

		int year = Integer.parseInt(ownerFields[HW3Constants.YEARFIELD].trim());
		Owner owner = new Owner(ownerFields[HW3Constants.NAMEFIELD], year);
		Vehicle vehicle = makeVehicle(vehicleFields);

		Vehicle previous = ownerMap.put(owner, vehicle);
		if(previous != null) 
		{
			System.err.println("Duplicate owner, vehicle replaced: " + owner);
		}
	}
	private static Vehicle makeVehicle(String[] fields) throws BoatException, CarException
	{
		String type = fields[HW3Constants.TYPEFIELD].trim();
		int size = Integer.parseInt(fields[HW3Constants.SIZEFIELD].trim());
		PowerTypes power = PowerTypes.valueOf(fields[HW3Constants.POWERFIELD].trim());

		if(type.equalsIgnoreCase(HW3Constants.BOAT)) 
		{
			return new Boat(power, size);
		} 
		else if(type.equalsIgnoreCase(HW3Constants.CAR)) 
		{
			return new Car(power, size);
		} 
		else if(type.equalsIgnoreCase(HW3Constants.PLANE)) 
		{
			return new Plane(power, size);
		} 
		else 
		{
			throw new IllegalArgumentException("Unknown vehicle type " + type);
		}
	}
	private static void testMap(Map<Owner, Vehicle> ownerMap)
	{
		System.out.println("\n--- HashMap ---");

		System.out.println("1) Number of key-value mappings: " + ownerMap.size());

		System.out.println("\n2) Each key and value:");
		printMap(ownerMap);

		Owner knownOwner = null, unknownOwner = null;
		try 
		{
			knownOwner = new Owner(HW3Constants.KNOWNNAME, HW3Constants.KNOWNYEAR);
			unknownOwner = new Owner(HW3Constants.UNKNOWNNAME, HW3Constants.UNKNOWNYEAR);
		} 
		catch(OwnerException oe) 
		{
			System.out.println(oe.getMessage());
			oe.printStackTrace();
		}

		System.out.println("\n3) containsKey(" + knownOwner + "): " + ownerMap.containsKey(knownOwner));
		System.out.println("   remove(" + knownOwner + "): " + ownerMap.remove(knownOwner));
		System.out.println("   Each key and value after the remove:");
		printMap(ownerMap);

		System.out.println("\n4) containsKey(" + unknownOwner + "): " + ownerMap.containsKey(unknownOwner));
		System.out.println("   remove(" + unknownOwner + "): " + ownerMap.remove(unknownOwner));
	}
	private static void printMap(Map<Owner, Vehicle> ownerMap)
	{
		Iterator<Map.Entry<Owner, Vehicle>> iterator = ownerMap.entrySet().iterator();
		while(iterator.hasNext()) 
		{
			Map.Entry<Owner, Vehicle> entry = iterator.next();
			System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
		}
		System.out.println();
	}
	private static void testStack(Map<Owner, Vehicle> ownerMap)
	{
		Deque<Owner> stack = new ArrayDeque<Owner>();

		System.out.println("\nPushing each key onto the stack:");
		Iterator<Map.Entry<Owner, Vehicle>> iterator = ownerMap.entrySet().iterator();
		while(iterator.hasNext()) 
		{
			Map.Entry<Owner, Vehicle> entry = iterator.next();
			stack.push(entry.getKey());
			System.out.println("  Pushed " + entry.getKey() + " -> " + entry.getValue());
		}

		System.out.println("\nPopping each element off the stack:");
		try 
		{
			while(true) 
			{
				Owner popped = stack.pop();
				System.out.println("  Popped " + popped);
			}
		} 
		catch(NoSuchElementException nsee) 
		{
			System.out.println("  Stack is empty, all elements have been popped");
		}
	}
}