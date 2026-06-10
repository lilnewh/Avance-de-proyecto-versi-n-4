package org.example.common;
import jakarta.persistence.*; import java.time.LocalDateTime;
@MappedSuperclass public abstract class AuditableEntity {
 @Column(name="created_at", updatable=false) private LocalDateTime createdAt; @Column(name="updated_at") private LocalDateTime updatedAt;
 @PrePersist public void prePersist(){createdAt=LocalDateTime.now(); updatedAt=createdAt;} @PreUpdate public void preUpdate(){updatedAt=LocalDateTime.now();}
 public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
