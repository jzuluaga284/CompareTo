package comparableInterface;

public class People implements Comparable<People>{

    private int id;
    private String name;
    private int date;

    public void Persona(int id, String name, int date){
        this.id = id;
        this.name = name;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDate() {
        return date;
    }

    public People(int id, String name, int date){
        this.id = id;
        this.name = name;
    }

    @Override
    public int compareTo(People o) {
        return Integer.compare(this.id, o.id);
    }

    @Override
    public String toString() {
        return "Persona{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", date=" + date +
                '}';
    }
}
