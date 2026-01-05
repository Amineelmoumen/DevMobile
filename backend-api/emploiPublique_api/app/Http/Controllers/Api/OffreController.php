<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Models\Offre;
use Illuminate\Http\Request;

class OffreController extends Controller
{
    public function index() {
    $offres = Offre::all();
    return response()->json($offres);
}

    public function show($id)
    {
        return Offre::findOrFail($id);
    }

    public function store(Request $request)
    {
        $request->validate([
            'title' => 'required',
            'description' => 'required',
            'company' => 'required',
            'city' => 'required',
            'deadline' => 'required|date'
        ]);

        return Offre::create($request->all());
    }

    public function update(Request $request, $id)
    {
        $offre = Offre::findOrFail($id);
        $offre->update($request->all());

        return $offre;
    }

    public function destroy($id)
    {
        Offre::destroy($id);
        return response()->json(['message' => 'Offre supprimée']);
    }
}
