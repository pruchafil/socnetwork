package me.pruchafil.socnetwork.model.dto.post;

public class AddAdminBlockDto {
    private String reason;

    public AddAdminBlockDto(String reason) {
        this.reason = reason;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
