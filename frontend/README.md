# Expense Management System — Frontend

Angular 17 frontend for the Expense Management System.

## Tech Stack

- Angular 17
- Angular Material
- RxJS
- SCSS
- TypeScript 5.4

## Prerequisites

- Node.js 18+
- npm 9+

## Project Structure

```
src/app/
├── core/           # Singleton services and core module
├── shared/         # Shared module and Material module
├── layout/         # Application shell (header, sidebar, footer)
├── pages/          # Feature pages
├── services/       # Application services
├── models/         # TypeScript interfaces and types
├── guards/         # Route guards
├── interceptors/   # HTTP interceptors
├── components/     # Reusable components
├── pipes/          # Custom pipes
├── directives/     # Custom directives
├── theme/          # SCSS theme, variables, and mixins
└── environments/   # Environment configuration
```

## Getting Started

### Install Dependencies

```bash
npm install
```

### Development Server

```bash
npm start
```

Navigate to `http://localhost:4200/`.

### Production Build

```bash
npm run build
```

## Configuration

Update API URL in environment files:

- `src/environments/environment.ts` — development
- `src/environments/environment.prod.ts` — production

## Code Style

- Constructor injection for services
- DTO pattern aligned with backend
- Feature modules organized under `pages/`
- Shared UI components in `shared/` and `components/`
