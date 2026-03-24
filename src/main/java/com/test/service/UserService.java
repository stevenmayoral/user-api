package com.test.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import com.test.util.AESUtil;

import org.springframework.stereotype.Service;

import com.test.model.User;

@Service
public class UserService {

	private List<User> users = new ArrayList<>();

    public UserService() {
        users.add(new User(UUID.randomUUID(), "user1@mail.com", "user1", "5555555555", "123456", "AARR990101XXX", "01-01-2026 00:00"));
        users.add(new User(UUID.randomUUID(), "user2@mail.com", "user2", "5555555555", "123456", "BBRR990101XXX", "01-01-2026 00:00"));
        users.add(new User(UUID.randomUUID(), "user3@mail.com", "user3", "5555555555", "123456", "CCRR990101XXX", "01-01-2026 00:00"));
    }

    public List<User> getUsers() {
        return users;
    }

    public User addUser(User user) {

        // Validar RFC
        if (!isValidRFC(user.getTaxId())) {
            throw new RuntimeException("Formato de taxId inválido");
        }

        // Validar Teléfono
        if (!isValidPhone(user.getPhone())) {
            throw new RuntimeException("Formato de teléfono inválido");
        }

        // Validar Duplicado
        if (existsByTaxId(user.getTaxId())) {
            throw new RuntimeException("El taxId ya existe");
        }
        
     // encripto password antes de guardar (requisito de la prueba)
        user.setPassword(AESUtil.encrypt(user.getPassword()));

        // Generar ID
        user.setId(UUID.randomUUID());

        // Generar Fecha (MADAGASCAR)
        LocalDateTime now = LocalDateTime.now(ZoneId.of("Indian/Antananarivo"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        user.setCreatedAt(now.format(formatter));

        users.add(user);

        return user;
    }

    // ================= VALIDACIONES RFC & PHONE =================

    private boolean isValidRFC(String taxId) {
        return taxId != null && taxId.matches("^[A-Z]{4}[0-9]{6}[A-Z0-9]{3}$");
    }

    private boolean isValidPhone(String phone) {
        return phone != null && phone.matches("^\\+?[0-9]{10,13}$");
    }

    private boolean existsByTaxId(String taxId) {
        for (User u : users) {
            if (u.getTaxId().equalsIgnoreCase(taxId)) {
                return true;
            }
        }
        return false;
    }
    
    // ================= FILTRO =================
    
    public List<User> filterUsers(String filter) {

        // soporte para + o espacio
        String[] parts = filter.split("\\+| ");

        if (parts.length != 3) {
            throw new RuntimeException("Filtro inválido");
        }

        String field = parts[0];
        String operator = parts[1];
        String value = parts[2];

        List<User> result = new ArrayList<>();

        for (User user : users) {

            String fieldValue;

            switch (field) {
                case "name":
                    fieldValue = user.getName();
                    break;
                case "email":
                    fieldValue = user.getEmail();
                    break;
                case "phone":
                    fieldValue = user.getPhone();
                    break;
                case "taxId":
                    fieldValue = user.getTaxId();
                    break;
                case "createdAt":
                    fieldValue = user.getCreatedAt();
                    break;
                default:
                    throw new RuntimeException("Campo no válido");
            }

            if (fieldValue == null) continue;

            fieldValue = fieldValue.toLowerCase();
            value = value.toLowerCase();

            switch (operator) {
                case "co": // contains
                    if (fieldValue.contains(value)) result.add(user);
                    break;

                case "eq": // equals
                    if (fieldValue.equals(value)) result.add(user);
                    break;

                case "sw": // starts with
                    if (fieldValue.startsWith(value)) result.add(user);
                    break;

                case "ew": // ends with
                    if (fieldValue.endsWith(value)) result.add(user);
                    break;

                default:
                    throw new RuntimeException("Operador no válido");
            }
        }

        return result;
    }
    
    public User updateUser(UUID id, User updatedUser) {

        for (User user : users) {

            if (user.getId().equals(id)) {

                // solo actualizo campos básicos
                user.setName(updatedUser.getName());
                user.setEmail(updatedUser.getEmail());
                user.setPhone(updatedUser.getPhone());

                return user;
            }
        }

        throw new RuntimeException("Usuario no encontrado");
    }
    
    public void deleteUser(UUID id) {

        boolean removed = users.removeIf(user -> user.getId().equals(id));

        if (!removed) {
            throw new RuntimeException("Usuario no encontrado");
        }
    }
    
    public String login(String taxId, String password) {

        for (User user : users) {

            if (user.getTaxId().equalsIgnoreCase(taxId)
                    && user.getPassword().equals(AESUtil.encrypt(password))) {

                return "Login correcto";
            }
        }

        throw new RuntimeException("Credenciales inválidas");
    }
    
}