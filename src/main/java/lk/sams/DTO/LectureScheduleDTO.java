package lk.sams.DTO;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.sql.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
public class LectureScheduleDTO {
    private String lecture_schedule_id;
    private String lecture_id;
    private String course_id;
    private Date date;
}
