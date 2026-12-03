Working Application Demo:https://drive.google.com/file/d/1OYhuaYyW-GrcxaMSeaIxbjYBuHR3Y-Y3/view?usp=drive_link
Project Presentation:https://drive.google.com/file/d/1d66Mbotm8V-8CUXyGvbblhOlFpKSepPk/view?usp=drive_link

# FindBack — Lost & Found Management System

FindBack is an organization-based full-stack web application designed to simplify the reporting, tracking, verification, claiming and recovery of lost and found belongings.

The platform provides dedicated interfaces for organization administrators and members, enabling a structured and transparent item recovery process.

## Key Features

### Organization Management
- Organization registration and unique organization codes
- Organization-based member registration
- Role-based access control
- Dedicated administrator and member dashboards

### Member Features
- Report lost and found items
- Search and browse available items
- Submit ownership claims
- Track reported items and claim requests
- View personal activity and item status
- Receive login acknowledgment emails when email service is configured

### Administrator Features
- Monitor organization-level dashboard statistics
- Manage reported items
- Verify found items
- Review and approve or reject claims
- Manage item handovers and returns
- Monitor item status history

## Technology Stack

| Component | Technology |
|---|---|
| Frontend | HTML5, CSS3, JavaScript |
| Backend | Java 21, Java Servlets |
| Architecture | MVC, DAO, Service Layer |
| Database Connectivity | JDBC |
| Local Database | MySQL |
| Cloud Database | TiDB Cloud |
| Authentication | BCrypt, Session Management |
| Email Service | JavaMail, SMTP |
| Application Server | Apache Tomcat 9 |
| Deployment | Docker, Render |
| Development Tools | Eclipse IDE, Visual Studio Code |
| Version Control | Git, GitHub |

## Application Architecture


Frontend (HTML, CSS, JavaScript)
              |
        HTTP Requests
              |
      Servlet Controllers
              |
         Service Layer
              |
     Service Implementation
              |
           DAO Layer
              |
    Reusable JDBC Connection
              |
       MySQL / TiDB Cloud


The application follows a layered MVC architecture to separate presentation, request handling, business logic and database operations.

## Database Architecture

FindBack uses three logically separated databases.

| Database | Tables |
|---|---|
| findback_user_db | organizations, users, sessions |
| findback_item_db | items, item_status_history |
| findback_claim_db | claims, returns |

This separation provides modular organization of authentication, item management and claim processing data.

## Item Recovery Workflow


Report Lost / Found Item
          |
    Item Verification
          |
     Available Item
          |
     Ownership Claim
          |
      Admin Review
          |
     Claim Approval
          |
     Item Handover
          |
    Return Completion


## Project Structure


FindBack/
├── Backend/
│   └── src/main/
│       ├── java/
│       │   ├── Controller/
│       │   ├── Data_Layer/
│       │   ├── Model_Layer/
│       │   ├── Service_Layer/
│       │   └── Service_Implementation/
│       └── webapp/
│           └── WEB-INF/
│               └── lib/
├── Frontend/
│   ├── css/
│   ├── js/
│   └── HTML pages
├── database/
│   ├── schema.sql
│   └── demo_data.sql
├── FindBack.war
├── Dockerfile
├── .gitignore
└── README.md


## Environment Variables

Configure the following environment variables before running the application.

| Variable | Description |
|---|---|
| DB_HOST | Database server hostname |
| DB_PORT | Database server port |
| DB_USER | Database username |
| DB_PASSWORD | Database password |
| MAIL_USERNAME | Optional email account |
| MAIL_PASSWORD | Optional email application password |
| FRONTEND_ORIGIN | Optional additional allowed frontend origin |

Database and email credentials must never be committed to the repository.

## Local Installation

### 1. Clone the Repository


git clone https://github.com/Poojithareddyyy/Findback.git
cd Findback


### 2. Configure the Database

- Install MySQL or configure a TiDB Cloud instance.
- Execute `database/schema.sql` on a fresh compatible database server.
- Optionally execute `database/demo_data.sql` once to populate demonstration records.
- Configure the required database environment variables.

### 3. Run the Backend

- Import the Backend project into Eclipse IDE for Enterprise Java and Web Developers.
- Configure Java 21 and Apache Tomcat 9.
- Configure environment variables in the Tomcat launch configuration.
- Deploy the application using the `/FindBack` context path.
- Start the Tomcat server on port 8080.

### 4. Run the Frontend

- Open the Frontend folder in Visual Studio Code.
- Start the application using Live Server on port 5500 or 5501.
- The frontend automatically selects the local or deployed backend API URL.

## Docker Deployment

The Docker configuration packages the frontend and backend into a single Tomcat-based container.


docker build -t findback .



docker run --env-file .env -p 8080:8080 findback


Create a private `.env` file containing the required environment variables before running the container.

The frontend is served at the root context, while backend endpoints are available under `/FindBack`.

## Cloud Deployment

- Application hosting: Render
- Database hosting: TiDB Cloud
- Container runtime: Apache Tomcat 9 with Java 21
- Database communication: TLS with server identity verification

Deployment configuration is prepared. The live application URL will be added after successful deployment and testing.

Email functionality requires a hosting environment that supports the configured SMTP connection.

## Security Considerations

- BCrypt password hashing
- Role-based access control
- Session-based authentication
- Environment-based credential configuration
- Restricted CORS configuration
- TLS-enabled cloud database connectivity
- Database name validation

## Future Enhancements

- Image-based item matching
- Intelligent lost and found recommendations
- Real-time notifications
- QR-based item verification
- Advanced analytics and reporting

## Author

**Lakshmi Poojitha Reddy Aanam**

Java Full Stack Developer

GitHub: https://github.com/Poojithareddyyy

---

FindBack — Making lost belongings easier to find and return through technology.