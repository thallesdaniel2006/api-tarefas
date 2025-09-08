# 🚀 API de Tarefas - Spring Boot

**Desenvolvido por:** THALLES DANIEL DE CARVALHO SOARES - RU: 4711386

## 📋 Descrição

API RESTful para gerenciamento de tarefas desenvolvida com Spring Boot 2.7.18. A aplicação oferece operações CRUD completas para gerenciar tarefas, incluindo criação, listagem, busca, atualização e remoção.

## 🛠️ Tecnologias Utilizadas

- **Java 8+**
- **Spring Boot 2.7.18**
- **Spring Data JPA**
- **H2 Database (em memória)**
- **Maven**
- **REST API**

## 🚀 Como Executar

### Pré-requisitos
- Java Development Kit (JDK) 8 ou superior
- Maven (opcional - projeto inclui Maven Wrapper)

### Configuração do Ambiente

#### Windows
```powershell
# Configurar JAVA_HOME
$env:JAVA_HOME = "C:\Program Files\Java\jdk-24"

# Executar a aplicação
.\mvnw.cmd spring-boot:run
```

### Acessar a Aplicação
- **URL Base:** http://localhost:8080
- **Console H2:** http://localhost:8080/h2-console

## 📚 Endpoints da API

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/tarefas` | Listar todas as tarefas |
| POST | `/api/tarefas` | Criar nova tarefa |
| GET | `/api/tarefas/{id}` | Buscar tarefa por ID |
| PUT | `/api/tarefas/{id}` | Atualizar tarefa |
| DELETE | `/api/tarefas/{id}` | Deletar tarefa |
| POST | `/api/tarefas/exemplo` | Criar tarefa de exemplo |

## 📝 Formato JSON

### Criar/Atualizar Tarefa
```json
{
  "nome": "Nome da tarefa",
  "dataEntrega": "2025-09-15",
  "responsavel": "Nome do responsável"
}
```

### Resposta da API
```json
{
  "id": 1,
  "nome": "Nome da tarefa",
  "dataEntrega": "2025-09-15",
  "responsavel": "Nome do responsável"
}
```

## 🧪 Testando a API

### Com PowerShell
```powershell
# Criar tarefa de exemplo
Invoke-RestMethod -Uri "http://localhost:8080/api/tarefas/exemplo" -Method POST

# Listar tarefas
Invoke-RestMethod -Uri "http://localhost:8080/api/tarefas" -Method GET

# Criar tarefa personalizada
Invoke-RestMethod -Uri "http://localhost:8080/api/tarefas" -Method POST -ContentType "application/json" -Body '{"nome":"Minha Tarefa","dataEntrega":"2025-09-15","responsavel":"Meu Nome"}'
```

### Com Postman
1. Importe o arquivo `API_Tarefas_Postman_Collection.json`
2. Execute os testes na ordem sugerida

## 📁 Estrutura do Projeto

```
api-tarefas/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/apitarefas/
│   │   │       ├── ApiTarefasApplication.java
│   │   │       ├── controller/
│   │   │       │   └── TarefaController.java
│   │   │       ├── model/
│   │   │       │   └── Tarefa.java
│   │   │       └── repository/
│   │   │           └── TarefaRepository.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── .mvn/
│   └── wrapper/
├── API_Tarefas_Postman_Collection.json
├── MANUAL_EXECUCAO.md
├── INSTRUCOES_GITHUB.md
├── mvnw.cmd
└── pom.xml
```

## 🗄️ Banco de Dados

### H2 Database (Em Memória)
- **Console H2:** http://localhost:8080/h2-console
- **JDBC URL:** `jdbc:h2:mem:testdb`
- **Usuário:** `sa`
- **Senha:** (deixe em branco)

### Estrutura da Tabela
```sql
CREATE TABLE tarefa (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    data_entrega DATE,
    responsavel VARCHAR(255)
);
```

## 🔧 Comandos Úteis

```bash
# Compilar o projeto
.\mvnw.cmd compile

# Executar testes
.\mvnw.cmd test

# Gerar JAR
.\mvnw.cmd package

# Executar JAR
java -jar target/api-tarefas-0.0.1-SNAPSHOT.jar

# Limpar projeto
.\mvnw.cmd clean
```

## 📖 Documentação Adicional

- **[Manual de Execução](MANUAL_EXECUCAO.md)** - Guia completo para executar a aplicação
- **[Instruções GitHub](INSTRUCOES_GITHUB.md)** - Como enviar para o GitHub
- **[Guia de Testes](GUIA_TESTE_API.md)** - Guia detalhado de testes
- **[Coleção Postman](API_Tarefas_Postman_Collection.json)** - Testes automatizados

## 🎯 Funcionalidades Implementadas

- ✅ **CRUD Completo** de Tarefas
- ✅ **API RESTful** com Spring Boot
- ✅ **Banco de Dados H2** em memória
- ✅ **Validação de Dados**
- ✅ **Tratamento de Erros**
- ✅ **CORS Habilitado**
- ✅ **Documentação Completa**

## 🚀 Próximos Passos

Para enviar este projeto para o GitHub:

1. **Criar repositório no GitHub**
2. **Adicionar repositório remoto:**
   ```bash
   git remote add origin https://github.com/SEU_USUARIO/api-tarefas.git
   ```
3. **Fazer push:**
   ```bash
   git branch -M main
   git push -u origin main
   ```

## 📞 Informações do Projeto

- **Desenvolvedor:** THALLES DANIEL DE CARVALHO SOARES
- **RU:** 4711386
- **Projeto:** API RESTful para Gerenciamento de Tarefas
- **Tecnologia:** Spring Boot 2.7.18
- **Data:** Setembro 2025

---

**Status:** ✅ Projeto completo e funcional
