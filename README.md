# Sistema de Agendamento - Consultório de Nutrologia

Esse projeto foi desenvolvido como trabalho da disciplina de Programacao II. A ideia é criar um sistema onde pacientes possam agendar consultas com uma nutricionista de forma simples, sem precisar ligar ou ir presencialmente ao consultório.

## Sobre o Projeto

A Dra. Fernanda Nóbrega é nutricionista e atende de segunda a sexta, das 8h às 18h. Cada consulta dura 1 hora, então ela consegue atender até 10 pacientes por dia.

O sistema permite que:
- Pacientes vejam os horários disponíveis e agendem consultas
- A doutora visualize sua agenda e cancele consultas se necessário

## Equipe

- **Francisco Roberto Dias Lima Junior**
- **Carlos Yan de Oliveira Veras**

**Professor:** Antonio Marcos Alves Morais

**Empresa Parceira:** Fernanda Nóbrega LTDA

## Tecnologias Utilizadas

Escolhemos essas tecnologias porque são amplamente usadas no mercado:

- **Java 17** - Linguagem principal
- **Spring Boot 3.2** - Framework que facilita criar APIs REST
- **Spring Security + JWT** - Para fazer login e proteger rotas
- **SQLite** - Banco de dados simples em arquivo (não precisa instalar nada)
- **Maven** - Gerencia as dependências do projeto

## Como Rodar o Projeto

Primeiro, você precisa ter o Java 17 e o Maven instalados. Depois é só rodar:

```bash
mvn clean install
mvn spring-boot:run
```

O sistema vai iniciar em http://localhost:8080

## Como Usar

### Para Pacientes (não precisa de login)

**Ver horários disponíveis de um dia:**
```
GET http://localhost:8080/api/horarios-disponiveis?data=2025-01-20
```

**Agendar uma consulta:**
```
POST http://localhost:8080/api/consultas

{
    "nomePaciente": "João Silva",
    "telefone": "(85) 99999-9999",
    "email": "joao@email.com",
    "tipo": "PARTICULAR",
    "data": "2025-01-20",
    "horario": "09:00"
}
```
O tipo pode ser "PARTICULAR" ou "PLANO".

### Para a Nutricionista (precisa de login)

**Primeiro, cadastrar no sistema:**
```
POST http://localhost:8080/api/nutrologo/cadastro

{
    "nome": "Dra. Fernanda Nóbrega",
    "email": "fernanda@nutrologia.com",
    "senha": "123456",
    "crm": "12345-CE"
}
```

**Fazer login (retorna um token):**
```
POST http://localhost:8080/api/nutrologo/login

{
    "email": "fernanda@nutrologia.com",
    "senha": "123456"
}
```

**Ver todas as consultas agendadas:**
```
GET http://localhost:8080/api/nutrologo/agenda
Authorization: Bearer {token_recebido_no_login}
```

**Ver consultas de um dia específico:**
```
GET http://localhost:8080/api/nutrologo/agenda/2025-01-20
Authorization: Bearer {token_recebido_no_login}
```

**Cancelar uma consulta:**
```
DELETE http://localhost:8080/api/consultas/1
Authorization: Bearer {token_recebido_no_login}
```

## Regras do Sistema

- Atendimento só em dias úteis (segunda a sexta)
- Horário: 8h às 18h
- Cada consulta dura 1 hora
- Só pode agendar em horas cheias (8:00, 9:00, 10:00...)
- Não permite dois agendamentos no mesmo horário
- Só a nutricionista logada pode cancelar consultas
