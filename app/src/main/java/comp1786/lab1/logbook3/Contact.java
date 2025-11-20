package comp1786.lab1.logbook3;

public class Contact {
    private long id;
    private String name;
    private String birthDate;
    private String email;
    private int avatarResId; // New field for avatar resource ID

    public Contact() {
    }

    public Contact(String name, String birthDate, String email, int avatarResId) {
        this.name = name;
        this.birthDate = birthDate;
        this.email = email;
        this.avatarResId = avatarResId;
    }

    public Contact(long id, String name, String birthDate, String email, int avatarResId) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.email = email;
        this.avatarResId = avatarResId;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAvatarResId() {
        return avatarResId;
    }

    public void setAvatarResId(int avatarResId) {
        this.avatarResId = avatarResId;
    }
}