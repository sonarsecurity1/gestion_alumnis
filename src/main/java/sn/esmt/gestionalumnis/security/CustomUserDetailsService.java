package sn.esmt.gestionalumnis.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import sn.esmt.gestionalumnis.model.Alumni;
import sn.esmt.gestionalumnis.repository.AlumniRepository;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final AlumniRepository alumniRepository;

    public CustomUserDetailsService(AlumniRepository alumniRepository) {
        this.alumniRepository = alumniRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String matricule) throws UsernameNotFoundException {
        Alumni alumni = alumniRepository.findByMatricule(matricule)
                .orElseThrow(() -> new UsernameNotFoundException("Alumni not found with matricule: " + matricule));

        return new User(alumni.getMatricule(), "{noop}" + alumni.getPromotion(), Collections.emptyList());
    }
}
