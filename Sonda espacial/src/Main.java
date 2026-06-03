
void main() {

    Scanner sc = new Scanner(System.in);
    IO.println("DIGITE AS TEMPERATURAS");

    int[] nums = new int[10];
    double media =0;
    int soma = 0;
    int i=0;

    for ( i = 0; i < 10; i++) {
        nums[i] = sc.nextInt();
        soma += nums[i];
    }
    media = soma / nums.length;
    IO.println("ESSES SAO OS MAIORES E MENORES");

    Arrays.sort(nums);
    IO.println("O maior numero é " + nums[9]);
    IO.println("O menor numero é " + nums[0]);

    IO.println("TEMPERATURAS ABAIXO DA MEDIA");
    double media = soma /somalgth;

    System.out.println("\n=== RELATÓRIO DO SISTEMA ===");
    System.out.println("Maior temperatura registrada: " + maior);
    System.out.println("Menor temperatura registrada: " + menor);
    System.out.println("Média das temperaturas: " + media);


    System.out.println("\nTemperaturas ABAIXO da média calculada:");
    for (int i = 0; i < soength; i++) {
        if (temperaturas[i] < media) {
            System.out.println("-> " + temperaturas[i] + " (na posição " + (i + 1) + ")");
        }
    }

    // 5. Busca de Dados
    System.out.print("\nDigite uma temperatura exata para buscar no registro: ");
    double valorBusca = sc.nextDouble();
    boolean encontrado = false;

    for (int i = 0; i < temperaturas.length; i++) {
        if (temperaturas[i] == valorBusca) {
            encontrado = true;
            break;
    }

    if (encontrado) {
        System.out.println("Resultado: O valor " + valorBusca + " ESTÁ presente no registro.");
    } else {
        System.out.println("Resultado: O valor " + valorBusca + " NÃO foi encontrado.");
    }

    sc.close();
}
}



    }








