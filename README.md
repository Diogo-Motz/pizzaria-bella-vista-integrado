# Integração Backend e Frontend - Pizzaria Bella Vista

## Visão Geral

Este projeto consiste em uma aplicação completa da Pizzaria Bella Vista com backend e frontend integrados usando Spring Boot.

## Estrutura do Projeto

```
/home/ubuntu/upload/
├── backend/          # API REST (porta 8080)
├── frontend/         # Interface web (porta 8081)
└── README.md         # Este arquivo
```

## Tecnologias Utilizadas

- **Backend**: Spring Boot 2.7.18, Java 11, H2 Database
- **Frontend**: Spring Boot 2.7.18, Thymeleaf, HTML/CSS/JavaScript
- **Integração**: REST API com CORS configurado

## Como Executar

### 1. Executar o Backend (API)

```bash
cd backend
./mvnw clean install -DskipTests
java -jar target/*.jar
```

O backend estará disponível em: http://localhost:8080

### 2. Executar o Frontend (Interface Web)

```bash
cd frontend  
./mvnw clean install -DskipTests
java -jar target/*.jar
```

O frontend estará disponível em: http://localhost:8081

## Endpoints da API

### Backend (http://localhost:8080)

- `GET /my-delivery-api/foods` - Lista todos os pratos
- `GET /my-delivery-api/foods/{id}` - Detalhes de um prato
- `GET /my-delivery-api/restaurants` - Lista todos os restaurantes
- `GET /my-delivery-api/restaurants/{id}` - Detalhes de um restaurante
- `GET /my-delivery-api/users` - Lista todos os usuários
- `GET /my-delivery-api/users/{id}` - Detalhes de um usuário

### Frontend (http://localhost:8081)

- `/` - Página inicial
- `/cardapio` - Lista de pratos (consome API de foods)
- `/cardapio/{id}` - Detalhes do prato
- `/restaurantes` - Lista de restaurantes (consome API de restaurants)
- `/restaurantes/{id}` - Detalhes do restaurante
- `/usuarios` - Lista de usuários (consome API de users)
- `/usuarios/{id}` - Detalhes do usuário

## Configurações Realizadas

### Backend
- Configuração CORS para permitir requisições do frontend
- Banco de dados H2 em memória
- Endpoints REST funcionais
- Dependências Spring Boot configuradas

### Frontend
- Configuração para consumir API do backend local
- Porta alterada para 8081 para evitar conflito
- Templates Thymeleaf funcionais
- JavaScript para interatividade

### Integração
- Frontend configurado para consumir dados do backend
- CORS habilitado no backend
- Comunicação entre as aplicações funcionando perfeitamente

## Funcionalidades Testadas

✅ Backend rodando na porta 8080
✅ Frontend rodando na porta 8081  
✅ Página inicial carregando corretamente
✅ Cardápio exibindo dados da API
✅ Restaurantes exibindo dados da API
✅ Usuários exibindo dados da API
✅ Navegação entre páginas funcionando
✅ Design responsivo e interativo

## Dados de Exemplo

### Foods (Pratos)
- Marmita - R$ 19,90
- Combo Whopper - R$ 34,50
- Pizza de Calabresa - R$ 39,90
- Picanha Grill - R$ 36,90
- Costela Outback - R$ 60,50
- Xis Salada - R$ 23,00

### Restaurants (Restaurantes)
- Xis do Vini (4.5 estrelas)
- Sal & Pimenta (4.7 estrelas)
- Outback (4.8 estrelas)
- Santo Grill (4.9 estrelas)
- Pizza Hut (3.9 estrelas)
- Burguer King (3.5 estrelas)

### Users (Usuários)
- Gabriel Souza (gabriel@gmail.com)
- Diego Candido (diego@gmail.com)

## Observações Importantes

1. **Ordem de Execução**: Execute primeiro o backend, depois o frontend
2. **Portas**: Backend na 8080, Frontend na 8081
3. **Banco de Dados**: H2 em memória (dados são reinicializados a cada restart)
4. **CORS**: Configurado para permitir requisições de qualquer origem
5. **Java**: Requer Java 11 ou superior

## Próximos Passos

Para produção, considere:
- Configurar banco de dados persistente (PostgreSQL, MySQL)
- Implementar autenticação e autorização
- Adicionar testes unitários e de integração
- Configurar profiles para diferentes ambientes
- Implementar cache para melhor performance

