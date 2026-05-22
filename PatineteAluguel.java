public class PatineteAluguel {
    // dados do meu sistema
    // private é para quando os dados só podem
    // ser mudados dentro dessa classe aqui

    private  int cargaBateria;
    private  boolean estarOculpadoAgora;
    private  boolean temViajemAberta;

    //vamos agora para os construtores
    //onde definimos  os valores do patinete na hora que ele é criado

    public  PatineteAluguel(int cargaBateria,boolean estarOculpadoAgora,boolean temViajemAberta){

        this.cargaBateria=cargaBateria;
        this.estarOculpadoAgora= estarOculpadoAgora;
        this.temViajemAberta=temViajemAberta;
    }

    //vamos ultilizar os metodos agora ,para destravar os patinetes.
    public void destravarPatinete()
        throws BateriaFracaException,VeiculoOculpadoException{

        //vamos verificar anytes de tudo
        if (temViajemAberta){
            throw  new IllegalStateException(" a operação foi negada ,você já tem um patinete alugado ");

        }

        //vamos verificar agora- a bateria estar abaixo de 20%?

        if (cargaBateria <20 ){

            throw  new BateriaFracaException("Bateria insuficiente  ! carga atua: " + cargaBateria + "%");

        }

        //vamos verificar se o patinete ja estra oculpado

        if (estarOculpadoAgora){
            throw  new VeiculoOculpadoException(" Patinete á estra sendo usado!!");

        }
        System.out.println(" o se patienete foi destravado com sucesso!!");


    }
    //vamos fazer um metodo para iniciar a cobrança , esse
    //metodo só pode ser chamado quando tudo tiver tudo certo

    public void iniciarCobrança(){
        System.out.println(" O Cronômetro da cobrança foi iniciado");

    }

}
