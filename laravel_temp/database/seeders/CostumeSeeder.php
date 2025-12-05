<?php

namespace Database\Seeders;

use Illuminate\Database\Seeder;
use App\Models\Costume;

class CostumeSeeder extends Seeder
{
    /**
     * Run the database seeds.
     */
    public function run(): void
    {
        $costumes = [
            [
                'name' => 'Spider-Man Costume',
                'description' => 'Classic red and blue Spider-Man suit with web pattern',
                'price' => 45.99,
                'size' => 'M',
                'image_url' => 'https://via.placeholder.com/300x400/FF0000/FFFFFF?text=Spider-Man',
                'available' => true,
            ],
            [
                'name' => 'Batman Costume',
                'description' => 'Dark Knight suit with cape and mask',
                'price' => 55.99,
                'size' => 'L',
                'image_url' => 'https://via.placeholder.com/300x400/000000/FFFF00?text=Batman',
                'available' => true,
            ],
            [
                'name' => 'Wonder Woman Costume',
                'description' => 'Iconic red, blue and gold Wonder Woman outfit',
                'price' => 49.99,
                'size' => 'M',
                'image_url' => 'https://via.placeholder.com/300x400/0000FF/FFD700?text=Wonder+Woman',
                'available' => true,
            ],
            [
                'name' => 'Superman Costume',
                'description' => 'Classic Superman suit with cape and S emblem',
                'price' => 47.99,
                'size' => 'L',
                'image_url' => 'https://via.placeholder.com/300x400/0000FF/FF0000?text=Superman',
                'available' => false,
            ],
            [
                'name' => 'Pirate Costume',
                'description' => 'Complete pirate outfit with hat and sword',
                'price' => 35.99,
                'size' => 'S',
                'image_url' => 'https://via.placeholder.com/300x400/8B4513/FFFFFF?text=Pirate',
                'available' => true,
            ],
            [
                'name' => 'Princess Costume',
                'description' => 'Beautiful pink princess dress with tiara',
                'price' => 42.99,
                'size' => 'S',
                'image_url' => 'https://via.placeholder.com/300x400/FFC0CB/FFD700?text=Princess',
                'available' => true,
            ],
        ];

        foreach ($costumes as $costume) {
            Costume::create($costume);
        }
    }
}
