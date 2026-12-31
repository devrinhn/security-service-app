package hn.gob.sesal.service.imp;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import hn.gob.sesal.model.User;
import hn.gob.sesal.repo.IUserRepository;
import hn.gob.sesal.service.IUserService;
import hn.gob.sesal.service.common.ServiceCrudImpl;

@Service
public class UserService
        extends ServiceCrudImpl<User, String>
        implements IUserService {

    private final SecureRandom random = new SecureRandom();
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Autowired
    private IUserRepository repo;

    @Override
    public JpaRepository<User, String> getRepo() {
        return repo;
    }

    @Override
    public List<User> setByActive(boolean active) {
        return repo.findByActive(active);
    }

    @Override
    public Page<User> setByActive(boolean active, Pageable pageable) {
        return repo.findByActive(active, pageable);
    }

    @Override
    public boolean existsById(String id) {
        return repo.existsById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createWithInitialPassword(User user) {
        String temporaryPassword = null;
        boolean localAuthentication = !user.getUseActiveDirectory();
        if (localAuthentication) {
            byte[] passwordBytes = new byte[24];
            random.nextBytes(passwordBytes);
            temporaryPassword = Base64.getUrlEncoder().withoutPadding().encodeToString(passwordBytes);
            user.setPassword(passwordEncoder.encode(temporaryPassword));
        }
        user.setForcePasswordChange(localAuthentication);
        repo.saveAndFlush(user);
        return temporaryPassword;
    }

    @Override
    public User setBase(User base, User changes) {
        base.setEmail(changes.getEmail());
        base.setPhone(changes.getPhone());
        base.setUseActiveDirectory(changes.getUseActiveDirectory());
        base.setEmployee(changes.getEmployee());
        if (changes.getActive() != null) {
            base.setActive(changes.getActive());
        }
        base.setUpdatedBy(changes.getUpdatedBy());
        return base;
    }

    @Override
    public User setBase(User base, boolean active, String usuario) {
        base.setActive(active);
        base.setUpdatedBy(usuario);
        return base;
    }
}
