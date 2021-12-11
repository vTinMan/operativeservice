package petpro.operativeservice.common;

import java.time.LocalDateTime;
import java.util.Objects;

public class OperativeData {
    private long id;
    private String name;
    private String kind;
    private int level;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public OperativeData(long id, String name, String kind, int level, String status, LocalDateTime createdAt,
                    LocalDateTime updatedAt) {
        super();
        this.id = id;
        this.name = name;
        this.kind = kind;
        this.level = level;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "OperativeData [id=" + id + ", name=" + name + ", kind=" + kind + ", level=" + level + ", status="
                        + status + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (!(obj instanceof OperativeData)) return false;

        OperativeData other = (OperativeData) obj;
        return this.id == other.getId() &&
            this.name.equals(other.getName()) &&
            this.kind.equals(other.getKind()) &&
            this.level == other.getLevel() &&
            this.status.equals(other.getStatus()) &&
            this.createdAt.equals(other.getCreatedAt()) &&
            this.updatedAt.equals(other.getUpdatedAt());
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, kind, level, status, createdAt, updatedAt);
    }

    public String toJson() {
        return "{ \"id\":" + id + ", \"name\":\"" + name + "\", \"kind\":\"" + kind + "\", \"level\":" + level + ", \"status\":\""
                        + status + "\", \"createdAt\":\"" + createdAt + "\", \"updatedAt\":\"" + updatedAt + "\"}";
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

    public String getKind() {
        return kind;
    }

    public void setKind(String kind) {
        this.kind = kind;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
