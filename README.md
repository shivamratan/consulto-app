# Consulto App

Consulto App is a modern Android application designed for doctor consultations, built with a focus on scalability, maintainability, and a premium user experience.

## Highlights

- Clean MVVM + Multi-Module Architecture
- Jetpack Compose + Material 3
- Offline-first data layer
- Firebase-powered authentication and notifications
- Automated CI/CD with GitHub Actions

## 🏗 Architecture

The project follows **Clean Architecture** principles combined with the **MVVM (Model-View-ViewModel)** pattern. This ensures that the business logic is decoupled from the UI and data sources, making the app easy to test and maintain.

## 🛠 Tech Stack

- **Android SDK** & **Kotlin** - Core development.
- **Jetpack Compose** - Modern declarative UI toolkit.
- **Material 3** - Latest design system for Android.
- **Jetpack Navigation** - Seamless navigation between screens.
- **Hilt** - Dependency injection for modular apps.
- **Room** - Robust local data persistence.
- **Coroutines & Flow** - Asynchronous programming and reactive data streams.
- **Clean MVVM Architecture** - Clear separation of concerns for testability and scalability.
- **Modularization** - Multi-module project structure for better isolation and build times.
- **Firebase Suite**:
    - **Firebase Authentication** - Secure user sign-in.
    - **Firebase Firestore** - Real-time NoSQL database.
    - **Firebase Analytics** - User behavior insights.
    - **Firebase Notification** - Engagement via push notifications.
- **CI/CD Pipeline** - Automated builds and deployments via GitHub Actions.
- **GitHub** - Version control and collaboration.

## 📦 Modularization

The app is structured into modules to improve maintainability:
- `:app` - Main application module containing feature implementations.
- `:auth` - Dedicated module for authentication logic and UI.
- `:core` - Shared utilities, components, and base classes.

## 🚀 Features

- **Dashboard:** Overview of health stats and upcoming appointments.
- **Doctor Discovery:** Find and filter doctors by specialty.
- **Chat:** Real-time messaging with doctors.
- **Notifications:** Stay updated with appointment reminders and messages.
- **Profile:** Manage user information and settings.

## ⚙️ Setup Instructions

1. **Clone the repository:**
   ```bash
   git clone https://github.com/your-username/ConsultoApp.git
   ```
2. **Android Studio Version:**
   Ensure you are using Android Studio Ladybug (2024.2.1) or higher to support the project's AGP and Kotlin configurations.
3. **Firebase Configuration:**
    - Create a project on the [Firebase Console](https://console.firebase.google.com/).
    - Download `google-services.json` and place it in the `app/` directory.
4. **Build:**
   Sync the project with Gradle files and run the application.