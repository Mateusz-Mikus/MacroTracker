package macrotracker;

public class UserResponse {
    private String name;
    private Long id;

    public UserResponse(String name, Long id) {
        this.name = name;
        this.id = id;
    }

    public static UserResponse toDto(User user) {
        return new UserResponse(
                user.getName(),
                user.getId()
        );
    }

    public String getName(){
        return this.name;
    }
    public Long getId() {
        return this.id;
    }

}
