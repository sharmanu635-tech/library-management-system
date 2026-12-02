package com.library.lms.util;

import com.library.lms.exception.LibraryException;

public class GenericExceptions {

    private GenericExceptions() {
    }

    // User
    public static LibraryException userNotFound(int userId) {
        return new LibraryException("USR001", userId);
    }

    public static LibraryException emailAlreadyExists(String email) {
        return new LibraryException("USR002", email);
    }

    public static LibraryException userNotActive(int userId) {
        return new LibraryException("USR003", userId);
    }

    // Book
    public static LibraryException bookNotFound(int bookId) {
        return new LibraryException("BOK001", bookId);
    }

    public static LibraryException isbnAlreadyExists(String isbn) {
        return new LibraryException("BOK002", isbn);
    }

    public static LibraryException bookNotAvailable(int bookId) {
        return new LibraryException("BOK003", bookId);
    }

    public static LibraryException invalidTotalCopiesUpdate(int borrowedCopies) {
        return new LibraryException("BOK004", borrowedCopies);
    }

    public static LibraryException cannotDeleteBookWithActiveLoans(int bookId) {
        return new LibraryException("BOK005", bookId);
    }

    // Records
    public static LibraryException recordNotFound(int recordId) {
        return new LibraryException("REC001", recordId);
    }

    public static LibraryException borrowLimitExceeded(int userId) {
        return new LibraryException("REC002", userId);
    }

    public static LibraryException bookAlreadyReturned(int recordId) {
        return new LibraryException("REC003", recordId);
    }

    // Reservations
    public static LibraryException reservationNotFound(int reservationId) {
        return new LibraryException("RSV001", reservationId);
    }

    public static LibraryException bookAlreadyAvailable(int bookId) {
        return new LibraryException("RSV002", bookId);
    }

    public static LibraryException duplicateActiveReservation(int userId, int bookId) {
        return new LibraryException("RSV003", userId, bookId);
    }

    public static LibraryException reservationNotActive(int reservationId) {
        return new LibraryException("RSV004", reservationId);
    }

    // Reviews
    public static LibraryException reviewNotFound(int reviewId) {
        return new LibraryException("REV001", reviewId);
    }

    public static LibraryException duplicateReview(int userId, int bookId) {
        return new LibraryException("REV002", userId, bookId);
    }

    public static LibraryException notEligibleToReview(int userId, int bookId) {
        return new LibraryException("REV003", userId, bookId);
    }

    // General
    public static LibraryException databaseError(String dberror) {
        return new LibraryException("GEN001", dberror);
    }

    public static LibraryException unauthorizedAccess(String message) {
        return new LibraryException("GEN002", message);
    }
}