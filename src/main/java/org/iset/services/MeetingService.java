package org.iset.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.iset.dtos.MeetingDTO;
import org.iset.entities.Meeting;
import org.iset.exceptions.MeetingNotFoundException;
import org.iset.mappers.MeetingMappers;
import org.iset.repositories.MeetingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
@AllArgsConstructor
@Slf4j
public class MeetingService {
    private MeetingRepository meetingRepository;
    private MeetingMappers meetingMappers;

    public MeetingDTO save(MeetingDTO meetingDTO) {
        Meeting meeting = meetingMappers.fromMeetingDtoToMeeting(meetingDTO);
        Meeting savedMeeting = meetingRepository.save(meeting);
        return meetingMappers.fromMeetingToMeetingDto(savedMeeting);
    }

    public List<MeetingDTO> listMeeting() {
        List<Meeting> meetings = meetingRepository.findAll();
        return meetings.stream()
                .map(meeting -> meetingMappers.fromMeetingToMeetingDto(meeting))
                .collect(Collectors.toList());
    }

    public List<MeetingDTO> searchMeeting(String name) {
        List<Meeting> meetings = meetingRepository.searchMeeting(name);
        return meetings.stream().map(cust -> meetingMappers.fromMeetingToMeetingDto(cust)).collect(Collectors.toList());

    }

    public MeetingDTO getMeeting(Long meetingId) throws MeetingNotFoundException {
        Meeting meeting = meetingRepository.findById(meetingId)
                .orElseThrow(() -> new MeetingNotFoundException("Meeting Not found"));
        return meetingMappers.fromMeetingToMeetingDto(meeting);
    }

    public void deleteMeeting(Long meetingId) {
        meetingRepository.deleteById(meetingId);
    }
}
