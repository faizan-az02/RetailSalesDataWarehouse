public class Customer {

    private String name;
    private int id;
    private String gender;

    public Customer(String name, int id, String gender) {
        this.name = name;
        this.id = id;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public int getID() {
        return id;
    }

    public String getGender() {
        return gender;
    }

    public String toString() {
    return "ID = " + id + " Name = " + name + " Gender = " + gender + "";
}

}
