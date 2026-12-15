public class Contact {
    private String name, phone, city;

    public Contact(String name, String phone, String city) {
        if (name.isBlank() || !phone.matches("5[0-9]{9}"))
            throw new IllegalArgumentException();

        this.name = name.trim();
        this.phone = phone;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getCity() {
        return city;
    }

    public String toString() {
        return name + " - " + phone + " (" + city + ")";
    }
}
