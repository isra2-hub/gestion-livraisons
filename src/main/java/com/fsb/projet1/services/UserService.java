package com.fsb.projet1.services;

import com.fsb.projet1.repository.OrderRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fsb.projet1.dto.requestes.ClientAdminDTO;
import com.fsb.projet1.dto.requestes.LivreurDTO;
import com.fsb.projet1.dto.requestes.RegisterRequest;
import com.fsb.projet1.entity.OrderStatus;
import com.fsb.projet1.entity.PasswordResetToken;
import com.fsb.projet1.entity.Role;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.exceptions.DuplicateException;
import com.fsb.projet1.exceptions.ResourceNotFoundException;
import com.fsb.projet1.repository.PasswordResetTokenRepository;
import com.fsb.projet1.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class UserService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final JavaMailSender MailSender;

    public UserService(
            UserRepository userRepository,
            JavaMailSender MailSender,
            PasswordEncoder passwordEncoder,
            PasswordResetTokenRepository passwordResetTokenRepository, OrderRepository orderRepository) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.passwordResetTokenRepository = passwordResetTokenRepository;
        this.MailSender = MailSender;
        this.orderRepository = orderRepository;
    }
    private void sendResetEmail(String email, String token) {

        String link =
                "http://localhost:4200/reset-password?token=" + token;

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom("israhajja2@gmail.com");

        // message.setTo(email);
message.setTo("israhajja2@gmail.com");
        message.setSubject(
                "Réinitialisation de votre mot de passe"
        );

        message.setText(
                "Bonjour,\n\n" +
                "Cliquez sur le lien suivant pour réinitialiser " +
                "votre mot de passe :\n\n" +
                link + "\n\n" +
                "Ce lien est valable pendant 15 minutes."
        );

        MailSender.send(message);
    }

    // =========================
    // CREATE USER
    // =========================

    public User createUser(User user) {

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        return userRepository.save(user);
    }
public void sendPaymentReceiptEmail(
        String email,
        Long orderId,
        double amount,
        String paymentMethod,
        LocalDateTime paymentDate) {

    SimpleMailMessage message = new SimpleMailMessage();

    message.setFrom("israhajja2@gmail.com");
        message.setTo(email);

    message.setSubject(
            "Reçu de paiement - Commande #" + orderId
    );

    message.setText(
            "Bonjour,\n\n" +

            "Votre paiement a été effectué avec succès.\n\n" +

            "===== REÇU DE PAIEMENT =====\n\n" +

            "Commande : #" + orderId + "\n" +
            "Montant : " + amount + " DT\n" +
            "Mode de paiement : " + paymentMethod + "\n" +
            "Date : " + paymentDate + "\n" +
            "Statut : PAID\n\n" +

            "============================\n\n" +

            "Merci d'avoir utilisé Wassel."
    );

    MailSender.send(message);
}
    // =========================
    // GET ALL USERS
    // =========================

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // =========================
    // GET USER BY ID
    // =========================

    public User getUserById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + id
                        )
                );
    }

    // =========================
    // UPDATE PROFILE
    // =========================

    public User updateProfile(
            String email,
            String newName,
            String newEmail) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        user.setName(newName);
        user.setEmail(newEmail);

        return userRepository.save(user);
    }

    // =========================
    // GET USER BY EMAIL
    // =========================

    public User getByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with email: " + email
                        )
                );
    }

    // =========================
    // UPDATE USER
    // =========================

    public User updateUser(Long id, User updatedUser) {

        User user = getUserById(id);

        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());

        user.setPassword(
                passwordEncoder.encode(
                        updatedUser.getPassword()
                )
        );

        user.setRole(updatedUser.getRole());

        return userRepository.save(user);
    }

    // =========================
    // DELETE USER
    // =========================

public void deleteUser(Long id) {

    User user = getUserById(id);

    long nombreCommandes = orderRepository.countByUserId(id);

    if (nombreCommandes > 0) {
        throw new RuntimeException(
            "Impossible de supprimer ce client car il possède des commandes."
        );
    }

    userRepository.delete(user);
}

    // =========================
    // REGISTER
    // =========================

    public User Register(RegisterRequest registerRequest) {

        if (userRepository.existsByemail(
                registerRequest.getEmail())) {

            throw new DuplicateException(
                    "Email already exists"
            );
        }

        User user = new User();

        user.setName(registerRequest.getName());
        user.setEmail(registerRequest.getEmail());
        user.setPhone(registerRequest.getPhone());
        user.setPassword(registerRequest.getPassword());

        user.setRole(Role.USER);

        return createUser(user);
    }

    // =========================
    // FORGOT PASSWORD
    // =========================

   @Transactional
public void forgotPassword(String email) {

    // 1. Chercher l'utilisateur
    User user = userRepository.findByEmail(email)
            .orElseThrow(() ->
                    new RuntimeException("Utilisateur introuvable")
            );

    // 2. Générer un nouveau token
    String token = UUID.randomUUID().toString();

    // 3. Chercher s'il existe déjà un token pour cet utilisateur
    PasswordResetToken resetToken =
            passwordResetTokenRepository.findByUser(user)
                    .orElse(new PasswordResetToken());

    // 4. Mettre à jour le token
    resetToken.setToken(token);

    // 5. Associer l'utilisateur
    resetToken.setUser(user);

    // 6. Nouvelle expiration : 15 minutes
    resetToken.setExpiryDate(
            LocalDateTime.now().plusMinutes(15)
    );

    // 7. Sauvegarder
    passwordResetTokenRepository.save(resetToken);

    // 8. Envoyer l'email
    sendResetEmail(email, token);
}

        // =========================
        // RESET PASSWORD
        // =========================

        @Transactional
        public void resetPassword(
                String token,
                String newPassword) {

            // 1. Chercher le token
            PasswordResetToken resetToken =
                    passwordResetTokenRepository
                            .findByToken(token)
                            .orElseThrow(() ->
                                    new RuntimeException(
                                            "Token invalide"
                                    )
                            );

            // 2. Vérifier l'expiration
            if (resetToken.getExpiryDate()
                    .isBefore(LocalDateTime.now())) {

                throw new RuntimeException(
                        "Token expiré"
                );
            }

            // 3. Récupérer l'utilisateur
            User user = resetToken.getUser();

            // 4. Hasher le nouveau mot de passe
            user.setPassword(
                    passwordEncoder.encode(newPassword)
            );

            // 5. Sauvegarder le nouveau mot de passe
            userRepository.save(user);

            // 6. Supprimer le token temporaire
            passwordResetTokenRepository.delete(resetToken);
        }
public List<User> getClients() {
    return userRepository.findByRole(Role.USER);
}
public List<User> getLivreurs() {
    return userRepository.findByRole(Role.LIVREUR);
}
public List<ClientAdminDTO> getClientsForAdmin() {

    List<User> clients = userRepository.findByRole(Role.USER);

    return clients.stream()
            .map(user -> new ClientAdminDTO(
                    user.getId(),
                    user.getName(),
                    user.getEmail(),
                    orderRepository.countByUserId(user.getId())
            ))
            .toList();
}
public List<LivreurDTO> getLivreursForAdmin() {

    List<User> livreurs = userRepository.findByRole(Role.LIVREUR);

    return livreurs.stream()
            .map(livreur -> new LivreurDTO (
                    livreur.getId(),
                    livreur.getName(),
                    livreur.getEmail(),
                    orderRepository.countByLivreurIdAndStatus(livreur.getId(),    OrderStatus.DELIVERED
)
            ))
            .toList();
}
//pour que le admin changer le role du user a livreur
public User createLivreur(User user) {

    user.setRole(Role.LIVREUR);

    user.setPassword(
        passwordEncoder.encode(user.getPassword())
    );

    return userRepository.save(user);
}
}