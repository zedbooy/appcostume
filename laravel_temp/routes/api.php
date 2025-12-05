<?php

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;
use App\Http\Controllers\CostumeController;
use App\Http\Controllers\RentalController;

/*
|--------------------------------------------------------------------------
| API Routes
|--------------------------------------------------------------------------
|
| Here is where you can register API routes for your application. These
| routes are loaded by the RouteServiceProvider and all of them will
| be assigned to the "api" middleware group. Make something great!
|
*/

// Costume API endpoints
Route::apiResource('costumes', CostumeController::class);

// Rental API endpoints
Route::get('rentals/active', [RentalController::class, 'getActiveRentals']);
Route::get('costumes/{id}/rentals', [RentalController::class, 'getByCostume']);
Route::apiResource('rentals', RentalController::class);
Route::post('costumes/add', [CostumeController::class, 'store']);

// Optional: User authentication routes
Route::middleware('auth:sanctum')->get('/user', function (Request $request) {
    return $request->user();
});
