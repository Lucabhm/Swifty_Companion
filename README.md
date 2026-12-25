# Swifty Companion 📱

Swifty Companion is a mobile application project designed to help you explore mobile development while interacting with the 42 API to retrieve and display student information. This project can be implemented for both iOS and Android using Kotlin Multiplatform Mobile (KMM), leveraging native UI components for each platform.

---

## Project Overview

The aim of Swifty Companion is to build a mobile app that retrieves information about 42 students using the 42 API. Users can view detailed student information, including skills, projects, and personal details, in a modern, responsive interface.

---

## Goals

By completing this project, you will gain experience in:

- Mobile programming with Kotlin Multiplatform Mobile (KMM)
- Using IDEs like Android Studio
- Working with native UI components for iOS and Android
- Consuming APIs, specifically the 42 API
- Handling authentication via OAuth2
- Designing responsive layouts across different screen sizes

---

## Technologies

- **Kotlin Multiplatform Mobile (KMM)** – shared logic between iOS and Android
- **SwiftUI / UIKit** – for iOS native UI components
- **Jetpack Compose / XML Layouts** – for Android native UI components
- **42 API** – for retrieving student data
- **OAuth2** – for authentication
- **Optional**: `.env` files for secure storage of API credentials

---

## Features

### Mandatory Features ✅

- At least two views:
  - Login/search view
  - User detail view
- Proper error handling (login not found, network errors, etc.)
- Display at least four user details, including:
  - Login
  - Email
  - Mobile
  - Level / Wallet / Location / Evaluations
  - Profile picture
- Display user skills with level and percentage
- Display projects, including failed ones
- Ability to navigate back to the first view
- Flexible layout techniques (layout constraints or modern layout system) to support different screen sizes
- OAuth2 login integration with 42 API (do not generate a new token per query)
- Respect data privacy by not exposing sensitive information

### Bonus Features 🌟

- Automatically refresh OAuth2 token on expiration to ensure the app continues functioning
- Bonus is only evaluated if mandatory features are implemented perfectly  
