package uoc.ds.pr.model;

public class Member {
    private String id;
    private String name;
    private String surname;
    private String address;

    public Member(String id, String name, String surname, String address) {
        setId(id);
        setName(name);
        setSurname(surname);
        setAddress(address);
    }


    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void update(String name, String surname, String address) {
        setName(name);
        setSurname(surname);
        setAddress(address);
    }


}
