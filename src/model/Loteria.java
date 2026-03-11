package model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class Loteria {

    public static final int NUMERO_MIN = 1;
    public static final int NUMERO_MAX = 60;
    public static final int APOSTA_MIN = 6;
    public static final int APOSTA_MAX = 15;
    public static final int NUM_SORTEADOS = 6;

    private final Random Sorteador = new Random();

    public double apostar(List<Integer> numApostados, double valorApostado){
        if (!validarAposta(numApostados)){
            return 0.0;
        }
        List<Integer> sorteio = numerosSorteados();
        int acertos = somaAcertos(numApostados, sorteio);

        return premio(acertos, valorApostado);
    }

    public boolean validarAposta(List<Integer> numeros) {
        if (numeros == null) {
            return false;
        }
        if (numeros.size() < APOSTA_MIN || numeros.size() > APOSTA_MAX){
            return false;
        }

        Set<Integer> numUnicos = new HashSet<>();
        for (Integer numero :numeros){
            if (numero < NUMERO_MIN || numero > NUMERO_MAX) {
                return false;
            }
            if (!numUnicos.add(numero)) {
                return false;
            }
        }
        return true;
    }



    public List<Integer> numerosSorteados(){
        Set<Integer> sorteados = new HashSet<>();
        while (sorteados.size() < NUM_SORTEADOS){
            sorteados.add(Sorteador.nextInt(NUMERO_MAX) + NUMERO_MIN);
        }
        return new ArrayList<>(sorteados);
    }



    public int somaAcertos(List<Integer> numerosApostados,List<Integer> numerosSorteados){
        List<Integer> apostadosTemp = new ArrayList<>(numerosApostados);
        apostadosTemp.retainAll(numerosSorteados);
        return apostadosTemp.size();
    }



    public double premio(int acertos, double valorApostado) {
        return switch (acertos) {
            case 4 -> valorApostado * 0.05;
            case 5 -> valorApostado * 0.20;
            case 6 -> valorApostado;
            default -> 0.0;
        };
    }
}