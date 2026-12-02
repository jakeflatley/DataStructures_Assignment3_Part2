package edu.monmouth.hw3;

public class HW3Constants
{
	private HW3Constants()
	{
	}

	public static final int ARGS = 2;
	public static final int PROPERTIESINDEX = 0;
	public static final int DATAINDEX = 1;

	public static final int BADARGS = 1;
	public static final int BADPROPERTIES = 2;
	public static final int BADREDIRECT = 3;
	public static final int BADDATAFILE = 4;
	public static final int MISSINGPROPERTY = 5;

	public static final String REDIRECTPROPERTY = "LogFileName";
	public static final String KEYVALUEPROPERTY = "KeyValueDelimiter";
	public static final String FIELDPROPERTY = "DelimiterBetweenOverAndVehicle";

	public static final int PARTS = 2;
	public static final int OWNERPART = 0;
	public static final int VEHICLEPART = 1;

	public static final int OWNERFIELDS = 2;
	public static final int NAMEFIELD = 0;
	public static final int YEARFIELD = 1;

	public static final int VEHICLEFIELDS = 3;
	public static final int TYPEFIELD = 0;
	public static final int POWERFIELD = 1;
	public static final int SIZEFIELD = 2;

	public static final String BOAT = "b";
	public static final String CAR = "c";
	public static final String PLANE = "p";

	public static final String KNOWNNAME = "Alan Turing";
	public static final int KNOWNYEAR = 1912;
	public static final String UNKNOWNNAME = "Nobody Known";
	public static final int UNKNOWNYEAR = 2000;
}