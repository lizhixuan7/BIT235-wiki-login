// Zhixuan Li | S1580666 | 
package edu.bit235.wiki.service;

import edu.bit235.wiki.model.AdminAccount;
import edu.bit235.wiki.repository.AdminRepository;
import org.springframework.stereotype.Service;

// Keep credential validation independent from HTTP and the view templates.
@Service
public class AuthService {
    private final AdminRepository repository;

    public AuthService(AdminRepository repository) {
        // Spring supplies the repository through the constructor.
        this.repository = repository;
    }

    public boolean authenticate(String username, String password) {
        AdminAccount account = repository.administrator();
        // Require an exact match for both fields before allowing login.
        return account.username().equals(username) && account.password().equals(password);
    }
}
