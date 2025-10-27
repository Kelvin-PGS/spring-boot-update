package jiu.ac.restapijdbc.service;

import jiu.ac.restapijdbc.model.Role;
import jiu.ac.restapijdbc.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service; // tambahkan ini

import java.util.List;

@Service
public class RoleService {
    @Autowired
    private RoleRepository roleRepository;

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    public Role getRoleById(int id) {
        Role role = roleRepository.findById(id);
        String roleName = role.getRoleName() + "-1";
        role.setRoleName(roleName);
        return role;
    }

    public int addRole(Role role) {
        return roleRepository.save(role);
    }

    public int updateRole(Role role) {
        return roleRepository.update(role);
    }

    public int deleteRole(int id) {
        return roleRepository.delete(id);
    }
}
