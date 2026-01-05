<?php

namespace App\Http\Controllers\Api;

use App\Models\Candidature;
use Illuminate\Http\Request;
use App\Http\Controllers\Controller;
use Illuminate\Support\Facades\Auth;

class CandidatureController extends Controller
{
    // Récupérer toutes les candidatures (pour l'admin)
    public function index()
    {
        $candidatures = Candidature::with(['offre', 'user', 'cvFile'])
            ->get();
        
        return response()->json($candidatures);
    }

    // Récupérer les candidatures de l'utilisateur connecté
    public function myCandidatures()
    {
        $user = Auth::user();
        
        $candidatures = Candidature::with('offre')
            ->where('user_id', $user->id)
            ->get();
        
        return response()->json($candidatures);
    }

    // Créer une nouvelle candidature (Étape 2)
    public function store(Request $request)
{
    $request->validate([
        'offre_id' => 'required|exists:offres,id',
        'cv_file_id' => 'required|exists:cv_files,id',
        'message' => 'nullable|string'
    ]);

    $user = Auth::user();

    // Vérifier si pas déjà candidaté
    $existing = Candidature::where('user_id', $user->id)
        ->where('offre_id', $request->offre_id)
        ->first();

    if ($existing) {
        return response()->json([
            'message' => 'Vous avez déjà postulé à cette offre'
        ], 400);
    }

    $candidature = Candidature::create([
        'user_id' => $user->id,
        'offre_id' => $request->offre_id,
        'cv_file_id' => $request->cv_file_id,
        'message' => $request->message,
        'status' => 'en_attente'
    ]);

    return response()->json([
        'message' => 'Candidature envoyée avec succès',
        'candidature' => $candidature->load(['offre', 'cvFile'])
    ], 201);
}

    // Mettre à jour une candidature
    public function update(Request $request, $id)
    {
        $candidature = Candidature::findOrFail($id);
        
        // Vérifier que l'utilisateur est propriétaire
        if ($candidature->user_id != Auth::id()) {
            return response()->json(['message' => 'Non autorisé'], 403);
        }

        $request->validate([
            'message' => 'nullable|string|max:1000'
        ]);

        $candidature->update($request->only('message'));

        return response()->json($candidature);
    }

    // Supprimer une candidature
    public function destroy($id)
    {
        $candidature = Candidature::findOrFail($id);
        
        // Vérifier que l'utilisateur est propriétaire
        if ($candidature->user_id != Auth::id()) {
            return response()->json(['message' => 'Non autorisé'], 403);
        }

        $candidature->delete();

        return response()->json(['message' => 'Candidature supprimée']);
    }
}