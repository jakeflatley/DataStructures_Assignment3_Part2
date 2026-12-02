package edu.monmouth.owner;

public class Owner
{
	private static final int MINYEAR = 1000;

	private String name;
	private int yearOfBirth;

	public Owner(String name, int yearOfBirth) throws OwnerException
	{
		setName(name);
		setYearOfBirth(yearOfBirth);
	}
	
	public void setName(String name) throws OwnerException
	{
		if(name == null || name.length() == 0)
		{
			throw new OwnerException("Invalid name: name is null or has no characters");
		}
		this.name = name;
	}
	public String getName()
	{
		return name;
	}
	public void setYearOfBirth(int yearOfBirth) throws OwnerException
	{
		if(yearOfBirth < MINYEAR)
		{
			throw new OwnerException("Invalid year of birth " + yearOfBirth + ": Must be at least " + MINYEAR);
		}
		this.yearOfBirth = yearOfBirth;
	}
	public int getYearOfBirth()
	{
		return yearOfBirth;
	}
	@Override
	public boolean equals(Object obj)
	{
		if(this == obj)
		{
			return true;
		}
		if(obj == null || getClass() != obj.getClass())
		{
			return false;
		}
		Owner other = (Owner) obj;
		return name.equals(other.name) && yearOfBirth == other.yearOfBirth;
	}
	@Override
	public int hashCode()
	{
		int result = 17;
		result = 31 * result + name.hashCode();
		result = 31 * result + yearOfBirth;
		return result;
	}
	@Override
	public String toString()
	{
		return "Owner | Name: " + name + " | Year of Birth: " + yearOfBirth;
	}
}