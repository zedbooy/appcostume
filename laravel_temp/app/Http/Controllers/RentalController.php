<?php

namespace App\Http\Controllers;

use App\Models\Rental;
use App\Models\Costume;
use Illuminate\Http\Request;
use Illuminate\Http\JsonResponse;
use Carbon\Carbon;

class RentalController extends Controller
{
    /**
     * Display a listing of all rentals.
     */
    public function index(): JsonResponse
    {
        $rentals = Rental::with('costume')->orderBy('created_at', 'desc')->get();
        return response()->json($rentals);
    }

    /**
     * Store a newly created rental in storage.
     */
    public function store(Request $request): JsonResponse
    {
        $validated = $request->validate([
            'costume_id' => 'required|exists:costumes,id',
            'renter_name' => 'required|string|max:255',
            'renter_email' => 'required|email',
            'renter_phone' => 'nullable|string|max:20',
            'rental_start_date' => 'required|date',
            'rental_end_date' => 'required|date|after_or_equal:rental_start_date',
            'notes' => 'nullable|string',
        ]);

        // Calculate duration
        $start = Carbon::parse($validated['rental_start_date']);
        $end = Carbon::parse($validated['rental_end_date']);
        $duration = $start->diffInDays($end) + 1;

        // Get costume and calculate total price
        $costume = Costume::findOrFail($validated['costume_id']);
        $totalPrice = $costume->price * $duration;

        // Create rental
        $rental = Rental::create([
            'costume_id' => $validated['costume_id'],
            'renter_name' => $validated['renter_name'],
            'renter_email' => $validated['renter_email'],
            'renter_phone' => $validated['renter_phone'] ?? null,
            'rental_start_date' => $validated['rental_start_date'],
            'rental_end_date' => $validated['rental_end_date'],
            'rental_duration_days' => $duration,
            'total_price' => $totalPrice,
            'status' => 'active',
            'notes' => $validated['notes'] ?? null,
        ]);

        // Mark costume as unavailable
        $costume->update(['available' => false]);

        // Load costume relationship
        $rental->load('costume');

        return response()->json($rental, 201);
    }

    /**
     * Display the specified rental.
     */
    public function show(string $id): JsonResponse
    {
        $rental = Rental::with('costume')->findOrFail($id);
        return response()->json($rental);
    }

    /**
     * Update the specified rental in storage.
     */
    public function update(Request $request, string $id): JsonResponse
    {
        $rental = Rental::findOrFail($id);

        $validated = $request->validate([
            'renter_name' => 'sometimes|required|string|max:255',
            'renter_email' => 'sometimes|required|email',
            'renter_phone' => 'nullable|string|max:20',
            'rental_start_date' => 'sometimes|required|date',
            'rental_end_date' => 'sometimes|required|date|after_or_equal:rental_start_date',
            'status' => 'sometimes|in:active,completed,cancelled',
            'notes' => 'nullable|string',
        ]);

        // Recalculate duration if dates changed
        if (isset($validated['rental_start_date']) || isset($validated['rental_end_date'])) {
            $start = Carbon::parse($validated['rental_start_date'] ?? $rental->rental_start_date);
            $end = Carbon::parse($validated['rental_end_date'] ?? $rental->rental_end_date);
            $validated['rental_duration_days'] = $start->diffInDays($end) + 1;
            
            // Recalculate total price
            $validated['total_price'] = $rental->costume->price * $validated['rental_duration_days'];
        }

        // If status changed to completed or cancelled, mark costume as available
        if (isset($validated['status']) && in_array($validated['status'], ['completed', 'cancelled'])) {
            $rental->costume->update(['available' => true]);
        }

        $rental->update($validated);
        $rental->load('costume');

        return response()->json($rental);
    }

    /**
     * Remove the specified rental from storage.
     */
    public function destroy(string $id): JsonResponse
    {
        $rental = Rental::findOrFail($id);
        
        // Mark costume as available when rental is deleted
        $rental->costume->update(['available' => true]);
        
        $rental->delete();

        return response()->json(['message' => 'Rental deleted successfully']);
    }

    /**
     * Get all active rentals.
     */
    public function getActiveRentals(): JsonResponse
    {
        $rentals = Rental::with('costume')
            ->where('status', 'active')
            ->orderBy('rental_end_date', 'asc')
            ->get();
        
        return response()->json($rentals);
    }

    /**
     * Get all rentals for a specific costume.
     */
    public function getByCostume(string $costumeId): JsonResponse
    {
        $rentals = Rental::where('costume_id', $costumeId)
            ->orderBy('created_at', 'desc')
            ->get();
        
        return response()->json($rentals);
    }
}
