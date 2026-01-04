package com.hotel.api.controller;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    @PostMapping
    public ResponseEntity<Reservation> create(@RequestBody Reservation reservation) { ... }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> get(@PathVariable Long id) { ... }

    @PutMapping("/{id}")
    public ResponseEntity<Reservation> update(@PathVariable Long id, @RequestBody Reservation reservation) { ... }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { ... }
}