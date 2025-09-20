package me.pruchafil.socnetwork.model.dto.post;

public class AddAdminUnblockDto {
    private String reason;

    public AddAdminUnblockDto(String reason) {
        this.reason = reason;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
