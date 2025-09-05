# Pizzaria Bella Vista - Frontend com Thymeleaf

Este projeto é uma aplicação web completa de uma pizzaria desenvolvida com Spring Boot e Thymeleaf, que consome APIs REST para exibir informações sobre alimentos, restaurantes e usuários.

## 🍕 Funcionalidades

- **Página Inicial**: Apresentação da pizzaria com design atrativo
- **Cardápio**: Listagem de todos os pratos disponíveis com detalhes
- **Restaurantes**: Visualização de todas as unidades da pizzaria
- **Usuários**: Gerenciamento e visualização de clientes
- **Páginas de Detalhes**: Informações completas sobre pratos, restaurantes e usuários
- **Design Responsivo**: Interface adaptável para desktop e mobile
- **Integração com APIs**: Consumo de dados em tempo real do backend

## 🛠️ Tecnologias Utilizadas

- **Java 11**
- **Spring Boot 2.7.18**
- **Thymeleaf** (Template Engine)
- **Spring Web** (REST Client)
- **HTML5 & CSS3**
- **JavaScript**
- **Font Awesome** (Ícones)
- **Maven** (Gerenciamento de dependências)

## 📋 Pré-requisitos

- Java 11 ou superior
- Maven 3.6 ou superior
- API externa funcionando (configurada no application.properties)

## 🚀 Como Executar

### 1. Clone ou extraia o projeto
```bash
# Se estiver usando Git
git clone <url-do-repositorio>
cd consumo-api-Spring

# Ou extraia o arquivo ZIP fornecido
```

### 2. Configure a API externa
Edite o arquivo `src/main/resources/application.properties` e configure a URL da API:

```properties
# URL base da API externa que fornece os dados
api.delivery.base-url=https://sua-api-externa.com/api

# Configurações do servidor
server.port=8080
```

### 3. Compile e execute o projeto
```bash
# Dar permissão de execução ao Maven Wrapper (Linux/Mac)
chmod +x mvnw

# Compilar o projeto
./mvnw clean compile

# Executar a aplicação
./mvnw spring-boot:run
```

### 4. Acesse a aplicação
Abra seu navegador e acesse: `http://localhost:8080`

## 📁 Estrutura do Projeto

```
src/
├── main/
│   ├── java/
│   │   └── com/consumo/api/
│   │       ├── controller/
│   │       │   ├── DeliveryController.java    # API REST endpoints
│   │       │   └── WebController.java         # Controlador web Thymeleaf
│   │       ├── dto/
│   │       │   ├── FoodDTO.java              # Modelo de dados para alimentos
│   │       │   ├── RestaurantDTO.java        # Modelo de dados para restaurantes
│   │       │   └── UserDTO.java              # Modelo de dados para usuários
│   │       ├── service/
│   │       │   └── DeliveryService.java      # Serviço para consumir APIs
│   │       └── ApiApplication.java           # Classe principal
│   └── resources/
│       ├── static/
│       │   ├── css/
│       │   │   └── style.css                 # Estilos CSS
│       │   └── js/
│       │       └── script.js                 # JavaScript
│       ├── templates/
│       │   ├── layout.html                   # Layout base
│       │   ├── index.html                    # Página inicial
│       │   ├── cardapio.html                 # Página do cardápio
│       │   ├── food-detail.html              # Detalhes do prato
│       │   ├── restaurantes.html             # Página de restaurantes
│       │   ├── restaurant-detail.html        # Detalhes do restaurante
│       │   ├── usuarios.html                 # Página de usuários
│       │   └── user-detail.html              # Detalhes do usuário
│       └── application.properties            # Configurações
```

## 🌐 Rotas Disponíveis

### Páginas Web (Thymeleaf)
- `GET /` - Página inicial
- `GET /cardapio` - Lista de pratos
- `GET /cardapio/{id}` - Detalhes de um prato
- `GET /restaurantes` - Lista de restaurantes
- `GET /restaurantes/{id}` - Detalhes de um restaurante
- `GET /usuarios` - Lista de usuários
- `GET /usuarios/{id}` - Detalhes de um usuário

### APIs REST (JSON)
- `GET /my-delivery-api/foods` - Lista de alimentos
- `GET /my-delivery-api/foods/{id}` - Alimento por ID
- `GET /my-delivery-api/restaurants` - Lista de restaurantes
- `GET /my-delivery-api/restaurants/{id}` - Restaurante por ID
- `GET /my-delivery-api/users` - Lista de usuários
- `GET /my-delivery-api/users/{id}` - Usuário por ID

## 🎨 Características do Design

- **Tema de Pizzaria**: Cores quentes (vermelho, laranja) e imagens temáticas
- **Layout Responsivo**: Adaptável para diferentes tamanhos de tela
- **Navegação Intuitiva**: Menu superior com links para todas as seções
- **Cards Informativos**: Apresentação organizada dos dados
- **Imagens do Unsplash**: Imagens de alta qualidade via links externos
- **Ícones Font Awesome**: Interface moderna e profissional

## 🔧 Configurações Importantes

### application.properties
```properties
# URL da API externa (OBRIGATÓRIO configurar)
api.delivery.base-url=https://sua-api-externa.com/api

# Porta do servidor
server.port=8080

# Configurações do Thymeleaf (opcionais)
spring.thymeleaf.cache=false
spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html
```

## 🐛 Solução de Problemas

### Erro de Compilação
- Verifique se está usando Java 11 ou superior
- Execute `./mvnw clean` para limpar o cache do Maven

### Erro de Conexão com API
- Verifique se a URL da API está correta no `application.properties`
- Certifique-se de que a API externa está funcionando
- Verifique se não há problemas de CORS

### Páginas não carregam
- Verifique se a aplicação está rodando na porta 8080
- Limpe o cache do navegador
- Verifique os logs da aplicação no terminal

## 📝 Notas de Desenvolvimento

- O projeto usa Spring Boot 2.7.18 para compatibilidade com Java 11
- As imagens são carregadas via URLs do Unsplash para evitar arquivos locais
- O design é totalmente responsivo usando CSS Grid e Flexbox
- Todos os templates Thymeleaf seguem o padrão de layout base
- Os dados são consumidos em tempo real das APIs configuradas

## 🤝 Contribuição

Para contribuir com o projeto:
1. Faça um fork do repositório
2. Crie uma branch para sua feature
3. Commit suas mudanças
4. Faça um push para a branch
5. Abra um Pull Request

## 📄 Licença

Este projeto é de uso educacional e demonstrativo.

---

**Desenvolvido com ❤️ para demonstrar integração entre Spring Boot e Thymeleaf**

