package dev.storylab.interactionservice.service;

import dev.storylab.correlationid.common.CorrelationIdConstants;
import dev.storylab.interactionservice.client.dto.StoryInteractionContext;
import dev.storylab.interactionservice.dto.LikeCountResponse;
import dev.storylab.interactionservice.dto.LikeResponse;
import dev.storylab.interactionservice.dto.LikeStatusResponse;
import dev.storylab.interactionservice.entity.StoryLike;
import dev.storylab.interactionservice.messaging.event.StoryLikedCreated;
import dev.storylab.interactionservice.messaging.event.StoryLikedEvent;
import dev.storylab.interactionservice.repository.StoryLikeRepository;
import dev.storylab.interactionservice.service.result.LikeCreationResult;
import org.slf4j.MDC;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class LikeService {
    private final StoryLikeRepository likeRepository;
    private final StoryInteractionValidator storyValidator;
    private final ApplicationEventPublisher eventPublisher;

    public LikeService(StoryLikeRepository likeRepository,
                       StoryInteractionValidator storyValidator,
                       ApplicationEventPublisher eventPublisher) {
        this.likeRepository = likeRepository;
        this.storyValidator = storyValidator;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public LikeCreationResult likeStory(Long storyId, Long accountId) {
        StoryInteractionContext storyContext = storyValidator.requirePublishedStory(storyId);

        Optional<StoryLike> existingLike = likeRepository.findByStoryIdAndAccountId(storyId, accountId);

        if(existingLike.isPresent()){
            return new LikeCreationResult(toResponse(existingLike.get()), false);
        }

        StoryLike like = new StoryLike();
        like.setStoryId(storyId);
        like.setAccountId(accountId);
        like.setCreateAt(LocalDateTime.now());

        StoryLike savedLike = likeRepository.saveAndFlush(like);

        StoryLikedEvent event = new StoryLikedEvent(
                UUID.randomUUID(),
                storyId,
                storyContext.title(),
                accountId,
                storyContext.authorId(),
                MDC.get(CorrelationIdConstants.CORRELATION_ID_MDC_KEY),
                Instant.now()
        );

        eventPublisher.publishEvent(new StoryLikedCreated(event));

        return new LikeCreationResult(toResponse(savedLike), true);
    }

    @Transactional
    public void unlikeStory(Long storyId, Long accountId) {
        likeRepository.findByStoryIdAndAccountId(storyId, accountId)
                .ifPresent(likeRepository::delete);
    }

    @Transactional(readOnly = true)
    public LikeCountResponse getLikeCount(Long storyId) {
        storyValidator.requirePublishedStory(storyId);

        long count = likeRepository.countByStoryId(storyId);

        return new LikeCountResponse(storyId, count);
    }

    @Transactional(readOnly = true)
    public LikeStatusResponse hasLikedStory(Long storyId, Long accountId) {
        storyValidator.requirePublishedStory(storyId);

        boolean liked =  likeRepository.existsByStoryIdAndAccountId(storyId, accountId);

        return new LikeStatusResponse(storyId, liked);
    }

    private LikeResponse toResponse(StoryLike like) {
        return new LikeResponse(
                like.getId(),
                like.getStoryId(),
                like.getAccountId(),
                like.getCreateAt()
        );
    }
}
