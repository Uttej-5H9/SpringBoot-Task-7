package springboot.Task_7.dto;

public class UserSummaryDTO {
    private Long id;
    private String name;
    private String email;

    public UserSummaryDTO(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
}

