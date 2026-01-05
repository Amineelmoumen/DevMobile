<?php

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;
use App\Http\Controllers\Api\AuthController;
use App\Http\Controllers\Api\OffreController;
use App\Http\Controllers\Api\CandidatureController;
use App\Http\Controllers\Api\FavoriteController;
use App\Http\Controllers\Api\CvFileController;
use App\Http\Controllers\Api\NotificationController;

/*
|--------------------------------------------------------------------------
| API Routes
|--------------------------------------------------------------------------
*/

// Routes publiques (auth)
Route::post('/register', [AuthController::class, 'register']);
Route::post('/login', [AuthController::class, 'login']);

// Routes sécurisées (auth:sanctum)
Route::middleware('auth:sanctum')->group(function () {

    // Auth
    Route::post('/logout', [AuthController::class, 'logout']);

    // Offres
    Route::get('/offres', [OffreController::class, 'index']);
    Route::get('/offres/{id}', [OffreController::class, 'show']);
    Route::post('/offres', [OffreController::class, 'store']);
    Route::put('/offres/{id}', [OffreController::class, 'update']);
    Route::delete('/offres/{id}', [OffreController::class, 'destroy']);

    // Candidatures
    Route::get('/candidatures', [CandidatureController::class, 'index']);
    Route::post('/candidatures', [CandidatureController::class, 'store']);

    // Favorites
    Route::get('/favorites', [FavoriteController::class, 'index']);
    Route::post('/favorites', [FavoriteController::class, 'store']);
    Route::delete('/favorites/{id}', [FavoriteController::class, 'destroy']);

    // CV Files
    // Routes pour CV Files
Route::get('/cv-files', [CvFileController::class, 'index']);
Route::post('/cv-files', [CvFileController::class, 'store']);
Route::delete('/cv-files/{id}', [CvFileController::class, 'destroy']);

    // Notifications
    Route::get('/notifications', [NotificationController::class, 'index']);
    Route::put('/notifications/{id}/read', [NotificationController::class, 'markAsRead']);

    // Candidatures de l'utilisateur connecté   
Route::get('/my-candidatures', [CandidatureController::class, 'myCandidatures']);
Route::put('/candidatures/{id}', [CandidatureController::class, 'update']);
Route::delete('/candidatures/{id}', [CandidatureController::class, 'destroy']);

});
