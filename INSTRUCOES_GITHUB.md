# 📤 Instruções para Enviar para o GitHub

## 🚀 Método 1: GitHub Desktop (Recomendado)

### 1. Instalar GitHub Desktop
- Baixe em: https://desktop.github.com/
- Instale e faça login com sua conta GitHub

### 2. Criar Repositório
1. Abra o GitHub Desktop
2. Clique em "File" → "Add Local Repository"
3. Clique em "Choose..." e selecione a pasta `api-tarefas`
4. Clique em "Create a repository"
5. **Nome:** `api-tarefas`
6. **Descrição:** `API RESTful para Gerenciamento de Tarefas - Spring Boot`
7. Marque "Initialize this repository with a README"
8. Clique em "Create Repository"

### 3. Fazer Commit e Push
1. No GitHub Desktop, você verá todos os arquivos
2. Digite uma mensagem de commit: `"Initial commit: API de Tarefas com Spring Boot"`
3. Clique em "Commit to main"
4. Clique em "Publish repository"
5. Marque "Keep this code private" se desejar
6. Clique em "Publish Repository"

## 🌐 Método 2: GitHub Web (Manual)

### 1. Criar Repositório no GitHub
1. Acesse: https://github.com
2. Clique no botão "+" → "New repository"
3. **Repository name:** `api-tarefas`
4. **Description:** `API RESTful para Gerenciamento de Tarefas - Spring Boot`
5. Marque "Add a README file"
6. Clique em "Create repository"

### 2. Fazer Upload dos Arquivos
1. No repositório criado, clique em "uploading an existing file"
2. Arraste todos os arquivos da pasta `api-tarefas` para a área de upload
3. Digite uma mensagem de commit: `"Initial commit: API de Tarefas"`
4. Clique em "Commit changes"

## 💻 Método 3: Git Command Line

### 1. Instalar Git
- Baixe em: https://git-scm.com/download/win
- Instale com as configurações padrão

### 2. Configurar Git
```bash
git config --global user.name "Seu Nome"
git config --global user.email "seu.email@exemplo.com"
```

### 3. Comandos para Upload
```bash
# Navegar para o diretório
cd C:\Users\ThallesPC\Documents\TRABALHO\api-tarefas

# Inicializar repositório
git init

# Adicionar arquivos
git add .

# Fazer commit
git commit -m "Initial commit: API de Tarefas com Spring Boot"

# Adicionar repositório remoto (substitua SEU_USUARIO)
git remote add origin https://github.com/SEU_USUARIO/api-tarefas.git

# Fazer push
git branch -M main
git push -u origin main
```

## 📁 Arquivos que Serão Enviados

```
api-tarefas/
├── .gitignore                              # Arquivos a serem ignorados
├── .mvn/                                   # Maven Wrapper
│   └── wrapper/
│       ├── maven-wrapper.jar
│       └── maven-wrapper.properties
├── src/                                    # Código fonte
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
├── API_Tarefas_Postman_Collection.json     # Coleção do Postman
├── database_setup.sql                      # Script do banco
├── GUIA_TESTE_API.md                       # Guia de testes
├── INSTRUCOES_EXECUCAO.md                  # Instruções originais
├── INSTRUCOES_GITHUB.md                    # Este arquivo
├── MANUAL_EXECUCAO.md                      # Manual completo
├── mvnw.cmd                                # Maven Wrapper Windows
├── pom.xml                                 # Configuração Maven
└── README.md                               # Documentação principal
```

## 📝 Informações do Projeto

- **Nome:** API de Tarefas
- **Tecnologia:** Spring Boot 2.7.18
- **Java:** JDK 8+
- **Banco:** H2 (em memória)
- **Desenvolvedor:** THALLES DANIEL DE CARVALHO SOARES
- **RU:** 4711386

## 🔗 Links Úteis

- **GitHub Desktop:** https://desktop.github.com/
- **Git Download:** https://git-scm.com/download/win
- **Spring Boot:** https://spring.io/projects/spring-boot
- **Maven:** https://maven.apache.org/

## ✅ Checklist Antes do Upload

- [ ] Todos os arquivos estão na pasta `api-tarefas`
- [ ] O arquivo `.gitignore` está presente
- [ ] O manual `MANUAL_EXECUCAO.md` está incluído
- [ ] A coleção do Postman está incluída
- [ ] O projeto compila sem erros
- [ ] Os testes funcionam corretamente

---

**Dica:** Use o GitHub Desktop para facilitar o processo! 🚀
