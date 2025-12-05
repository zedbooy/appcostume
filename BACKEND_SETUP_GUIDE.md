# Laravel Backend Setup Guide

## Current Status

✅ Fresh Laravel 10 installation created in `laravel_temp` directory  
✅ All custom files copied:
- Models (Costume.php, Rental.php)
- Controllers (CostumeController.php, RentalController.php)
- Migrations (costumes, users, rentals tables)
- Seeders (CostumeSeeder, RentalSeeder, DatabaseSeeder)
- Routes (api.php)

## Quick Setup Steps

### 1. Use the Laravel Installation

The complete Laravel backend is ready in the `laravel_temp` directory. You can either:

**Option A: Rename directories manually**
```powershell
# In File Explorer:
# 1. Delete or rename the old 'backend' folder to 'backend_backup'
# 2. Rename 'laravel_temp' to 'backend'
```

**Option B: Use laravel_temp directly**
```powershell
cd d:\4thyearEmsi\appcostume\laravel_temp
```

### 2. Configure Database

Edit `.env` file in the Laravel directory (already exists):

```env
DB_CONNECTION=mysql
DB_HOST=127.0.0.1
DB_PORT=3306
DB_DATABASE=costume_rental
DB_USERNAME=root
DB_PASSWORD=
```

### 3. Create Database

Open MySQL (via XAMPP or command line):
```sql
CREATE DATABASE costume_rental;
```

Or using command line:
```powershell
mysql -u root -p -e "CREATE DATABASE costume_rental;"
```

### 4. Run Migrations and Seeders

```powershell
cd d:\4thyearEmsi\appcostume\laravel_temp

# Run migrations to create tables
php artisan migrate

# Seed database with sample data
php artisan db:seed
```

### 5. Start Laravel Server

```powershell
php artisan serve
```

The API will be available at: `http://127.0.0.1:8000`

### 6. Test API

Open browser or use curl:
- `http://127.0.0.1:8000/api/costumes` - Should return list of costumes
- `http://127.0.0.1:8000/api/rentals` - Should return list of rentals

## API Endpoints

### Costumes
- `GET /api/costumes` - Get all costumes
- `GET /api/costumes/{id}` - Get single costume
- `POST /api/costumes` - Create new costume
- `PUT /api/costumes/{id}` - Update costume
- `DELETE /api/costumes/{id}` - Delete costume

### Rentals
- `GET /api/rentals` - Get all rentals
- `GET /api/rentals/{id}` - Get single rental
- `POST /api/rentals` - Create new rental
- `PUT /api/rentals/{id}` - Update rental
- `DELETE /api/rentals/{id}` - Delete rental
- `GET /api/rentals/active` - Get active rentals only
- `GET /api/costumes/{id}/rentals` - Get rentals for specific costume

## Troubleshooting

### Error: "SQLSTATE[HY000] [1049] Unknown database"
**Solution**: Create the database manually in MySQL

### Error: "Class 'Costume' not found"
**Solution**: Run `composer dump-autoload`

### Port 8000 already in use
**Solution**: Use different port: `php artisan serve --port=8001`

## Next Steps

Once the Laravel backend is running:
1. Update Android app's `ApiClient.java` BASE_URL if needed
2. Build and run the Android app
3. Test the complete application

---

**Note**: The `laravel_temp` directory contains a complete, ready-to-use Laravel installation with all your custom code integrated.
