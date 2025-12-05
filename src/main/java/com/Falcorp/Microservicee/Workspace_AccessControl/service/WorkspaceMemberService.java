package com.Falcorp.Microservicee.Workspace_AccessControl.service;

import com.Falcorp.Microservicee.Workspace_AccessControl.dto.WorkspaceMemberCreateRequestDto;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspaceMember;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspaceMemberId;

import java.util.List;
import java.util.UUID;

public interface WorkspaceMemberService {

    WorkspaceMember addMember(WorkspaceMemberCreateRequestDto request);

    WorkspaceMember getMember(WorkspaceMemberId id);

    List<WorkspaceMember> getMembersByWorkspaceId(java.util.UUID workspaceId);

    void removeMember(WorkspaceMemberId id);

    Object getMember(UUID workspaceId, UUID userId);

    void removeMember(UUID workspaceId, UUID userId);

    WorkspaceMember addMember(WorkspaceMember member);
}
