package controlegastos.servico;

import controlegastos.modelo.Transacao;

import java.util.ArrayList;
import java.util.List;
// POLIMORFISMO PARAMÉTRICO: permite utilizar a mesma classe
// com diferentes tipos de transações, garantindo segurança
// de tipos em tempo de compilação.
public class Repositorio<T extends Transacao> {
    private final List<T> itens = new ArrayList<>();
    public void adicionar(T item) {
        itens.add(item);
    }
    
    public T buscarPorId(int id) {
        for (T item : itens) {
            if (item.getId() == id) {
                return item;
            }
        }

        return null;
    }

    public void remover(int id) {
        T item = buscarPorId(id);

        if (item != null) {
            itens.remove(item);
        }
    }

    public List<T> listar() {
        return new ArrayList<>(itens);
    }
}