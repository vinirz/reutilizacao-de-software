# 🏨 Sistema de Reserva de Hotéis

Sistema REST para gerenciamento de reservas de quartos de hotel, desenvolvido com **Spring Boot 3.x** e **Java 21**. O projeto demonstra a aplicação prática de **7 padrões de projeto** (Design Patterns) em um cenário real.

---

## 📐 Padrões de Projeto Utilizados

| Padrão | Pacote | Descrição |
|--------|--------|-----------|
| **Factory** | `com.hotel.patterns.factory` | Criação de quartos por tipo (Standard, Deluxe, Suíte) sem uso de switch/case, utilizando uma fábrica dedicada. |
| **Decorator** | `com.hotel.patterns.decorator` | Adição dinâmica de serviços extras à reserva (café da manhã, estacionamento, Wi-Fi premium) sem modificar a classe base. |
| **Observer** | `com.hotel.patterns.observer` | Notificações automáticas por e-mail e SMS ao confirmar ou cancelar uma reserva. |
| **Chain of Responsibility** | `com.hotel.patterns.chain` | Validações em cadeia (datas válidas, disponibilidade do quarto, pagamento aprovado) antes de confirmar a reserva. |
| **Adapter** | `com.hotel.patterns.adapter` | Integração com gateway de pagamento externo, adaptando a interface interna para a interface do serviço terceirizado. |
| **Facade** | `com.hotel.patterns.facade` | Ponto de entrada único e simplificado para todo o processo de reserva, ocultando a complexidade dos subsistemas. |
| **Strategy** | `com.hotel.service` | Estratégia de precificação dinâmica — preço normal para dias úteis e preço diferenciado para fins de semana e feriados. |

---

## 🛠️ Tecnologias

- **Java 21** — linguagem principal
- **Spring Boot 3.4.1** — framework backend
- **Spring Data JPA** — persistência de dados
- **H2 Database** — banco de dados em memória (desenvolvimento)
- **Bean Validation** — validação de dados de entrada
- **SpringDoc OpenAPI 2.7.0** — documentação interativa da API (Swagger UI)
- **Maven** — gerenciamento de dependências e build
- **Docker** — containerização da aplicação

---

## 🚀 Como Rodar

### Pré-requisitos

- Java 21+
- Maven 3.9+
- Docker e Docker Compose (opcional)

### Localmente com Maven

```bash
# Compilar o projeto
mvn clean package

# Rodar a aplicação
mvn spring-boot:run
```

A aplicação estará disponível em: [http://localhost:8080](http://localhost:8080)

### Com Docker

```bash
# Compilar o JAR antes de criar a imagem
mvn clean package -DskipTests

# Subir com Docker Compose
docker-compose up --build
```

---

## 📖 Documentação da API (Swagger UI)

Após iniciar a aplicação, acesse a documentação interativa:

🔗 **Swagger UI:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

🔗 **API Docs (JSON):** [http://localhost:8080/api-docs](http://localhost:8080/api-docs)

🔗 **Console H2:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console) (JDBC URL: `jdbc:h2:mem:hoteldb`)

---

## 📡 Endpoints da API

### Hotéis

#### Listar todos os hotéis

```bash
curl -X GET http://localhost:8080/api/hotels
```

#### Listar quartos de um hotel

```bash
curl -X GET http://localhost:8080/api/hotels/1/rooms
```

#### Consultar quartos disponíveis por período

```bash
curl -X GET "http://localhost:8080/api/hotels/1/rooms/available?checkIn=2026-07-01&checkOut=2026-07-05"
```

### Reservas

#### Criar uma nova reserva

```bash
curl -X POST http://localhost:8080/api/reservations \
  -H "Content-Type: application/json" \
  -d '{
    "hotelId": 1,
    "roomType": "DELUXE",
    "guestName": "João Silva",
    "guestEmail": "joao@email.com",
    "checkIn": "2026-07-01",
    "checkOut": "2026-07-05",
    "extras": ["BREAKFAST", "PARKING"],
    "paymentMethod": "CREDIT_CARD"
  }'
```

#### Consultar uma reserva pelo ID

```bash
curl -X GET http://localhost:8080/api/reservations/1
```

#### Cancelar uma reserva

```bash
curl -X DELETE http://localhost:8080/api/reservations/1
```

---

## 📁 Estrutura do Projeto

```
hotel-reservation/
├── pom.xml
├── Dockerfile
├── docker-compose.yml
├── README.md
└── src/
    ├── main/
    │   ├── java/com/hotel/
    │   │   ├── HotelApplication.java              # Classe principal do Spring Boot
    │   │   ├── config/
    │   │   │   └── SwaggerConfig.java             # Configuração do Swagger/OpenAPI
    │   │   ├── controller/
    │   │   │   ├── HotelController.java           # Endpoints de hotéis e quartos
    │   │   │   └── ReservationController.java     # Endpoints de reservas
    │   │   ├── model/
    │   │   │   ├── Hotel.java                     # Entidade JPA Hotel
    │   │   │   ├── Room.java                      # Entidade JPA Quarto
    │   │   │   ├── Reservation.java               # Entidade JPA Reserva
    │   │   │   └── RoomType.java                  # Enum: STANDARD, DELUXE, SUITE
    │   │   ├── dto/
    │   │   │   ├── ReservationRequest.java        # DTO de entrada para reserva
    │   │   │   └── ReservationResponse.java       # DTO de saída para reserva
    │   │   ├── patterns/
    │   │   │   ├── factory/
    │   │   │   │   ├── IRoomFactory.java           # Interface de fábrica de quartos
    │   │   │   │   ├── StandardRoomFactory.java   # Fábrica de quarto Standard
    │   │   │   │   ├── DeluxeRoomFactory.java     # Fábrica de quarto Deluxe
    │   │   │   │   ├── SuiteRoomFactory.java      # Fábrica de quarto Suite
    │   │   │   │   └── RoomFactoryProvider.java   # Provedor (sem switch, com Map)
    │   │   │   ├── decorator/
    │   │   │   │   ├── IReservationDecorator.java  # Interface de decoração
    │   │   │   │   ├── BaseReservation.java       # Classe base decorada
    │   │   │   │   ├── BreakfastDecorator.java    # Decorator: Café da manhã (+R$50)
    │   │   │   │   ├── ParkingDecorator.java      # Decorator: Estacionamento (+R$30)
    │   │   │   │   └── SpaDecorator.java          # Decorator: Spa (+R$80)
    │   │   │   ├── observer/
    │   │   │   │   ├── ReservationEvent.java      # Evento de reserva no Spring
    │   │   │   │   ├── ReservationEventPublisher.java # Publicador do evento
    │   │   │   │   ├── EmailNotificationListener.java # Listener de email
    │   │   │   │   └── SmsNotificationListener.java   # Listener de SMS
    │   │   │   ├── chain/
    │   │   │   │   ├── IValidationHandler.java     # Interface de handler de validação
    │   │   │   │   ├── AbstractValidationHandler.java # Handler abstrato da cadeia
    │   │   │   │   ├── DateValidationHandler.java # Validador de datas
    │   │   │   │   ├── RoomAvailabilityHandler.java # Validador de disponibilidade
    │   │   │   │   └── PaymentValidationHandler.java # Validador de método de pagamento
    │   │   │   ├── adapter/
    │   │   │   │   ├── ExternalPaymentGateway.java # Gateway de pagamento simulado
    │   │   │   │   ├── StripePaymentAdapter.java  # Adaptador para gateway externo
    │   │   │   │   └── IPaymentService.java        # Interface interna do adaptador
    │   │   │   ├── strategy/
    │   │   │   │   ├── IPricingStrategy.java       # Interface da estratégia de preço
    │   │   │   │   ├── RegularPricingStrategy.java # Preço regular (dias de semana)
    │   │   │   │   ├── WeekendPricingStrategy.java # Preço com acréscimo (+20% fins de semana)
    │   │   │   │   └── PricingStrategyFactory.java # Fábrica de seleção de estratégia
    │   │   │   └── facade/
    │   │   │       └── ReservationFacade.java     # Fachada orquestradora (Ponto de Entrada)
    │   │   ├── repository/
    │   │   │   ├── IHotelRepository.java           # Repositório de hotéis
    │   │   │   └── IReservationRepository.java     # Repositório de reservas
    │   │   ├── service/
    │   │   │   └── ReservationService.java        # Camada de serviço
    │   │   ├── exception/
    │   │   │   ├── HotelException.java            # Exceção geral do hotel
    │   │   │   ├── RoomNotAvailableException.java # Exceção de quarto indisponível
    │   │   │   └── GlobalExceptionHandler.java    # Tratamento global de erros
    │   │   └── init/
    │   │       └── DataInitializer.java           # Popula o banco H2 na inicialização
    │   └── resources/
    │       └── application.properties             # Configurações do H2, JPA, etc.
    └── test/
        └── java/com/hotel/
            ├── factory/RoomFactoryTest.java       # Teste da Factory
            ├── decorator/ReservationDecoratorTest.java # Teste do Decorator
            ├── chain/ValidationChainTest.java     # Teste da Chain
            └── facade/ReservationFacadeTest.java   # Teste da Facade (Mocks)
```

---

## 📝 Licença

Projeto acadêmico desenvolvido para a disciplina de Redes e Sistemas Distribuídos.
