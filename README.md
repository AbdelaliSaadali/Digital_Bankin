# Digital Banking AI - Full Stack Application

A comprehensive Spring Boot + Angular banking management application with AI-powered RAG chatbot and Telegram integration.

## Features

- **Customer Management**: Create, update, delete, and search bank customers
- **Bank Accounts**: Current accounts (with overdraft) and Saving accounts (with interest rates)
- **Operations**: Debit, credit, transfer with audit trail
- **Dashboard**: Real-time statistics with interactive charts
- **Authentication**: JWT-based security with role-based access control (ADMIN, USER, MANAGER)
- **AI Chatbot**: RAG-powered assistant for banking FAQs integrated with Telegram
- **Swagger UI**: Complete API documentation
- **Production-Ready**: BigDecimal for money, transactional operations, comprehensive error handling

## Architecture

```
Digital_Bankin/
├── backend/                    # Spring Boot 3.x application
│   ├── pom.xml
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/ma/abdelali/digitalbanking/
│   │   │   └── resources/
│   │   └── test/
│   ├── README.md
│   └── Dockerfile
├── frontend/                   # Angular 18+ application
│   ├── package.json
│   ├── angular.json
│   ├── src/app/
│   ├── README.md
│   └── Dockerfile
├── docs/                       # Documentation
│   ├── architecture.md
│   ├── api.md
│   ├── security.md
│   ├── chatbot-rag.md
│   └── rag-bank-knowledge.md
├── docker-compose.yml
├── .gitignore
├── .env.example
└── README.md
```

## Technology Stack

### Backend
- **Java 21** with Spring Boot 3.x
- **Spring Data JPA** for database operations
- **Spring Security** with JWT authentication
- **MySQL** (default) with H2 for development
- **OpenAI API** for AI chatbot
- **Telegram Bot API** for messaging
- **Springdoc OpenAPI** for Swagger UI
- **Maven** as build tool
- **JUnit 5, Mockito, TestContainers** for testing

### Frontend
- **Angular 18+** with TypeScript
- **RxJS** for reactive programming
- **Bootstrap/Angular Material** for UI
- **ChartJS** for dashboard visualizations
- **Reactive Forms** for form handling
- **JWT interceptor** for authentication

## Quick Start

### Prerequisites
- Java 21+
- Node.js 18+
- MySQL 8.0+
- npm or yarn
- Docker (optional)

### 1. Clone Repository
```bash
git clone https://github.com/AbdelaliSaadali/Digital_Bankin.git
cd Digital_Bankin
```

### 2. Environment Setup
```bash
# Copy environment example
cp .env.example .env

# Edit .env with your configuration
# - MySQL credentials
# - JWT secret (generate: openssl rand -base64 32)
# - OpenAI API key (from https://platform.openai.com/api-keys)
# - Telegram bot token (from BotFather)
```

### 3. Backend Setup
```bash
cd backend

# Install dependencies and build
mvn clean install

# Run development server (H2 in-memory DB)
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"

# Or with MySQL
mvn spring-boot:run
```

Backend runs on: **http://localhost:8085**
Swagger UI: **http://localhost:8085/swagger-ui/index.html**

### 4. Frontend Setup
```bash
cd frontend

# Install dependencies
npm install

# Development server
npm start
# or
ng serve
```

Frontend runs on: **http://localhost:4200**

### 5. Database Setup

#### Option A: Docker Compose (Recommended)
```bash
docker-compose up -d
# Starts MySQL automatically
```

#### Option B: Manual MySQL
```sql
CREATE DATABASE digital_bank CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'bank_user'@'localhost' IDENTIFIED BY 'secure_password';
GRANT ALL PRIVILEGES ON digital_bank.* TO 'bank_user'@'localhost';
FLUSH PRIVILEGES;
```

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT token
- `POST /api/auth/change-password` - Change password

### Customers
- `GET /api/customers` - List all customers
- `GET /api/customers/search?keyword=name&page=0&size=10` - Search customers
- `GET /api/customers/{id}` - Get customer details
- `POST /api/customers` - Create customer
- `PUT /api/customers/{id}` - Update customer
- `DELETE /api/customers/{id}` - Delete customer
- `GET /api/customers/{id}/accounts` - Get customer's accounts

### Bank Accounts
- `GET /api/accounts` - List all accounts
- `GET /api/accounts/search?keyword=&page=0&size=10` - Search accounts
- `GET /api/accounts/{accountId}` - Get account details
- `POST /api/accounts/current` - Create current account
- `POST /api/accounts/saving` - Create saving account
- `GET /api/accounts/{accountId}/operations` - Get operation history
- `GET /api/accounts/{accountId}/pageOperations?page=0&size=5` - Paginated history
- `POST /api/accounts/debit` - Debit operation
- `POST /api/accounts/credit` - Credit operation
- `POST /api/accounts/transfer` - Transfer between accounts

### Dashboard
- `GET /api/dashboard/stats` - Overall statistics
- `GET /api/dashboard/monthly-operations` - Monthly operation stats
- `GET /api/dashboard/account-types` - Statistics by account type
- `GET /api/dashboard/account-statuses` - Statistics by account status

### AI Chatbot
- `POST /api/chat` - Send message to chatbot

### Users (Admin only)
- `GET /api/users` - List all users
- `POST /api/users` - Create user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

Full API docs available at Swagger UI.

## Default Credentials (Dev Profile Only)

```
Username: admin
Password: admin123
Role: ADMIN
```

**Sample Users** (created automatically in dev):
- Hassan, Imane, Mohamed (regular users)
- Each with 1 current account and 1 saving account
- Random credit/debit operations for testing

## Security

- **Passwords**: Encrypted with BCrypt
- **JWT Tokens**: Configurable expiration
- **CORS**: Enabled for `http://localhost:4200` (dev)
- **Secrets**: Never hardcoded - use environment variables
- **SQL Injection**: Protected via JPA with parameterized queries
- **CSRF**: Stateless JWT (no session cookies)
- **Role-Based Access Control**: ADMIN, USER, MANAGER

See [docs/security.md](docs/security.md) for detailed security information.

## AI Chatbot & RAG

The application includes an AI-powered chatbot that:
- Uses OpenAI API for intelligent responses
- Implements RAG (Retrieval-Augmented Generation) for banking documentation
- Integrates with Telegram for messaging
- Provides FAQ answers about the banking application

See [docs/chatbot-rag.md](docs/chatbot-rag.md) for detailed setup.

## Testing

### Backend Tests
```bash
cd backend

# Run all tests
mvn test

# Run with coverage
mvn test jacoco:report

# Run specific test class
mvn test -Dtest=CustomerServiceTest
```

Test coverage includes:
- Repository tests
- Service business logic tests
- Controller integration tests
- Security/authentication tests
- ChatBot service tests

### Frontend Tests
```bash
cd frontend

# Run unit tests
npm test
# or
ng test

# Run e2e tests
npm run e2e
# or
ng e2e

# Coverage
ng test --code-coverage
```

## Running with Docker

```bash
# Build images
docker-compose build

# Start all services
docker-compose up -d

# View logs
docker-compose logs -f backend

# Stop services
docker-compose down
```

Services:
- **MySQL**: `localhost:3306`
- **Backend**: `localhost:8085`
- **Frontend**: `localhost:4200`

## Building for Production

### Backend
```bash
cd backend
mvn clean package -DskipTests -Pprod
# Creates: target/digital-banking-app.jar
```

### Frontend
```bash
cd frontend
npm run build
# Creates: dist/frontend/
```

## Documentation

- [Architecture Design](docs/architecture.md) - System design and layering
- [API Reference](docs/api.md) - Complete endpoint documentation
- [Security Guide](docs/security.md) - JWT, roles, secret management
- [Chatbot & RAG](docs/chatbot-rag.md) - AI assistant setup and usage

## Project Status

- ✅ Backend: Complete with all entities, services, controllers
- ✅ Frontend: Complete with all pages and components
- ✅ Authentication: JWT-based security
- ✅ Tests: Unit and integration tests
- ✅ Documentation: Comprehensive docs
- ✅ Docker: Docker Compose setup
- ✅ AI Chatbot: RAG implementation
- ✅ Telegram Integration: Bot messaging

## Known Limitations

- RAG vector store: In-memory (for production, use PostgreSQL pgvector)
- Telegram bot: FAQ-only (no private data exposure)
- File uploads: Not implemented (can be added)
- Advanced reporting: Basic dashboard (can be extended)

## Future Enhancements

- [ ] Multi-language support
- [ ] Advanced reporting and analytics
- [ ] Mobile app (React Native)
- [ ] Payment gateway integration
- [ ] Loan/Credit management
- [ ] Advanced user permissions
- [ ] Audit log export
- [ ] GraphQL API

## Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Open Pull Request

## Security Notice

⚠️ **IMPORTANT**: 
- Never commit `.env` file with real secrets
- Use environment variables for all sensitive data
- Change default admin credentials in production
- Use HTTPS in production
- Regularly update dependencies
- Rotate JWT secrets periodically

## Troubleshooting

### MySQL Connection Error
```
Check your .env file:
- DB_URL should point to correct host/port
- DB_USERNAME and DB_PASSWORD must match database credentials
- For Docker: use 'mysql' as hostname, not 'localhost'
```

### JWT Token Expired
```
Tokens have 24-hour expiration by default.
Login again to get a new token.
```

### CORS Error on Frontend
```
Verify backend is running on http://localhost:8085
Check application.yml CORS configuration
Frontend should connect to http://localhost:8085 (not localhost:8080)
```

### Telegram Bot Not Responding
```
1. Check TELEGRAM_BOT_TOKEN in .env is correct
2. Verify backend is running
3. Telegram bot polling service should be started
4. Check backend logs: docker-compose logs backend
```

## Performance Optimization

- Database indexes on frequently queried columns (email, username, account status)
- Pagination for large result sets (default 10 per page)
- JWT caching and lazy loading where applicable
- Lazy loading of account operations
- Frontend lazy module loading
- Production profile uses MySQL (H2 is dev-only)

## License

This project is licensed under the MIT License - see LICENSE file for details.

## Support

For issues, questions, or suggestions, please open an issue on GitHub:
https://github.com/AbdelaliSaadali/Digital_Bankin/issues

## Authors

- Abdelali Saadali - Initial implementation

## Acknowledgments

- Mohamed Youssfi - Digital Banking course inspiration
- Spring Security & Angular community
- OpenAI for AI integration capabilities
