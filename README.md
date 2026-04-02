# Money Manager — Project Summary

**Name:** Money Manager — full-stack personal finance app

- **Stack:** Backend: Spring Boot (Java 21, Maven). Frontend: React + Vite, Tailwind, Recharts.
- **Purpose:** Track incomes, expenses and categories; provide dashboard analytics and basic auth (JWT).

**Repository layout**
- **Backend:** `moneymanager/` — Spring Boot app. Entry: `MoneymanagerApplication.java`.
- **Frontend:** `moneymanagerwebapp/` — React (Vite) client. Entry: `src/main.jsx`.

**Backend (high level)**
- **Build:** Maven (`moneymanager/pom.xml`) — Spring Boot 3.5.3, Java 21; dependencies: Spring Web, Data JPA, Security, Mail, Lombok, JJWT, Apache POI, MySQL/Postgres drivers.
- **Packages:**
  - `controller` — REST endpoints for auth, incomes, expenses, categories.
  - `service` — business logic.
  - `repository` — Spring Data JPA interfaces.
  - `entity` / `dto` — JPA entities and data transfer objects.
  - `security` — JWT configuration and filters.
  - `config` / `util` — app config and helpers.
- **Config files:** `src/main/resources/application.properties` and `application-prod.properties` (DB, mail, JWT settings).

**Frontend (high level)**
- **Tooling:** Vite + React. Scripts in `moneymanagerwebapp/package.json`: `dev`, `build`, `preview`.
- **Structure:**
  - `src/pages/` — `Home`, `Income`, `Expense`, `Category`, `Login`, `Signup`, `LandingPage`.
  - `src/components/` — forms, lists, charts (`CustomLineChart`, `CustomPieChart`), UI components (Header, Sidebar, Modal).
  - `src/context/AppContext.jsx` — global state provider.
  - `src/util/apiEndpoints.js` & `axiosConfig.jsx` — API base URL and Axios setup.
- **Notes:** Uses `recharts` for charts, `emoji-picker-react` for icons, Tailwind utilities in project.

**How to run (quick)**

- Backend (Windows example):

```powershell
cd "moneymanager"
".\mvnw.cmd" spring-boot:run
```

Or build jar and run:

```powershell
cd "moneymanager"
".\mvnw.cmd" package
java -jar target\moneymanager-0.0.1-SNAPSHOT.jar
```

- Frontend (dev server):

```bash
cd moneymanagerwebapp
npm install
npm run dev
```

For production preview:

```bash
npm run build
npm run preview
```

**Important setup notes**
- Database: configure DB connection in `moneymanager/src/main/resources/application.properties` (MySQL or Postgres). Ensure the driver and credentials match.
- API base URL: update `moneymanagerwebapp/src/util/apiEndpoints.js` to point to the running backend (host/port).
- Auth: backend uses JWT. Create or seed a user via DB or use the signup endpoint in the frontend.
- Email: Java Mail is included — set mail properties if you intend to use password/email features.

**Helpful files**
- `moneymanager/HELP.md` — backend references and guides.
- `moneymanagerwebapp/README.md` — frontend template notes.

If you want, I can:
- create this as `README.md` in either project root, or commit it to the repo.
- add brief example `.env` / `application.properties` templates for quick setup.
