public class Main {

    public static void main(String[] args) {
        PatineteAluguel meupatinete = new PatineteAluguel(10, false, true);
        try {
            // tenta destrava
            meupatinete.destravarPatinete();


            //só vai rodar se nãoder erro emcima
            meupatinete.iniciarCobrança();

        } catch (BateriaFracaException erro) {
            //trata o erro da bateria

            System.out.println("falha no aluguel :" + erro.getMessage());

            System.out.println(" procure outro patinete com uma carga maior ");


        } catch (VeiculoOculpadoException erro) {
            // trata erro do patinete ocupado
            System.out.println("falha no aluguel :" + erro.getMessage());
            System.out.println(" Busque por um patinete livre na região ");

        } catch (IllegalStateException erro) {
            // trata erro de usuario já ter viagem
            System.out.println(" falha no aluguel : " + erro.getMessage());


        }

    }


    }

