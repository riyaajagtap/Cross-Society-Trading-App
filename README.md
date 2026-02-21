# Cross Society Trading App

Cross Society Trading is an Android-based system designed to support **local businesses, retailers, and service providers within a town**.  
The platform connects **users, shop owners, and administrators** to enable transparent trading, local marketing, and doorstep services.

The goal of the project is to **digitize towns**, increase employment, and promote the *“Vocal for Local”* initiative.

---

## 📌 Project Overview

During lockdowns and restricted mobility, local retailers faced significant challenges in reaching customers. Existing e-commerce platforms largely focus on metropolitan areas and large vendors.

**Cross Society Trading App** addresses this gap by:
- Providing a town-centric digital marketplace
- Enabling local product and service discovery
- Promoting businesses through news and marketing videos
- Ensuring authenticity via admin verification

---

## 🧩 System Modules

The system consists of **three main Android modules**:

### 1️⃣ Admin Module (`AdminCST`)
- Verifies owners and service providers
- Manages town-level news and announcements
- Approves owner-uploaded news and marketing videos
- Allocates domestic helpers (“Genie” feature)
- Maintains system documents and agreements

### 2️⃣ Owner Module (`OwnerModuleCST`)
- Uploads and updates product listings
- Confirms or cancels user orders
- Uploads shop news (subject to admin approval)
- Publishes marketing videos
- Views order summaries (delivered / cancelled)

### 3️⃣ User Module (`CrossSocietyTrading`)
- Browses nearby shops based on location
- Orders products from multiple shops
- Tracks order summary and status
- Views town news and promotional videos
- Requests domestic helpers (Genie service)

---

## ✨ Key Features

- 📍 Location-based shop and service discovery
- 🛒 Multi-shop product ordering
- 🎥 Marketing via short promotional videos
- 📰 Multilingual town news updates
- 🧑‍🔧 Domestic helper (Genie) allocation
- 🔐 Verified owners and services (admin-controlled)
- ⚡ Real-time updates using Firebase

---

## 🛠️ Technology Stack

- **Platform:** Android
- **Language:** Java
- **Database:** Firebase Realtime Database
- **Architecture:** Modular Android apps
- **Algorithms Used:**  
  - K-Nearest Neighbors (KNN) for franchise area selection

---

## 📂 Repository Structure

```text
Cross-Society-Trading-App/
│
├── AdminCST/              # Admin module
├── CrossSocietyTrading/   # User module
├── OwnerModuleCST/        # Owner module
├── .gitignore
└── README.md
