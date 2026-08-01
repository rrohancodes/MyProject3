package come.projects.MyProject3.Controllers;

import come.projects.MyProject3.Services.ContestService;
import come.projects.MyProject3.dto.Contest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/contests")
public class ContestController {

    @Autowired
    private ContestService contestService;

    @GetMapping
    public List<Contest> getUpcomingContests() {
        return contestService.getUpcomingContests();
    }
}