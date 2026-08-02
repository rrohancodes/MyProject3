package come.projects.MyProject3.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Contest {

    private String platform;
    private String name;
    private String url;
    private LocalDateTime startTime;
    private LocalDateTime endTime;


}