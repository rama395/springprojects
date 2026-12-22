package javaprograms.langpackage;

import java.util.Objects;

public class Students{
    String name;
    int rollNumb;
    public Students(String name,int rollNumb)
    {
        this.name=name;
        this.rollNumb=rollNumb;
    }
    @Override
    public boolean equals(Object obj)
    {
        if (this==obj) {
            return true;
        }
        if (obj==null || getClass()!=obj.getClass())
        {
            return false;
        }
        Students students=(Students) obj;
        return rollNumb==students.rollNumb && Objects.equals(name,students.name);
    }
    @Override
    public int hashCode()
    {
        return Objects.hash(name,rollNumb);
    }
    @Override
    public String toString() {
        return "Students{" +
                "name='" + name + '\'' +
                ", rollNumb=" + rollNumb +
                '}';
    }
}
