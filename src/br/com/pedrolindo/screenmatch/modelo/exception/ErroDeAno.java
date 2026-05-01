package br.com.pedrolindo.screenmatch.modelo.exception;

public class ErroDeAno extends RuntimeException {

    private String mensagem;

    public ErroDeAno(String mensagem) {
        this.mensagem = mensagem;
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
