import javax.swing.*;
import java.awt.*;

public class Screen extends JFrame {
    //Número na mémoria
    double primeiroNumeroDaMemoria = 0.0;
    double segundoNumeroDaMemoria = 0.0;
    private int operacao = 0;
    private int controle = 0;

    //Color && font
    Color primary = new Color(80,80,80);
    Color textColor = new Color(200,200,200);
    Font fontPainel = new Font("Arial", Font.BOLD, 25);

    //Criação dos elementos
    JButton painel = new JButton("0");
    String exibir = "0";

    //Criação dos botões númericos
    JButton b0 = new JButton("0");
    JButton b1 = new JButton("1");
    JButton b2 = new JButton("2");
    JButton b3 = new JButton("3");
    JButton b4 = new JButton("4");
    JButton b5 = new JButton("5");
    JButton b6 = new JButton("6");
    JButton b7 = new JButton("7");
    JButton b8 = new JButton("8");
    JButton b9 = new JButton("9");
    JButton ponto = new JButton(".");

    //Criação de botões de ação
    JButton apagar = new JButton("Del");
    JButton adicao = new JButton("+");
    JButton subtracao = new JButton("-");
    JButton multiplicacao = new JButton("x");
    JButton divisao = new JButton("/");

    JButton igual = new JButton("=");

    Screen(String tituloRecebido){
        //Definição principal da tela
        setTitle(tituloRecebido);
        getContentPane().setPreferredSize(new Dimension(400,600));  //Ajusta o tamanho do contéudo, não o tamanho da janeça total
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);
        getContentPane().setBackground(new Color(0,0,0));

        //Chamada de estilo dos elementos
        estiloDosElementos();

        //Adicção de elementos e chamada da tela
            //Primeira linha
        add(estiloDoBotao(b7,13,120));
        add(estiloDoBotao(b8,109,120));
        add(estiloDoBotao(b9,205,120));
        add(estiloDoBotao(apagar,301,120));
            //Segunda linha
        add(estiloDoBotao(b4,13,216));
        add(estiloDoBotao(b5,109,216));
        add(estiloDoBotao(b6,205,216));
        add(estiloDoBotao(adicao,301,216));
            //Terceira linha
        add(estiloDoBotao(b1,13,312));
        add(estiloDoBotao(b2,109,312));
        add(estiloDoBotao(b3,205,312));
        add(estiloDoBotao(subtracao,301,312));
            //Quarta linha
        add(estiloDoBotao(ponto,13,408));
        add(estiloDoBotao(b0,109,408));
        add(estiloDoBotao(multiplicacao,205,408));
        add(estiloDoBotao(divisao,301,408));

        add(estiloDoBotao(igual, 301, 504));

        add(painel);

        //Adição de eventos aos botões númericos
        b7.addActionListener(e -> escrever(7));
        b8.addActionListener(e -> escrever(8));
        b9.addActionListener(e -> escrever(9));
        b4.addActionListener(e -> escrever(4));
        b5.addActionListener(e -> escrever(5));
        b6.addActionListener(e -> escrever(6));
        b1.addActionListener(e -> escrever(1));
        b2.addActionListener(e -> escrever(2));
        b3.addActionListener(e -> escrever(3));
        b0.addActionListener(e -> escrever(0));
        ponto.addActionListener(e -> escrever(10));

        //Adição de evento dos botões de ação
        apagar.addActionListener(e -> apagar());
        adicao.addActionListener(e -> operacao(1));
        subtracao.addActionListener(e -> operacao(2));
        multiplicacao.addActionListener(e -> operacao(3));
        divisao.addActionListener(e -> operacao(4));

        igual.addActionListener(e -> resultado());

        pack(); //Cria uma tela com o tamanho do contéudo definido
        setLocationRelativeTo(null); //Inicia a tela no centro
        setVisible(true);
    }


    private void estiloDosElementos(){
        painel.setBounds(10,10,380,100);
        painel.setBackground(primary);
        painel.setForeground(textColor);
        painel.setFont(fontPainel);
        painel.setEnabled(false);
    }

    private JButton estiloDoBotao(JButton botao, int X, int Y){
        botao.setBounds(X,Y, 86, 86);
        botao.setBackground(primary);
        botao.setForeground(textColor);
        botao.setFont(fontPainel);
        botao.setFocusPainted(false);
        return botao;
    }

    private void escrever(int numero){
        controle++;
        if(numero != 10){
            if(exibir.equals("0")){
                exibir = String.format("%d", numero);
            } else {
                exibir += String.format("%d", numero);
            }
        } else {
            if(exibir.isEmpty() == true){
                exibir += "0.";
            }
            if(exibir.contains(".") != true){
                exibir += ".";
            }

        }
        painel.setText(exibir);
    }

    private void apagar(){
        exibir = painel.getText();
        if(exibir.isEmpty() != true){
            exibir = exibir.substring(0, exibir.length() - 1);
            painel.setText(exibir);
        }
    }

    private void operacao(int numero){
        exibir = exibir.replace(",",".");
        primeiroNumeroDaMemoria = Double.parseDouble(exibir);
        exibir = "0";
        painel.setText(exibir);
        operacao = numero;
    }

    private void resultado(){
        if(controle!=0){
            segundoNumeroDaMemoria = Double.parseDouble(exibir);
            controle = 0;
        }
        double resultado = 0.0;
        switch (operacao){
            case 1:
                resultado = primeiroNumeroDaMemoria + segundoNumeroDaMemoria;
                exibir = formataResultado(resultado);
                painel.setText(exibir);
                primeiroNumeroDaMemoria = resultado;
                break;
            case 2:
                resultado = primeiroNumeroDaMemoria - segundoNumeroDaMemoria;
                exibir = formataResultado(resultado);
                painel.setText(exibir);
                primeiroNumeroDaMemoria = resultado;
                break;
            case 3:
                if(primeiroNumeroDaMemoria == 13.01 && segundoNumeroDaMemoria == 26.0){
                    JLabel creditos = new JLabel("Criado por João Victor :)");
                    creditos.setBounds(13,504,(3*86+20),86);
                    add(creditos);
                    repaint();
                }

                resultado = primeiroNumeroDaMemoria * segundoNumeroDaMemoria;
                exibir = formataResultado(resultado);
                painel.setText(exibir);
                primeiroNumeroDaMemoria = resultado;
                break;
            case 4:
                resultado = primeiroNumeroDaMemoria / segundoNumeroDaMemoria;
                exibir = formataResultado(resultado);
                painel.setText(exibir);
                primeiroNumeroDaMemoria = resultado;
                break;
        }
    }

    private String formataResultado(double resultado){
        String formatada = String.format("%.2f", resultado);
        formatada = formatada.replace(",",".");
        if(formatada.charAt(formatada.length()-1) == '0' && formatada.charAt(formatada.length()-2) == '0'){
            formatada = String.format("%.0f", resultado);
        }
        return formatada;
    }

}
