package dev.storylab.interactionservice.controller;

import dev.storylab.interactionservice.dto.LikeCountResponse;
import dev.storylab.interactionservice.dto.LikeResponse;
import dev.storylab.interactionservice.dto.LikeStatusResponse;
import dev.storylab.interactionservice.security.CurrentUser;
import dev.storylab.interactionservice.service.LikeService;
import dev.storylab.interactionservice.service.result.LikeCreationResult;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stories/{storyId}/likes")
public class LikeController {
    private final LikeService likeService;

    public LikeController(LikeService likeService) {
        this.likeService = likeService;
    }

    @PutMapping("/me")
    public ResponseEntity<LikeResponse> likeStory(@PathVariable Long storyId,
                                                  @AuthenticationPrincipal CurrentUser currentUser){
        LikeCreationResult result = likeService.likeStory(storyId, currentUser.userId());

        return ResponseEntity.status(
                        result.created() ? HttpStatus.CREATED : HttpStatus.OK
                )
                .body(result.response());
    }

    @DeleteMapping("/me")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unlikeStory(@PathVariable Long storyId,
                            @AuthenticationPrincipal CurrentUser currentUser){
        likeService.unlikeStory(storyId, currentUser.userId());
    }

    @GetMapping("/count")
    public LikeCountResponse getLikeCount(@PathVariable Long storyId) {
        return likeService.getLikeCount(storyId);
    }

    @GetMapping("/me")
    public LikeStatusResponse hasLikedStory(@PathVariable Long storyId,
                                            @AuthenticationPrincipal CurrentUser currentUser){
        return likeService.hasLikedStory(storyId, currentUser.userId());
    }
}
