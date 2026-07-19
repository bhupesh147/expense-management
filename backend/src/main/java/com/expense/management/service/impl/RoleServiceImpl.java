package com.expense.management.service.impl;

import com.expense.management.dto.request.CreateRoleRequest;
import com.expense.management.dto.response.RoleResponse;
import com.expense.management.entity.Role;
import com.expense.management.exception.DuplicateResourceException;
import com.expense.management.exception.ResourceNotFoundException;
import com.expense.management.mapper.RoleMapper;
import com.expense.management.repository.RoleRepository;
import com.expense.management.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Override
    @Transactional
    public RoleResponse createRole(CreateRoleRequest request) {
        if (roleRepository.findByName(request.name()).isPresent()) {
            throw new DuplicateResourceException("Role already exists: " + request.name());
        }

        Role role = Role.builder()
                .name(request.name().trim().toUpperCase())
                .description(request.description())
                .build();

        return roleMapper.toResponse(roleRepository.save(role));
    }

    @Override
    public List<RoleResponse> getAllRoles() {
        return roleRepository.findAll().stream().map(roleMapper::toResponse).toList();
    }

    @Override
    public RoleResponse getRoleById(Long id) {
        return roleMapper.toResponse(roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id)));
    }

    @Override
    @Transactional
    public RoleResponse updateRole(Long id, CreateRoleRequest request) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));

        role.setName(request.name().trim().toUpperCase());
        role.setDescription(request.description());
        return roleMapper.toResponse(roleRepository.save(role));
    }

    @Override
    @Transactional
    public void deleteRole(Long id) {
        if (!roleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Role not found with id: " + id);
        }
        roleRepository.deleteById(id);
    }
}
