<?php

namespace App\Models;

use Illuminate\Foundation\Auth\User as Authenticatable;
use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Notifications\Notifiable;
use Laravel\Sanctum\HasApiTokens;

class User extends Authenticatable
{
    use HasApiTokens, HasFactory, Notifiable;

    protected $fillable = [
        'name',
        'email',
        'password',
        'role'
    ];

    protected $hidden = [
        'password',
        'remember_token',
    ];

    protected $casts = [
        'email_verified_at' => 'datetime',
    ];

    // Relations

    public function candidatures()
    {
        return $this->hasMany(Candidature::class);
    }

    public function favorites()
    {
        return $this->hasMany(Favorite::class);
    }

    public function cvFiles()
    {
        return $this->hasMany(CvFile::class);
    }

    public function notifications()
    {
        return $this->hasMany(Notification::class);
    }
}
