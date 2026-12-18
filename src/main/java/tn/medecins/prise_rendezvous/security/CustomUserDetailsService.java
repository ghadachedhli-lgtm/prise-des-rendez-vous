package tn.medecins.prise_rendezvous.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import tn.medecins.prise_rendezvous.entity.Utilisateur;
import tn.medecins.prise_rendezvous.repository.UtilisateurRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UtilisateurRepository utilisateurRepository;

    public CustomUserDetailsService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        Utilisateur utilisateur = utilisateurRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Utilisateur introuvable"));
        String[] roles = utilisateur.getRoles().stream()
                .map(Enum::name)
                .toArray(String[]::new);

        return User.withUsername(utilisateur.getUsername())
                .password(utilisateur.getPassword())
                .disabled(!utilisateur.isActif())
                .roles(roles)
                .build();
    }
}
