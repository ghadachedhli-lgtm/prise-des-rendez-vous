package tn.medecins.prise_rendezvous.security;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import tn.medecins.prise_rendezvous.entity.Role;
import tn.medecins.prise_rendezvous.entity.Utilisateur;
import tn.medecins.prise_rendezvous.repository.UtilisateurRepository;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CustomUserDetailsServiceTests {
    private final UtilisateurRepository repository = mock(
            UtilisateurRepository.class);
    private final CustomUserDetailsService service =
            new CustomUserDetailsService(repository);

    @Test
    void loadsDatabaseRolesAndAccountStatus() {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setUsername("doctor");
        utilisateur.setPassword("{bcrypt}encoded-password");
        utilisateur.setRoles(Set.of(Role.MEDECIN));
        utilisateur.setActif(false);
        when(repository.findByUsername("doctor"))
                .thenReturn(Optional.of(utilisateur));

        UserDetails user = service.loadUserByUsername("doctor");

        assertEquals(Set.of(new SimpleGrantedAuthority("ROLE_MEDECIN")),
                user.getAuthorities());
        assertFalse(user.isEnabled());
    }

    @Test
    void rejectsUnknownUsers() {
        when(repository.findByUsername("missing"))
                .thenReturn(Optional.empty());

        assertThrows(UsernameNotFoundException.class,
                () -> service.loadUserByUsername("missing"));
    }
}
