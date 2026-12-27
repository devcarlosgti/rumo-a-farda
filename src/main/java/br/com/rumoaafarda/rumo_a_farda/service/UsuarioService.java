
package br.com.rumoaafarda.rumo_a_farda.service;

import br.com.rumoaafarda.rumo_a_farda.dto.CadastroUsuarioDTO;
import br.com.rumoaafarda.rumo_a_farda.dto.UsuarioRespostaDTO;
import br.com.rumoaafarda.rumo_a_farda.entity.Usuario;
import br.com.rumoaafarda.rumo_a_farda.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioRespostaDTO cadastrar(CadastroUsuarioDTO dados) {

        String email = dados.getEmail()
                .trim()
                .toLowerCase(Locale.ROOT);

        String senha = dados.getSenha();

        if (senha.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException(
                    "A senha ultrapassa o limite permitido."
            );
        }

        if (usuarioRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Este e-mail já está cadastrado."
            );
        }

        Usuario usuario = new Usuario();
        usuario.setNome(dados.getNome().trim());
        usuario.setEmail(email);
        usuario.setSenha(passwordEncoder.encode(senha));

        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        return new UsuarioRespostaDTO(
                usuarioSalvo.getId(),
                usuarioSalvo.getNome(),
                usuarioSalvo.getEmail(),
                usuarioSalvo.getDataCadastro()
        );
    }
}
