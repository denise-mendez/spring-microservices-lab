package dev.storylab.interactionservice.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "story_likes",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_story_like_account",
                        columnNames = {
                                "story_id",
                                "account_id"
                        }
                )
        }
)
public class StoryLike {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            name = "story_id",
            nullable = false
    )
    private Long storyId;

    @Column(
            name = "account_id",
            nullable = false
    )
    private Long accountId;

    private LocalDateTime createAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStoryId() {
        return storyId;
    }

    public void setStoryId(Long storyId) {
        this.storyId = storyId;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }
}
