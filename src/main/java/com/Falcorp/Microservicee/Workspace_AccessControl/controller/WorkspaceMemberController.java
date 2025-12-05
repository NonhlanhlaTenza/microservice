package com.Falcorp.Microservicee.Workspace_AccessControl.controller;

import com.Falcorp.Microservicee.Workspace_AccessControl.dto.WorkspaceMemberCreateRequestDto;
import com.Falcorp.Microservicee.Workspace_AccessControl.dto.WorkspaceMemberResponseDto;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspaceMember;
import com.Falcorp.Microservicee.Workspace_AccessControl.service.WorkspaceMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/workspace-members")
@RequiredArgsConstructor
public class WorkspaceMemberController {

    private final WorkspaceMemberService memberService;

    @PostMapping
    public ResponseEntity<WorkspaceMember> addMember(
            @RequestBody WorkspaceMemberCreateRequestDto request
    ) {
        return ResponseEntity.ok(memberService.addMember(request));
    }

    @GetMapping("/{workspaceId}/{userId}")
    public ResponseEntity<Object> getMember(
            @PathVariable UUID workspaceId,
            @PathVariable UUID userId
    ) {
        return ResponseEntity.ok(memberService.getMember(workspaceId, userId));
    }

    @DeleteMapping("/{workspaceId}/{userId}")
    public ResponseEntity<Void> removeMember(
            @PathVariable UUID workspaceId,
            @PathVariable UUID userId
    ) {
        memberService.removeMember(workspaceId, userId);
        return ResponseEntity.noContent().build();
    }
}
