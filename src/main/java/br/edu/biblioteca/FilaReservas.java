package br.edu.biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilaReservas {

    private static final int CAPACIDADE_MAXIMA = 5;

    private final List<String> professores = new ArrayList<>();
    private final List<String> alunos = new ArrayList<>();

    public void reservar(String usuario, TipoUsuario tipo) {
        validarUsuario(usuario);
        if (tipo == null) {
            throw new IllegalArgumentException("tipo obrigatório");
        }
        if (tipo == TipoUsuario.VISITANTE) {
            throw new IllegalStateException("visitante não pode reservar");
        }
        if (contem(usuario)) {
            throw new IllegalStateException("usuário já está na fila");
        }
        if (tamanho() >= CAPACIDADE_MAXIMA) {
            throw new IllegalStateException("fila cheia");
        }
        if (tipo == TipoUsuario.PROFESSOR) {
            professores.add(usuario);
        } else {
            alunos.add(usuario);
        }
    }

    public int tamanho() {
        return professores.size() + alunos.size();
    }

    public int posicao(String usuario) {
        validarUsuario(usuario);
        if (professores.contains(usuario)) {
            return professores.indexOf(usuario) + 1;
        }
        if (alunos.contains(usuario)) {
            return professores.size() + alunos.indexOf(usuario) + 1;
        }
        return 0;
    }

    public boolean cancelar(String usuario) {
        validarUsuario(usuario);
        return professores.remove(usuario) || alunos.remove(usuario);
    }

    public Optional<String> proximo() {
        if (!professores.isEmpty()) {
            return Optional.of(professores.remove(0));
        }
        if (!alunos.isEmpty()) {
            return Optional.of(alunos.remove(0));
        }
        return Optional.empty();
    }

    private void validarUsuario(String usuario) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("usuário obrigatório");
        }
    }

    private boolean contem(String usuario) {
        return professores.contains(usuario) || alunos.contains(usuario);
    }
}