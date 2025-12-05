package com.Falcorp.Microservicee.Workspace_AccessControl.repository;

import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspaceMember;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspaceMemberId;
import com.Falcorp.Microservicee.CoreIdentity.model.User;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.Workspace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkspaceMemberRepository extends JpaRepository<WorkspaceMember, WorkspaceMemberId> {

    List<WorkspaceMember> findByWorkspace(Workspace workspace);

    List<WorkspaceMember> findByUser(User user);
}
