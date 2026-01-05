<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Models\CvFile;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\Storage;
use Illuminate\Support\Facades\Validator;

class CvFileController extends Controller
{
    // Récupérer tous les CVs de l'utilisateur connecté
    public function index()
    {
        $user = Auth::user();
        $cvFiles = CvFile::where('user_id', $user->id)
            ->orderBy('created_at', 'desc')
            ->get();
        
        return response()->json($cvFiles);
    }

    // Ajouter un nouveau CV (upload de fichier)
    public function store(Request $request)
    {
        // Validation des données
        $validator = Validator::make($request->all(), [
            'title' => 'required|string|max:255',
            'file' => 'required|file|mimes:pdf|max:5120', // 5MB max, PDF seulement
        ]);

        if ($validator->fails()) {
            return response()->json([
                'message' => 'Validation failed',
                'errors' => $validator->errors()
            ], 422);
        }

        $user = Auth::user();

        try {
            // Vérifier si un fichier est présent
            if ($request->hasFile('file')) {
                $file = $request->file('file');
                
                // Générer un nom unique pour le fichier
                $fileName = time() . '_' . preg_replace('/[^A-Za-z0-9\.]/', '_', $file->getClientOriginalName());
                
                // Stocker le fichier dans le dossier storage/app/public/cv_files
                $filePath = $file->storeAs('cv_files', $fileName, 'public');
                
                // Créer l'entrée dans la base de données
                $cvFile = CvFile::create([
                    'user_id' => $user->id,
                    'file_name' => $request->title, // Utiliser le titre comme nom de fichier
                    'file_path' => Storage::url($filePath), // URL publique du fichier
                    'original_name' => $file->getClientOriginalName(),
                    'file_size' => $file->getSize(),
                    'mime_type' => $file->getMimeType(),
                ]);

                return response()->json([
                    'message' => 'CV téléchargé avec succès',
                    'cv_file' => $cvFile
                ], 201);
            }

            return response()->json([
                'message' => 'Aucun fichier fourni'
            ], 400);

        } catch (\Exception $e) {
            return response()->json([
                'message' => 'Erreur lors du téléchargement du CV',
                'error' => $e->getMessage()
            ], 500);
        }
    }

    // Supprimer un CV
    public function destroy($id)
    {
        $cvFile = CvFile::find($id);
        
        if (!$cvFile) {
            return response()->json(['message' => 'CV non trouvé'], 404);
        }

        // Vérifier que l'utilisateur est propriétaire
        if ($cvFile->user_id != Auth::id()) {
            return response()->json(['message' => 'Non autorisé'], 403);
        }

        try {
            // Supprimer le fichier physique
            $path = str_replace('/storage/', '', $cvFile->file_path);
            if (Storage::disk('public')->exists($path)) {
                Storage::disk('public')->delete($path);
            }
            
            // Supprimer l'entrée de la base de données
            $cvFile->delete();

            return response()->json([
                'message' => 'CV supprimé avec succès'
            ]);

        } catch (\Exception $e) {
            return response()->json([
                'message' => 'Erreur lors de la suppression',
                'error' => $e->getMessage()
            ], 500);
        }
    }
}