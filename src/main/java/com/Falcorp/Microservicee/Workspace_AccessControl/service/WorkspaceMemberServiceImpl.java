package com.Falcorp.Microservicee.Workspace_AccessControl.service;

import com.Falcorp.Microservicee.exception.ResourceNotFoundException;
import com.Falcorp.Microservicee.Workspace_AccessControl.dto.WorkspaceMemberCreateRequestDto;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.Workspace;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspaceMember;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspaceMemberId;
import com.Falcorp.Microservicee.Workspace_AccessControl.repository.WorkspaceMemberRepository;
import com.Falcorp.Microservicee.Workspace_AccessControl.repository.WorkspaceRepository;
import com.Falcorp.Microservicee.Workspace_AccessControl.service.WorkspaceMemberService;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class WorkspaceMemberServiceImpl implements WorkspaceMemberService {

    private final WorkspaceMemberRepository memberRepository;
    private final WorkspaceRepository workspaceRepository;

    public WorkspaceMemberServiceImpl(WorkspaceMemberRepository memberRepository, WorkspaceRepository workspaceRepository) {
        this.memberRepository = memberRepository;
        this.workspaceRepository = workspaceRepository;
    }

    public WorkspaceMember addMember(WorkspaceMember member) {
        return memberRepository.save(member);
    }

    @Override
    public WorkspaceMember getMember(WorkspaceMemberId id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workspace member not found"));
    }

    @Override
    public List<WorkspaceMember> getMembersByWorkspaceId(UUID workspaceId) {
        Workspace workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new ResourceNotFoundException("Workspace not found"));
        return memberRepository.findByWorkspace(workspace);
    }

    @Override
    public void removeMember(WorkspaceMemberId id) {
        WorkspaceMember member = getMember(id);
        memberRepository.delete(member);
    }

    @Override
    public WorkspaceMember addMember(WorkspaceMemberCreateRequestDto request) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addMember'");
    }

    @Override
    public Object getMember(UUID workspaceId, UUID userId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMember'");
    }

    @Override
    public void removeMember(UUID workspaceId, UUID userId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'removeMember'");
    }
}


