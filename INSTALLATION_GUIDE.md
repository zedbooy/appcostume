# Costume Rental Application - Complete Setup Guide

## Overview
This is a simple costume rental management application with:
- **Backend**: Laravel 10.x + MySQL
- **Frontend**: Android (Java) with Material Design
- **Architecture**: RESTful API, MVC pattern, RecyclerView with Adapter

---

## Part 1: Laravel Backend Setup

### Prerequisites
- PHP 8.1 or higher
- Composer
- MySQL 5.7 or higher
- XAMPP or similar (for local MySQL server)

### Step-by-Step Installation

#### 1. Install Laravel (if not already installed)
```bash
composer global require laravel/installer
```

#### 2. Create Laravel Project
```bash
cd d:\4thyearEmsi\appcostume\backend
composer create-project laravel/laravel .
```

#### 3. Copy the provided files
Copy all the files from the `backend` folder to your Laravel project:
- `app/Models/Costume.php`
- `app/Http/Controllers/CostumeController.php`
- `database/migrations/2025_11_30_000001_create_costumes_table.php`
- `database/migrations/2025_11_30_000002_create_users_table.php`
- `database/seeders/CostumeSeeder.php`
- `database/seeders/DatabaseSeeder.php`
- `routes/api.php`

#### 4. Configure Database
Edit `.env` file:
```env
DB_CONNECTION=mysql
DB_HOST=127.0.0.1
DB_PORT=3306
DB_DATABASE=costume_rental
DB_USERNAME=root
DB_PASSWORD=
```

#### 5. Create Database
Open MySQL (via XAMPP or command line):
```sql
CREATE DATABASE costume_rental;
```

#### 6. Run Migrations and Seeders
```bash
php artisan migrate
php artisan db:seed
```

#### 7. Start Laravel Server
```bash
php artisan serve
```

The API will be available at: `http://127.0.0.1:8000`

#### 8. Test API Endpoints
Test with browser or Postman:
- GET `http://127.0.0.1:8000/api/costumes` - Should return list of costumes

---

## Part 2: Android Application Setup

### Prerequisites
- Android Studio (latest version)
- JDK 8 or higher
- Android SDK (API 24 or higher)

### Step-by-Step Installation

#### 1. Open Project in Android Studio
- Open Android Studio
- Click "Open an Existing Project"
- Navigate to `d:\4thyearEmsi\appcostume`
- Click OK

#### 2. Sync Gradle
- Android Studio will automatically sync Gradle
- Wait for dependencies to download
- If prompted, update Gradle plugin

#### 3. Configure API URL
Open `ApiClient.java` and update the BASE_URL:

**For Android Emulator:**
```java
private static final String BASE_URL = "http://10.0.2.2:8000/api/";
```

**For Real Device (on same WiFi):**
1. Find your computer's IP address:
   - Windows: Open CMD and type `ipconfig`
   - Look for "IPv4 Address" (e.g., 192.168.1.100)
2. Update BASE_URL:
```java
private static final String BASE_URL = "http://192.168.1.100:8000/api/";
```

#### 4. Build and Run
- Connect Android device or start emulator
- Click "Run" button (green play icon)
- Select device
- Wait for app to install and launch

---

## Application Features

### 1. View Costumes (MainActivity)
- Displays all costumes in a RecyclerView
- Shows costume image, name, price, size, and availability
- Click on any costume to view details

### 2. Add Costume (AddCostumeActivity)
- Click the floating action button (+) on main screen
- Fill in costume details:
  - Name (required)
  - Description
  - Price (required)
  - Size (S, M, L, XL)
  - Image URL
  - Available checkbox
- Click "Save" to create

### 3. View Costume Details (CostumeDetailActivity)
- Click on any costume from the list
- View full details with large image
- Edit or Delete buttons available

### 4. Edit Costume
- Click "Edit" button on detail screen
- Modify any fields
- Click "Save" to update

### 5. Delete Costume
- Click "Delete" button on detail screen
- Confirm deletion in dialog
- Costume will be removed from database

---

## Educational Concepts Demonstrated

### 1. UI & Resources
✅ **Layout Managers**: ConstraintLayout, LinearLayout, ScrollView
✅ **Resources**: strings.xml, colors.xml, drawable
✅ **Internationalization**: English and French translations (values-fr)

### 2. Navigation & Data Passing
✅ **Explicit Intents**: Navigate between activities
✅ **Passing Data**: Using `putExtra()` and `getExtras()`
✅ **Activity Results**: Using `startActivityForResult()` and `onActivityResult()`

### 3. Data Persistence
✅ **API Integration**: RESTful API calls with Retrofit
✅ **MySQL Database**: Laravel backend with migrations
✅ **CRUD Operations**: Create, Read, Update, Delete

### 4. Advanced Lists
✅ **RecyclerView**: Modern list implementation
✅ **Adapter Pattern**: CostumeAdapter with ViewHolder
✅ **Custom Rows**: CardView with custom layout

### 5. Permissions
✅ **Manifest Permissions**: INTERNET permission
✅ **Network State**: ACCESS_NETWORK_STATE

---

## Project Structure

### Backend (Laravel)
```
backend/
├── app/
│   ├── Http/Controllers/
│   │   └── CostumeController.php
│   └── Models/
│       └── Costume.php
├── database/
│   ├── migrations/
│   │   ├── 2025_11_30_000001_create_costumes_table.php
│   │   └── 2025_11_30_000002_create_users_table.php
│   └── seeders/
│       ├── CostumeSeeder.php
│       └── DatabaseSeeder.php
└── routes/
    └── api.php
```

### Android
```
app/
├── src/main/
│   ├── java/com/example/costumerental/
│   │   ├── activities/
│   │   │   ├── MainActivity.java
│   │   │   └── AddCostumeActivity.java
│   │   ├── adapters/
│   │   │   └── CostumeAdapter.java
│   │   ├── api/
│   │   │   ├── ApiClient.java
│   │   │   └── CostumeApi.java
│   │   ├── model/
│   │   │   ├── CostumeModel.java
│   │   │   └── User.java
│   │   └── CostumeDetailActivity.java
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_main.xml
│   │   │   ├── activity_add_costume.xml
│   │   │   ├── activity_costume_detail.xml
│   │   │   └── item_costume.xml
│   │   ├── values/
│   │   │   ├── strings.xml
│   │   │   └── colors.xml
│   │   └── values-fr/
│   │       └── strings.xml
│   └── AndroidManifest.xml
└── build.gradle
```

---

## Troubleshooting

### Laravel Issues

**Error: "SQLSTATE[HY000] [1049] Unknown database"**
- Solution: Create the database manually in MySQL

**Error: "Class 'Costume' not found"**
- Solution: Run `composer dump-autoload`

**Port 8000 already in use**
- Solution: Use different port: `php artisan serve --port=8001`

### Android Issues

**Error: "Unable to resolve host"**
- Solution: Check BASE_URL in ApiClient.java
- Ensure Laravel server is running
- For real device, use computer's IP address

**Gradle sync failed**
- Solution: File → Invalidate Caches / Restart

**Images not loading**
- Solution: Check internet permission in AndroidManifest.xml
- Verify image URLs are valid

---

## Testing Checklist

### Backend Testing
- [ ] Laravel server starts successfully
- [ ] Database migrations run without errors
- [ ] Seeders populate sample data
- [ ] GET /api/costumes returns data
- [ ] POST /api/costumes creates new costume
- [ ] PUT /api/costumes/{id} updates costume
- [ ] DELETE /api/costumes/{id} deletes costume

### Android Testing
- [ ] App builds and installs successfully
- [ ] Main screen displays costume list
- [ ] Can add new costume
- [ ] Can view costume details
- [ ] Can edit costume
- [ ] Can delete costume
- [ ] French translation works (change device language)

---

## Sample Image URLs for Testing

Use these placeholder URLs when adding costumes:
```
https://via.placeholder.com/300x400/FF0000/FFFFFF?text=Spider-Man
https://via.placeholder.com/300x400/000000/FFFF00?text=Batman
https://via.placeholder.com/300x400/0000FF/FFD700?text=Wonder+Woman
https://via.placeholder.com/300x400/0000FF/FF0000?text=Superman
```

---

## Next Steps (Optional Enhancements)

1. **Add User Authentication**
   - Login/Register screens
   - JWT tokens
   - Protected API endpoints

2. **Add Image Upload**
   - Camera/Gallery picker
   - Image upload to server
   - Store images in Laravel storage

3. **Add Rental System**
   - Rental dates
   - User rental history
   - Availability management

4. **Improve UI**
   - Add animations
   - Better error handling
   - Offline mode with SQLite cache

---

## Support

For issues or questions:
1. Check Laravel logs: `storage/logs/laravel.log`
2. Check Android Logcat in Android Studio
3. Verify API endpoints with Postman
4. Ensure both backend and frontend are running

---

**Good luck with your project! 🎭**
