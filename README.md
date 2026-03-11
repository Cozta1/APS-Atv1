Arquivo Classe.java refatorado e renomeado para Loteria.java
Classe Loteria foi separada em diferentes métodos
- validarAposta: verifica se os números apostados não são nulos e se eles estão dentro do limite permitido, além de verificar se existem números duplicados
- numerosSorteados: sorteia os números ganhadores e adiciona em um ArrayList<>(sorteados)
- somaAcertos: compara os números apostados e sorteados, adicionando aqueles corretos em uma nova lista
- premio: lógica que calcula o valor retornado para o usuário, levando em conta o resultado entregue pelo método somaAcertos()
- apostar: usa todos os métodos em ordem para executar toda a lógica
