package com.taskmanagement.controller;

import com.taskmanagement.dto.ApiResponse;
import com.taskmanagement.model.Team;
import com.taskmanagement.service.TeamService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/teams")
@CrossOrigin(origins = "http://localhost:3000") // better than *
public class TeamController {

    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    // ✅ GET ALL TEAMS
    @GetMapping
    public ResponseEntity<List<Team>> getAllTeams() {
        return ResponseEntity.ok(teamService.getAllTeams());
    }

    // ✅ GET TEAM BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Team> getTeamById(@PathVariable Long id) {
        return ResponseEntity.ok(teamService.getTeamById(id));
    }

    // ✅ CREATE TEAM
    @PostMapping
    public ResponseEntity<Team> createTeam(@RequestBody Map<String, String> body) {
        Team team = new Team();
        team.setName(body.get("name"));
        team.setDescription(body.get("description"));
        return ResponseEntity.ok(teamService.createTeam(team));
    }

    // ✅ UPDATE TEAM
    @PutMapping("/{id}")
    public ResponseEntity<Team> updateTeam(@PathVariable Long id,
                                           @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(
                teamService.updateTeam(id,
                        body.get("name"),
                        body.get("description"))
        );
    }

    // ✅ DELETE TEAM
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteTeam(@PathVariable Long id) {
        teamService.deleteTeam(id);
        return ResponseEntity.ok(new ApiResponse(true, "Team deleted"));
    }
}