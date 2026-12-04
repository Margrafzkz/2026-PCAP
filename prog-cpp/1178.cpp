/*
 * Disciplina: 2026-PCAP
 * Problema : beecrowd 1178 - Array Fill III
 * Autor    : Margraf
 * LIAC     : Le um valor real, guarda em N[0] e preenche N[1] a N[99] com a
 *            metade da posicao anterior. Imprime com quatro casas decimais.
 */
#include <iostream>
#include <iomanip>
#include <vector>
using namespace std;

void preencher(vector<double> &n, double primeiro) {
    int i;

    n.push_back(primeiro);
    for (i = 1; i < 100; i++) {
        n.push_back(n[i - 1] / 2);
    }
}

void mostrar(vector<double> &n) {
    int i, qtd = n.size();

    cout << fixed << setprecision(4);
    for (i = 0; i < qtd; i++) {
        cout << "N[" << i << "] = " << n[i] << endl;
    }
}

int main() {
    vector<double> n;
    double primeiro;

    cin >> primeiro;
    preencher(n, primeiro);
    mostrar(n);

    return 0;
}