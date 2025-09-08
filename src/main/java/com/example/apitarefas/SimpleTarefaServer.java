package com.example.apitarefas;

import java.io.*;
import java.net.*;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Servidor HTTP simples para demonstração da API de Tarefas
 * Desenvolvido por: THALLES DANIEL DE CARVALHO SOARES - RU: 4711386
 */
public class SimpleTarefaServer {
    
    private static final int PORT = 8080;
    private static final Map<Long, Tarefa> tarefas = new ConcurrentHashMap<>();
    private static long nextId = 1;
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("API de Tarefas - Servidor Simples");
        System.out.println("THALLES DANIEL DE CARVALHO SOARES - RU: 4711386");
        System.out.println("========================================");
        System.out.println("Servidor iniciando na porta " + PORT + "...");
        
        // Criar tarefa de exemplo
        criarTarefaExemplo();
        
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor rodando em: http://localhost:" + PORT);
            System.out.println("Endpoints disponíveis:");
            System.out.println("  GET    /api/tarefas - Listar todas as tarefas");
            System.out.println("  POST   /api/tarefas - Criar nova tarefa");
            System.out.println("  GET    /api/tarefas/{id} - Buscar tarefa por ID");
            System.out.println("  PUT    /api/tarefas/{id} - Atualizar tarefa");
            System.out.println("  DELETE /api/tarefas/{id} - Deletar tarefa");
            System.out.println("  POST   /api/tarefas/exemplo - Criar tarefa de exemplo");
            System.out.println("========================================");
            
            while (true) {
                Socket clientSocket = serverSocket.accept();
                new Thread(() -> handleRequest(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Erro ao iniciar servidor: " + e.getMessage());
        }
    }
    
    private static void handleRequest(Socket clientSocket) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
             PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
            
            String requestLine = in.readLine();
            if (requestLine == null) return;
            
            String[] requestParts = requestLine.split(" ");
            String method = requestParts[0];
            String path = requestParts[1];
            
            System.out.println("Requisição: " + method + " " + path);
            
            String response = processRequest(method, path, in);
            out.println(response);
            
        } catch (IOException e) {
            System.err.println("Erro ao processar requisição: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    private static String processRequest(String method, String path, BufferedReader in) throws IOException {
        StringBuilder response = new StringBuilder();
        
        if (path.startsWith("/api/tarefas")) {
            if (method.equals("GET") && path.equals("/api/tarefas")) {
                // Listar todas as tarefas
                response.append("HTTP/1.1 200 OK\r\n");
                response.append("Content-Type: application/json\r\n");
                response.append("Access-Control-Allow-Origin: *\r\n");
                response.append("\r\n");
                response.append(listarTarefas());
                
            } else if (method.equals("POST") && path.equals("/api/tarefas/exemplo")) {
                // Criar tarefa de exemplo
                Tarefa tarefa = criarTarefaExemplo();
                response.append("HTTP/1.1 201 Created\r\n");
                response.append("Content-Type: application/json\r\n");
                response.append("Access-Control-Allow-Origin: *\r\n");
                response.append("\r\n");
                response.append(tarefa.toJson());
                
            } else if (method.equals("GET") && path.matches("/api/tarefas/\\d+")) {
                // Buscar tarefa por ID
                long id = Long.parseLong(path.substring(path.lastIndexOf("/") + 1));
                Tarefa tarefa = tarefas.get(id);
                if (tarefa != null) {
                    response.append("HTTP/1.1 200 OK\r\n");
                    response.append("Content-Type: application/json\r\n");
                    response.append("Access-Control-Allow-Origin: *\r\n");
                    response.append("\r\n");
                    response.append(tarefa.toJson());
                } else {
                    response.append("HTTP/1.1 404 Not Found\r\n\r\n");
                }
                
            } else if (method.equals("DELETE") && path.matches("/api/tarefas/\\d+")) {
                // Deletar tarefa
                long id = Long.parseLong(path.substring(path.lastIndexOf("/") + 1));
                if (tarefas.remove(id) != null) {
                    response.append("HTTP/1.1 204 No Content\r\n");
                    response.append("Access-Control-Allow-Origin: *\r\n");
                    response.append("\r\n");
                } else {
                    response.append("HTTP/1.1 404 Not Found\r\n\r\n");
                }
                
            } else {
                response.append("HTTP/1.1 404 Not Found\r\n\r\n");
            }
        } else {
            response.append("HTTP/1.1 404 Not Found\r\n\r\n");
        }
        
        return response.toString();
    }
    
    private static Tarefa criarTarefaExemplo() {
        Tarefa tarefa = new Tarefa();
        tarefa.setId(nextId++);
        tarefa.setNome("Trabalho de Desenvolvimento Web Back-end - THALLES DANIEL DE CARVALHO SOARES");
        tarefa.setDataEntrega(LocalDate.now().plusDays(7));
        tarefa.setResponsavel("THALLES DANIEL DE CARVALHO SOARES - RU: 4711386");
        
        tarefas.put(tarefa.getId(), tarefa);
        return tarefa;
    }
    
    private static String listarTarefas() {
        StringBuilder json = new StringBuilder("[");
        boolean first = true;
        for (Tarefa tarefa : tarefas.values()) {
            if (!first) json.append(",");
            json.append(tarefa.toJson());
            first = false;
        }
        json.append("]");
        return json.toString();
    }
    
    static class Tarefa {
        private Long id;
        private String nome;
        private LocalDate dataEntrega;
        private String responsavel;
        
        // Getters e Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }
        public LocalDate getDataEntrega() { return dataEntrega; }
        public void setDataEntrega(LocalDate dataEntrega) { this.dataEntrega = dataEntrega; }
        public String getResponsavel() { return responsavel; }
        public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
        
        public String toJson() {
            return String.format(
                "{\"id\":%d,\"nome\":\"%s\",\"dataEntrega\":\"%s\",\"responsavel\":\"%s\"}",
                id, nome, dataEntrega, responsavel
            );
        }
    }
}
