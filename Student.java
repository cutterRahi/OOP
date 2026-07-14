import java.util.Date;

enum BloodGroup
{
    A_POSITIVE,
    A_NEGATIVE,
    B_POSITIVE,
    B_NEGATIVE,
    AB_POSITIVE,
    AB_NEGATIVE,
    O_POSITIVE,
    O_NEGATIVE
}

enum Gender
{
    MALE,
    FEMALE
}

public class Student
{
    private String name;
    private String id;
    private Date date;
    private BloodGroup bloodGroup;
    private Gender gender;

    public void setName(String name)
    {
        this.name = name;
    }

    public void setId(String id)
    {
        this.id = id;
    }

    public void setDate(Date date)
    {
        this.date = date;
    }

    public void setBloodGroup(BloodGroup bloodGroup)
    {
        this.bloodGroup = bloodGroup;
    }

    public void setGender(Gender gender)
    {
        this.gender = gender;
    }

    public String getName()
    {
        return name;
    }

    public String getId()
    {
        return id;
    }

    public Date getDate()
    {
        return date;
    }

    public BloodGroup getBloodGroup()
    {
        return bloodGroup;
    }

    public Gender getGender()
    {
        return gender;
    }
}