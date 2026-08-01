package come.projects.MyProject3.Services;

import come.projects.MyProject3.dto.Contest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ContestService {

    List<Contest> getUpcomingContests();
}
