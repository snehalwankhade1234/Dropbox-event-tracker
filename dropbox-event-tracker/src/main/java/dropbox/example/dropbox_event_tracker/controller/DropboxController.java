package dropbox.example.dropbox_event_tracker.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import dropbox.example.dropbox_event_tracker.service.DropboxService;

@RestController
@RequiredArgsConstructor
public class DropboxController {


    private final DropboxService dropboxService;

 
    @GetMapping("/events")
    public ResponseEntity<String> getEvents(@RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(dropboxService.fetchEvents(limit));
    }
}