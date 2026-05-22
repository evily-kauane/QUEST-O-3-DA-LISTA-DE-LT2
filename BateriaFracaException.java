public class BateriaFracaException extends  Exception{

    public BateriaFracaException(String msg){
        super (msg); //aqui eu estou enviando
        // a amensagem para a classe de erro do java

    }
}

//erro criado para quando o patinete ja estiver oculpado

class  VeiculoOculpadoException extends Exception{

    public VeiculoOculpadoException(String msg){
        super(msg);
    }
}


