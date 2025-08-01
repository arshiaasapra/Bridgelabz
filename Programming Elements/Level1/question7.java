

public class question7{
    public static void main(String[] args){

int r=6378; 
double pi=3.14;
double miles= 1.6*r ;      
double volume = (4/3)*pi*(r^3);
double volumemiles = volume*miles;


System.out.println("The volume of earth in cubic km is " + volume + "and cubic miles is " + volumemiles);

    }
}