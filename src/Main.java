

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner; //

public class Main {

    public static void main(String[] args) {
        Scanner leitor= new Scanner(System.in);
        System.out.println("Plano de horarios!");

        double salarioFixo =3000.00;
        int horasMes = 176;
        double valorHorarioBase = salarioFixo / horasMes;

        //Bloqueio da Rede wifi

        System.out.print("conectado ao Wi-fi da empresa? (Sim/Nao):");
        String Wifi = leitor.next();


        if (!Wifi.equalsIgnoreCase("Sim")){
            System.out.println("ERRO: Ponto Bloqueado! conecte-se a rede da empresa.");
            leitor.close();
            return;
        }


        //Entrada da data e horas de Trabalho
        System.out.print("Digite a data de hoje (ex: 01/03/2026:");
        String data = leitor.next();

        System.out.print("Horas totais de jornada (Entrada até Saída:");
        double horasTrabalhadas = leitor.nextDouble();


        System.out.print("Tempo de almoço feito (em minutos): ");
        int minutosAlmoco = leitor.nextInt();

        if (minutosAlmoco < 15 ||minutosAlmoco > 60 ){
            System.out.println("⚠ Almoço fora das normas! Ajustando limites.");
            if (minutosAlmoco < 15) minutosAlmoco = 15;
            if (minutosAlmoco > 60) minutosAlmoco = 60;

        }
        double horasAlmoco = minutosAlmoco / 60.0;
        double horasLiquidas = horasTrabalhadas - horasAlmoco;
        double ganhoBase = horasLiquidas *valorHorarioBase;
        double valorBonus = 0.0;
        double minimoProdutivo = 5.0;
        double valorTotalDia = ganhoBase;

        System.out.println("\n--- RESULTADO DA DATA" + "---");

        if (horasLiquidas > 8.0) {
            double extras = horasLiquidas - 8.0;
            valorBonus = extras * (valorHorarioBase * 0.5);
            valorTotalDia = ganhoBase + valorBonus;

            System.out.println("Status: HORA EXTRA REALIZADA!");
            System.out.printf("Bônus Extra (50%%): R$ %.2f\n", valorBonus);

        } else if (horasLiquidas >= minimoProdutivo) {
            System.out.println("Status: jornada Flexível cumprida");
        }else {
            System.out.println("Status: ATENÇÃO! Abaixo do minimo de 5h. ⚠ ");

        }
        System.out.println("-------------------------");
        System.out.printf(" Horas líquidas trabalhadas: %.2f h\n", horasLiquidas);
        System.out.printf("valor produzido base: R$ %.2f\n", ganhoBase);
        System.out.printf("VALOR TOTAL DO DIA (Base + Extra): R$ %.2f\n", valorTotalDia);
        System.out.println("---------------------------");

        leitor.close();


    }




    }