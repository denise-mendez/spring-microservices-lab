package dev.storylab.storyservice.controller;

import dev.storylab.storyservice.dto.StoryInteractionContextResponse;
import dev.storylab.storyservice.service.StoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/stories")
public class InternalStoryController {
   private final StoryService storyService ;

   public InternalStoryController(StoryService storyService) {
        this.storyService = storyService;
   }

   @GetMapping("/{storyId}/interaction-context")
   public StoryInteractionContextResponse getStoryInteractionContext(@PathVariable Long storyId){
       return storyService.getInteractionContext(storyId);
   }
}
