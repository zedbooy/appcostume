<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration
{
    /**
     * Run the migrations.
     */
    public function up(): void
    {
        Schema::create('rentals', function (Blueprint $table) {
            $table->id();
            $table->foreignId('costume_id')->constrained()->onDelete('cascade');
            $table->string('renter_name');
            $table->string('renter_email');
            $table->string('renter_phone')->nullable();
            $table->date('rental_start_date');
            $table->date('rental_end_date');
            $table->integer('rental_duration_days');
            $table->decimal('total_price', 8, 2);
            $table->enum('status', ['active', 'completed', 'cancelled'])->default('active');
            $table->text('notes')->nullable();
            $table->timestamps();
        });
    }

    /**
     * Reverse the migrations.
     */
    public function down(): void
    {
        Schema::dropIfExists('rentals');
    }
};
