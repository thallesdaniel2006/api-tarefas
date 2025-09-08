# 🚀 Manual de Execução - API de Tarefas

**Desenvolvido por:** THALLES DANIEL DE CARVALHO SOARES - RU: 4711386

## 📋 Pré-requisitos

### 1. Java Development Kit (JDK)
- **Versão necessária:** JDK 8 ou superior
- **Recomendado:** JDK 11 ou 17
- **Verificar instalação:**
  ```bash
  java -version
  javac -version
  ```

### 2. Maven (Opcional)
- O projeto inclui Maven Wrapper, então não é necessário instalar Maven separadamente
- **Verificar instalação (opcional):**
  ```bash
  mvn -version
  ```

## ⚙️ Configuração do Ambiente

### Windows

#### Opção 1: Configuração Temporária (Por Sessão)
```powershell
# Configurar JAVA_HOME
$env:JAVA_HOME = "C:\Program Files\Java\jdk-24"

# Adicionar ao PATH
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

# Verificar configuração
java -version
javac -version
```

#### Opção 2: Configuração Permanente
1. Pressione `Windows + R`
2. Digite `sysdm.cpl` e pressione Enter
3. Clique em "Variáveis de Ambiente"
4. Em "Variáveis do Sistema", clique em "Novo"
5. **Nome:** `JAVA_HOME`
6. **Valor:** `C:\Program Files\Java\jdk-24` (ou sua versão do JDK)
7. Clique em "OK"
8. Edite a variável `PATH` e adicione: `%JAVA_HOME%\bin`

## 🏃‍♂️ Executando a Aplicação

### 1. Navegar para o Diretório do Projeto
```bash
cd C:\Users\ThallesPC\Documents\TRABALHO\api-tarefas
```

### 2. Executar a Aplicação
```bash
# Configurar JAVA_HOME (se não configurado permanentemente)
$env:JAVA_HOME = "C:\Program Files\Java\jdk-24"

# Executar com Maven Wrapper
.\mvnw.cmd spring-boot:run
```

### 3. Verificar se a Aplicação Está Rodando
- **URL:** http://localhost:8080
- **Verificar porta:** `netstat -an | findstr :8080`

## 🧪 Testando a API

### Endpoints Disponíveis

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/tarefas` | Listar todas as tarefas |
| POST | `/api/tarefas` | Criar nova tarefa |
| GET | `/api/tarefas/{id}` | Buscar tarefa por ID |
| PUT | `/api/tarefas/{id}` | Atualizar tarefa |
| DELETE | `/api/tarefas/{id}` | Deletar tarefa |
| POST | `/api/tarefas/exemplo` | Criar tarefa de exemplo |

### Testes com PowerShell

#### Teste 1 - Criar Tarefa de Exemplo
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/tarefas/exemplo" -Method POST
```

#### Teste 2 - Listar Tarefas
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/tarefas" -Method GET
```

#### Teste 3 - Criar Tarefa Personalizada
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/tarefas" -Method POST -ContentType "application/json" -Body '{"nome":"Minha Tarefa","dataEntrega":"2025-09-15","responsavel":"Meu Nome"}'
```

#### Teste 4 - Buscar Tarefa por ID
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/tarefas/1" -Method GET
```

#### Teste 5 - Atualizar Tarefa
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/tarefas/1" -Method PUT -ContentType "application/json" -Body '{"nome":"Tarefa Atualizada","dataEntrega":"2025-09-20","responsavel":"Nome Atualizado"}'
```

#### Teste 6 - Deletar Tarefa
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/tarefas/1" -Method DELETE
```

## 📱 Testando com Postman

### 1. Importar Coleção
1. Abra o Postman
2. Clique em "Import"
3. Selecione o arquivo `API_Tarefas_Postman_Collection.json`

### 2. Executar Testes
Execute os testes na seguinte ordem:
1. **Criar Tarefa de Exemplo**
2. **Listar Todas as Tarefas**
3. **Buscar Tarefa por ID**
4. **Atualizar Tarefa**
5. **Deletar Tarefa**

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

## 🔧 Solução de Problemas

### Erro: "No compiler is provided"
```bash
# Solução: Configurar JAVA_HOME
$env:JAVA_HOME = "C:\Program Files\Java\jdk-24"
```

### Erro: "Port 8080 already in use"
```bash
# Verificar processos na porta 8080
netstat -an | findstr :8080

# Parar processo se necessário
taskkill /F /PID <PID_NUMBER>
```

### Erro: "JAVA_HOME not found"
```bash
# Verificar se Java está instalado
java -version

# Configurar JAVA_HOME
$env:JAVA_HOME = "C:\Program Files\Java\jdk-24"
```

## 📊 Estrutura do Projeto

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
├── mvnw.cmd
├── pom.xml
└── README.md
```

## 🎯 Funcionalidades Implementadas

- ✅ **CRUD Completo** de Tarefas
- ✅ **API RESTful** com Spring Boot
- ✅ **Banco de Dados H2** em memória
- ✅ **Validação de Dados**
- ✅ **Tratamento de Erros**
- ✅ **CORS Habilitado**
- ✅ **Documentação** com Swagger (se configurado)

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

## 🚀 Comandos Úteis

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

## 📞 Suporte

Para dúvidas ou problemas:
- **Desenvolvedor:** THALLES DANIEL DE CARVALHO SOARES
- **RU:** 4711386
- **Projeto:** API RESTful para Gerenciamento de Tarefas

---

**Última atualização:** Setembro 2025
