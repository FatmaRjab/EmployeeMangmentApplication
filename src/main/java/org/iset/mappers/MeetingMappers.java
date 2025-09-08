package org.iset.mappers;

import org.iset.dtos.MeetingDTO;
import org.iset.entities.Meeting;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service

public class MeetingMappers {
    public Meeting fromMeetingDtoToMeeting(MeetingDTO meetingDTO) {
        Meeting meeting = new Meeting();
        BeanUtils.copyProperties(meetingDTO, meeting);
        return meeting;
    }

    public  MeetingDTO fromMeetingToMeetingDto(Meeting meeting) {
        MeetingDTO meetingDTO = new MeetingDTO();
        BeanUtils.copyProperties(meeting, meetingDTO);
        return meetingDTO;
    }
}
