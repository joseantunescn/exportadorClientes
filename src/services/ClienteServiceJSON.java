package services;

import entities.Cliente;
import interfaces.ClienteService;
import tools.jackson.databind.ObjectMapper;

public class ClienteServiceJSON implements ClienteService {

    @Override
    public void exportar(Cliente cliente) throws Exception {
       try(var pw = new java.io.PrintWriter("cliente_" + cliente.getId() + ".json")) {
            var objectMapper = new ObjectMapper();
            var json = objectMapper.writeValueAsString(cliente);
            pw.write(json);
        }
    }


}
