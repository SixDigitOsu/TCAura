
package com.guridex.service;

import com.guridex.dao.UsuarioDAO;
import com.guridex.model.Usuario;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.security.MessageDigest;
import java.util.Base64;

public class UsuarioService {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    private static final int ITERACOES = 210000;
    private static final int TAMANHO_CHAVE = 256;

    public void cadastrar(Usuario usuario) throws Exception {

        if (usuario.getNome() == null || usuario.getNome().isBlank()
                || usuario.getEmail() == null || usuario.getEmail().isBlank()
                || usuario.getSenha() == null || usuario.getSenha().isBlank()) {
            throw new IllegalArgumentException("Preencha todos os campos.");
        }

        if (usuarioDAO.buscarPorEmail(usuario.getEmail()) != null) {
            throw new IllegalArgumentException("E-mail já cadastrado.");
        }

        usuario.setSenha(gerarHash(usuario.getSenha()));

        usuarioDAO.cadastrar(usuario);
    }

    public Usuario login(String email, String senha) throws Exception {

        Usuario usuario = usuarioDAO.buscarPorEmail(email);

        if (usuario == null) {
            return null;
        }

        if (!verificarSenha(senha, usuario.getSenha())) {
            return null;
        }

        return usuario;
    }

    private String gerarHash(String senha) throws Exception {

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        PBEKeySpec spec = new PBEKeySpec(
                senha.toCharArray(),
                salt,
                ITERACOES,
                TAMANHO_CHAVE
        );

        SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] hash = factory.generateSecret(spec).getEncoded();
        spec.clearPassword();

        return ITERACOES + ":"
                + Base64.getEncoder().encodeToString(salt) + ":"
                + Base64.getEncoder().encodeToString(hash);
    }

    private boolean verificarSenha(String senha, String senhaArmazenada)
            throws Exception {

        String[] partes = senhaArmazenada.split(":");

        int iteracoes = Integer.parseInt(partes[0]);
        byte[] salt = Base64.getDecoder().decode(partes[1]);
        byte[] hashOriginal = Base64.getDecoder().decode(partes[2]);

        PBEKeySpec spec = new PBEKeySpec(
                senha.toCharArray(),
                salt,
                iteracoes,
                hashOriginal.length * 8
        );

        SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] hashCalculado = factory.generateSecret(spec).getEncoded();
        spec.clearPassword();

        return MessageDigest.isEqual(hashOriginal, hashCalculado);
    }
}
