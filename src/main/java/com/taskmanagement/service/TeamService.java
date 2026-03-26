package com.taskmanagement.service;

import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.model.Team;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.TeamRepository;
import com.taskmanagement.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TeamService {

    private final TeamRepository teamRepository;
    private final UserRepository userRepository;

    public TeamService(TeamRepository teamRepository,
                       UserRepository userRepository) {
        this.teamRepository = teamRepository;
        this.userRepository = userRepository;
    }

    // ✅ CREATE TEAM
    @Transactional
    public Team createTeam(Team team) {
        return teamRepository.save(team);
    }

    // ✅ GET TEAM BY ID
    public Team getTeamById(Long id) {
        return teamRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Team not found with id: " + id));
    }

    // ✅ GET ALL TEAMS
    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    // ✅ ASSIGN MANAGER TO TEAM
    @Transactional
    public void assignManager(Long teamId, Long managerId) {
        Team team = getTeamById(teamId);
        User manager = userRepository.findById(managerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + managerId));
        team.setManager(manager);
        teamRepository.save(team);
    }

    // ✅ DELETE TEAM
    @Transactional
    public void deleteTeam(Long id) {
        Team team = getTeamById(id);
        teamRepository.delete(team);
    }

    // ✅ UPDATE TEAM
    @Transactional
    public Team updateTeam(Long id, String name, String description) {
        Team team = getTeamById(id);
        team.setName(name);
        team.setDescription(description);
        return teamRepository.save(team);
    }
}