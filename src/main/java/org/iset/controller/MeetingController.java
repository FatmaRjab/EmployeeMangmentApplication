package org.iset.controller;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.iset.dtos.MeetingDTO;
import org.iset.exceptions.MeetingNotFoundException;
import org.iset.services.MeetingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@Slf4j
@CrossOrigin("*")
public class MeetingController {
    private MeetingService meetingService;

    @PostMapping("/meeting")
    public MeetingDTO saveMeeting(@RequestBody MeetingDTO meetingDTO) {

        return meetingService.save(meetingDTO);
    }

    @PutMapping("/meeting/{meetingId}")
    public MeetingDTO updateMeeting(@PathVariable Long meetingId, @RequestBody MeetingDTO meetingDTO) {
        meetingDTO.setId(meetingId);
        return meetingService.save(meetingDTO);
    }

    @GetMapping("/meetingsList")
    public List<MeetingDTO> getMeeting() {
        return meetingService.listMeeting();

    }

    @GetMapping("/meeting/search")
    public List<MeetingDTO> searchMeeting(@RequestParam(name = "name", defaultValue = "") String name) {
        return meetingService.searchMeeting("%" + name + "%");
    }

    @GetMapping("/meeting/{id}")
    public MeetingDTO getMeeting(@PathVariable(name = "id") Long meetingId) throws MeetingNotFoundException {
        return meetingService.getMeeting(meetingId);
    }

    @DeleteMapping("/meeting/{id}")
    public void deleteMeeting(@PathVariable Long id) {

        meetingService.deleteMeeting(id);
    }

}
