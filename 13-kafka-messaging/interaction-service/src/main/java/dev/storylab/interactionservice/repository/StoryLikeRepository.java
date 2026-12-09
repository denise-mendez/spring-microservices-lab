package dev.storylab.interactionservice.repository;

import dev.storylab.interactionservice.entity.StoryLike;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StoryLikeRepository extends JpaRepository<StoryLike, Long> {
 Optional<StoryLike> findByStoryIdAndAccountId(Long storyId, Long accountId);

 boolean existsByStoryIdAndAccountId(Long storyId, Long accountId);

 long countByStoryId(Long storyId);
}
