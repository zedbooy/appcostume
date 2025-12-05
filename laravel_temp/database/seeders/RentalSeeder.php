<?php

namespace Database\Seeders;

use Illuminate\Database\Seeder;
use App\Models\Rental;

class RentalSeeder extends Seeder
{
    /**
     * Run the database seeds.
     */
    public function run(): void
    {
        // Sample rental 1 - Active rental
        Rental::create([
            'costume_id' => 1,
            'renter_name' => 'John Doe',
            'renter_email' => 'john@example.com',
            'renter_phone' => '123-456-7890',
            'rental_start_date' => '2025-12-01',
            'rental_end_date' => '2025-12-05',
            'rental_duration_days' => 5,
            'total_price' => 150.00,
            'status' => 'active',
            'notes' => 'First rental for testing',
        ]);

        // Sample rental 2 - Completed rental
        Rental::create([
            'costume_id' => 2,
            'renter_name' => 'Jane Smith',
            'renter_email' => 'jane@example.com',
            'renter_phone' => '098-765-4321',
            'rental_start_date' => '2025-11-20',
            'rental_end_date' => '2025-11-23',
            'rental_duration_days' => 4,
            'total_price' => 80.00,
            'status' => 'completed',
            'notes' => 'Completed rental',
        ]);

        // Sample rental 3 - Active rental
        Rental::create([
            'costume_id' => 3,
            'renter_name' => 'Bob Johnson',
            'renter_email' => 'bob@example.com',
            'renter_phone' => '555-123-4567',
            'rental_start_date' => '2025-12-03',
            'rental_end_date' => '2025-12-10',
            'rental_duration_days' => 8,
            'total_price' => 200.00,
            'status' => 'active',
            'notes' => 'Week-long rental',
        ]);
    }
}
