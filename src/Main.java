//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    ListaDuplamenteEncadeada listaDuplamenteEncadeada = new ListaDuplamenteEncadeada();

    listaDuplamenteEncadeada.adicionar(-50);
    listaDuplamenteEncadeada.adicionar(4);
    listaDuplamenteEncadeada.adicionar(5);
    listaDuplamenteEncadeada.adicionar(5);
    listaDuplamenteEncadeada.adicionar(-10);

    System.out.println("\nExibindo lista:");
    listaDuplamenteEncadeada.exibir();

    System.out.println("\n\nOrdenando a lista crescente por selection sort:");
    listaDuplamenteEncadeada.selectionSort();
    listaDuplamenteEncadeada.exibir();
}
