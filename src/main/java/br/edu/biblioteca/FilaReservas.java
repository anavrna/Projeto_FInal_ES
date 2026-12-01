package br.edu.biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilaReservas {

    private final List<String> professores = new ArrayList<>();
    private final List<String> fila = new ArrayList<>();

    public void reservar(String usuario, TipoUsuario tipo) {
        if (tipo == TipoUsuario.PROFESSOR) {
            professores.add(usuario);
        } else {
            fila.add(usuario);
        }
    }

    public int tamanho() {
        return professores.size() + fila.size();
    }

    public Optional<String> proximo() {
        if (!professores.isEmpty()) {
            return Optional.of(professores.remove(0));
        }
        if (fila.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(fila.remove(0));
    }
}