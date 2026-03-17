package services;

import interfaces.ClienteService;

public class ClienteServiceXML implements ClienteService {

    @Override
    public void exportar(entities.Cliente cliente) throws Exception {
        try (var pw = new java.io.PrintWriter("cliente_" + cliente.getId() + ".xml")) {
            pw.write("<?xml version='1.0' encoding='ISO-8859-1'?>");
            pw.write("<cliente>");
            pw.write("<id>" + cliente.getId() + "</id>");
            pw.write("<nome>" + cliente.getNome() + "</nome>");
            pw.write("<cpf>" + cliente.getCpf() + "</cpf>");
            pw.write("<email>" + cliente.getEmail() + "</email>");
            pw.write("<endereco>");
            pw.write("<id>" + cliente.getEndereco().getId() + "</id>");
            pw.write("<logradouro>" + cliente.getEndereco().getLogradouro() + "</logradouro>");
            pw.write("<numero>" + cliente.getEndereco().getNumero() + "</numero>");
            pw.write("<complemento>" + cliente.getEndereco().getComplemento() + "</complemento>");
            pw.write("<bairro>" + cliente.getEndereco().getBairro() + "</bairro>");
            pw.write("<cidade>" + cliente.getEndereco().getCidade() + "</cidade>");
            pw.write("<uf>" + cliente.getEndereco().getUf() + "</uf>");
            pw.write("<cep>" + cliente.getEndereco().getCep() + "</cep>");
            pw.write("</endereco>");
            pw.write("</cliente>");
        }
    }
}
