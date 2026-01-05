<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;
use Illuminate\Database\Eloquent\Factories\HasFactory;

class Offre extends Model
{
    use HasFactory;

    protected $table = 'offres';

    protected $fillable = [
        'title',
        'description',
        'company',
        'city',
        'salary',
        'deadline'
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
}
