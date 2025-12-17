package bd.edu.seu.library.service;

import bd.edu.seu.library.model.Admin;
import bd.edu.seu.library.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public Admin verifyLogin(String username, String password) {

        return adminRepository.findByUsernameAndPassword(username, password);
    }
}