<?php

namespace App\Http\Controllers;

use App\Models\Costume;
use Illuminate\Http\Request;
use Illuminate\Http\JsonResponse;

class CostumeController extends Controller
{
    /**
     * Display a listing of the costumes.
     */
    public function index(): JsonResponse
    {
        $costumes = Costume::all();
        return response()->json($costumes);
    }

    /**
     * Store a newly created costume in storage.
     */
   public function store(Request $request): JsonResponse
{
    // Validation
    $validated = $request->validate([
        'name'        => 'required|string|max:255',
        'description' => 'nullable|string',
        'price'       => 'required|numeric|min:0',
        'size'        => 'nullable|string|max:10',
        'image_url'   => 'nullable|string',
        'available'   => 'nullable|boolean',
    ]);

    // Valeurs par défaut si manquantes
    $validated['image_url'] = $validated['image_url'] ?? null;
    $validated['available'] = $validated['available'] ?? true;

    // Création en base
    $costume = Costume::create($validated);

    return response()->json([
        'message' => 'Costume ajouté avec succès',
        'costume' => $costume
    ], 201);
}


    /**
     * Display the specified costume.
     */
    public function show(string $id): JsonResponse
    {
        $costume = Costume::findOrFail($id);
        return response()->json($costume);
    }

    /**
     * Update the specified costume in storage.
     */
    public function update(Request $request, string $id): JsonResponse
    {
        $costume = Costume::findOrFail($id);

        $validated = $request->validate([
            'name' => 'sometimes|required|string|max:255',
            'description' => 'nullable|string',
            'price' => 'sometimes|required|numeric|min:0',
            'size' => 'nullable|string|max:10',
            'image_url' => 'nullable|url',
            'available' => 'boolean',
        ]);

        $costume->update($validated);
        
        return response()->json($costume);
    }

    /**
     * Remove the specified costume from storage.
     */
    public function destroy(string $id): JsonResponse
    {
        $costume = Costume::findOrFail($id);
        $costume->delete();
        
        return response()->json(['message' => 'Costume deleted successfully']);
    }
}
