package application;

import entities.Cliente;
import entities.Endereco;
import interfaces.ClienteService;
import services.ClienteServiceJSON;
import services.ClienteServiceXML;

import java.util.Scanner;
import java.util.UUID;

public class Main {

        public static void main(String[] args) {

            var cliente = new Cliente();
            cliente.setId(UUID.randomUUID());
            cliente.setNome("João Silva");
            cliente.setCpf("123.456.789-00");
            cliente.setEmail("joao.silva@teste.com");

            cliente.setEndereco(new Endereco());
            cliente.getEndereco().setLogradouro("Rua das Flores");
            cliente.getEndereco().setNumero("123");
            cliente.getEndereco().setComplemento("Apto 45");
            cliente.getEndereco().setBairro("Centro");
            cliente.getEndereco().setCidade("São Paulo");
            cliente.getEndereco().setUf("SP");
            cliente.getEndereco().setCep("01234-567");

            try(var scanner = new Scanner(System.in)) {

                ClienteService service;

                System.out.println(" Escolha o formato de exportação: (1) XML ou (2) JSON: ");
                var opcao = scanner.nextLine();

                switch (opcao) {
                    case "1":
                        service = new ClienteServiceXML();
                        break;
                    case "2":
                        service = new ClienteServiceJSON();
                        break;
                    default:
                        System.out.println("\nOpção inválida.");
                        return;
                }

                service.exportar(cliente);
                System.out.println("Cliente exportado com sucesso!");
            }
            catch (Exception e) {
                System.out.println("Erro ao exportar cliente: " + e.getMessage());
            }

        }

}
