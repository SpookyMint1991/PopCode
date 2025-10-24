
import java.util.Arrays;


public class GraduateTracker
{
    private String name;
    private String email;
    private String phoneNum;
    private String compName;
    private String jobTitle;
    private String social;
    private int gradYear;

    public void graduate(String n, String e, String pn, String cn, String j, String s, int y)
    {
        this.name = n;
        this.email = e;
        this.phoneNum = pn;
        this.compName = cn;
        this.jobTitle = j;
        this.social = s;
        this.gradYear = y;
    }

    public void getName()
    {
        System.out.println(name);
    }

    public void getEmail()
    {
        System.out.println(email);
    }

    public void getPhoneNum()
    {
        System.out.println(phoneNum);
    }

    public void getCompName()
    {
        System.out.println(compName);
    }

    public void getJobTitle()
    {
        System.out.println(jobTitle);
    }

    public void getSocial()
    {
        System.out.println(social);
    }

    public void getGradYear()
    {
        System.out.println(gradYear);
    }



public static void main (String[] args)
{

}
}