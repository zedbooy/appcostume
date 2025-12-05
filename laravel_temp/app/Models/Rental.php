<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;
use Carbon\Carbon;

class Rental extends Model
{
    use HasFactory;

    /**
     * The attributes that are mass assignable.
     *
     * @var array<int, string>
     */
    protected $fillable = [
        'costume_id',
        'renter_name',
        'renter_email',
        'renter_phone',
        'rental_start_date',
        'rental_end_date',
        'rental_duration_days',
        'total_price',
        'status',
        'notes',
    ];

    /**
     * The attributes that should be cast.
     *
     * @var array<string, string>
     */
    protected $casts = [
        'rental_start_date' => 'date',
        'rental_end_date' => 'date',
        'total_price' => 'decimal:2',
        'rental_duration_days' => 'integer',
    ];

    /**
     * Get the costume that is being rented.
     */
    public function costume()
    {
        return $this->belongsTo(Costume::class);
    }

    /**
     * Calculate rental duration in days.
     */
    public function calculateDuration()
    {
        $start = Carbon::parse($this->rental_start_date);
        $end = Carbon::parse($this->rental_end_date);
        return $start->diffInDays($end) + 1; // +1 to include both start and end day
    }

    /**
     * Calculate total price based on costume price and duration.
     */
    public function calculateTotalPrice()
    {
        if ($this->costume) {
            return $this->costume->price * $this->rental_duration_days;
        }
        return 0;
    }
}
