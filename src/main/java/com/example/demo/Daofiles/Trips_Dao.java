package com.example.demo.Daofiles;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Trips;
import com.example.demo.Repository.Trips_Repo;
import com.example.demo.Repository.UsersRepo;
import com.example.demo.services.ImageService;
import com.example.demo.services.Trips_Services;

@Service
public class Trips_Dao implements Trips_Services
{
    @Autowired
    private Trips_Repo tripsRepo;

    @Autowired
    private UsersRepo usersRepo;

    @Autowired
    private ImageService imageService;

    @Override
    public void CreateTrip(Trips trip,String userId)
    {
        trip.setCreatedByUserId(userId);

        validateAndSetDates(trip);

        generateCoverImage(trip);

        updateTripStatus(trip);

        calculateSpots(trip);

        validateVisibility(trip);

        trip.setCreatedAt(LocalDateTime.now());

        trip.setUpdatedAt(LocalDateTime.now());

        tripsRepo.save(trip);
    }
    
    
    @Override
    public Trips UpdateTrip(String tripId, Trips tripDetails) 
    {
        Optional<Trips> existingOpt = tripsRepo.findById(tripId);
        if (existingOpt.isEmpty()) {
            throw new IllegalArgumentException("Trip with ID " + tripId + " not found");
        }

        Trips existing = existingOpt.get();
        // Update fields if provided
        if (tripDetails.getTitle() != null) existing.setTitle(tripDetails.getTitle());
        if (tripDetails.getTripType() != null) existing.setTripType(tripDetails.getTripType());
        if (tripDetails.getOriginCity() != null) existing.setOriginCity(tripDetails.getOriginCity());
        if (tripDetails.getOriginState() != null) existing.setOriginState(tripDetails.getOriginState());
        if (tripDetails.getDestinationCity() != null) existing.setDestinationCity(tripDetails.getDestinationCity());
        if (tripDetails.getDestinationState() != null) existing.setDestinationState(tripDetails.getDestinationState());
        if (tripDetails.getDestinationCountry() != null) existing.setDestinationCountry(tripDetails.getDestinationCountry());
        
        // Handle dates and hold status updates
        if (tripDetails.getIsDateOnHold() != null)
        {
            existing.setIsDateOnHold(tripDetails.getIsDateOnHold());
        }
        
        if (tripDetails.getStartDate() != null) existing.setStartDate(tripDetails.getStartDate());
        if (tripDetails.getEndDate() != null) existing.setEndDate(tripDetails.getEndDate());
        validateAndSetDates(existing);

        if (tripDetails.getDurationDays() > 0) existing.setDurationDays(tripDetails.getDurationDays());
        if (tripDetails.getTransportMode() != null) existing.setTransportMode(tripDetails.getTransportMode());
        if (tripDetails.getAllowedGender() != null) existing.setAllowedGender(tripDetails.getAllowedGender());
        if (tripDetails.getEstimatedBudgetPerPerson() != null) existing.setEstimatedBudgetPerPerson(tripDetails.getEstimatedBudgetPerPerson());
        if (tripDetails.getDescription() != null) existing.setDescription(tripDetails.getDescription());

        // Update spots
        if (tripDetails.getMaxPerson() > 0) existing.setMaxPerson(tripDetails.getMaxPerson());
        if (tripDetails.getCurrentMemberCount() > 0) existing.setCurrentMemberCount(tripDetails.getCurrentMemberCount());
        calculateSpots(existing);

        // Update visibility
        if (tripDetails.getVisibility() != null) 
        {
            existing.setVisibility(tripDetails.getVisibility());
            validateVisibility(existing);
        }

        // Regenerate cover image if destination changed
        if (tripDetails.getDestinationCity() != null || tripDetails.getDestinationState() != null || tripDetails.getDestinationCountry() != null) {
            generateCoverImage(existing);
        }

        // Update status & timestamp
        updateTripStatus(existing);
        existing.setUpdatedAt(LocalDateTime.now());

        return tripsRepo.save(existing);
    }
    @Override
    public void DeleteTrip(String tripId) 
    {
        Optional<Trips> existingOpt = tripsRepo.findById(tripId);
        if (existingOpt.isEmpty()) 
        {
            throw new IllegalArgumentException("Trip with ID " + tripId + " not found");
        }
        Trips existing = existingOpt.get();
        existing.setDeletedAt(LocalDateTime.now()); // Soft delete
        tripsRepo.save(existing);
    }

    @Override
    public Trips GetTripById(String tripId) 
    {
        Optional<Trips> tripOpt = tripsRepo.findById(tripId);
        if (tripOpt.isPresent() && tripOpt.get().getDeletedAt() == null)
        {
            return tripOpt.get();
        }
        return null;
    }

    @Override
    public List<Trips> GetAllActiveTrips() 
    {
        // Return only non-deleted trips
        List<Trips> trips = tripsRepo.findByDeletedAtIsNull();
        // Dynamically update status of all active trips to ensure correctness before returning
        for (Trips t : trips) {
            updateTripStatus(t);
        }
        return trips;
    }

    // Helper: Date Hold Validation
    private void validateAndSetDates(Trips t) {
        String hold = t.getIsDateOnHold();
        if (hold == null || hold.trim().isEmpty()) {
            t.setIsDateOnHold("no");
            hold = "no";
        }
        hold = hold.trim().toLowerCase();
        
        if ("yes".equals(hold)) {
            t.setIsDateOnHold("yes");
            t.setStartDate(null);
            t.setEndDate(null);
        } else if ("no".equals(hold)) 
        {
            t.setIsDateOnHold("no");
            if (t.getStartDate() == null || t.getEndDate() == null) {
                throw new IllegalArgumentException("start_date and end_date are required when isDateOnHold is 'no'");
            }
            if (t.getStartDate().after(t.getEndDate())) {
                throw new IllegalArgumentException("start_date cannot be after end_date");
            }
        } else 
        {
            throw new IllegalArgumentException("isDateOnHold must be 'yes' or 'no'");
        }
    }

    // Helper: Dynamic Trip Status Mappings
    private void updateTripStatus(Trips trip) {
        if ("yes".equalsIgnoreCase(trip.getIsDateOnHold()) || trip.getStartDate() == null || trip.getEndDate() == null) {
            trip.setTripStatus("Soon");
        } else {
            LocalDate today = LocalDate.now();
            LocalDate start = trip.getStartDate().toLocalDate();
            LocalDate end = trip.getEndDate().toLocalDate();
            
            if (start.isAfter(today)) {
                trip.setTripStatus("Soon");
            } else if (start.isEqual(today)) {
                trip.setTripStatus("Today");
            } else if (start.isBefore(today) && (end.isAfter(today) || end.isEqual(today))) {
                trip.setTripStatus("Ongoing");
            } else if (end.isBefore(today)) {
                trip.setTripStatus("Trip End");
            }
        }
    }

    // Helper: Cover Image from Cloudinary via ImageService
    private void generateCoverImage(Trips t)
    {
        String destQuery = "";
        if (t.getDestinationCity() != null && !t.getDestinationCity().trim().isEmpty()) {
            destQuery += t.getDestinationCity().trim();
        }
        if (t.getDestinationState() != null && !t.getDestinationState().trim().isEmpty()) {
            if (!destQuery.isEmpty()) destQuery += ", ";
            destQuery += t.getDestinationState().trim();
        }
        if (t.getDestinationCountry() != null && !t.getDestinationCountry().trim().isEmpty()) {
            if (!destQuery.isEmpty()) destQuery += ", ";
            destQuery += t.getDestinationCountry().trim();
        }
        if (destQuery.isEmpty())
        {
            destQuery = "Beautiful Travel Destination";
        }

        try
        {
            String url = imageService.generateImage(destQuery);
            t.setCoverImageUrl(url);
        } 
        catch (Exception e) 
        {
            System.err.println("Error generating destination image for " + destQuery + ": " + e.getMessage());
            // Safe fallback image URL
            if (t.getCoverImageUrl() == null || t.getCoverImageUrl().trim().isEmpty())
            {
                t.setCoverImageUrl("https://res.cloudinary.com/dp2wpckmo/image/upload/v1715000000/default_destination.jpg");
            }
        }
    }

    // Helper: Spots computation
    private void calculateSpots(Trips t) {
        if (t.getCurrentMemberCount() < 1) {
            t.setCurrentMemberCount(1);
        }
        int max = t.getMaxPerson();
        if (max < t.getCurrentMemberCount()) {
            t.setMaxPerson(t.getCurrentMemberCount());
            max = t.getCurrentMemberCount();
        }
        t.setRemainingSpots(max - t.getCurrentMemberCount());
    }

    // Helper: Visibility checks
    private void validateVisibility(Trips t) {
        String vis = t.getVisibility();
        if (vis == null || vis.trim().isEmpty()) {
            t.setVisibility("public");
        } else {
            String visClean = vis.trim().toLowerCase().replaceAll("[^a-z]", "");
            if ("public".equals(visClean) || "community".equals(visClean) || "inviteonly".equals(visClean)) {
                t.setVisibility(visClean);
            } else {
                throw new IllegalArgumentException("Visibility must be one of: public, community, inviteonly");
            }
        }
    }
}
