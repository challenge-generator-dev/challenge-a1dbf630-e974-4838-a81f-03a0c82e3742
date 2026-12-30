package com.pragma.loanalgorithms.domain.service;

import com.pragma.loanalgorithms.domain.model.LoanRequest;
import com.pragma.loanalgorithms.domain.model.LoanRequestResult;
import com.pragma.loanalgorithms.domain.port.RequestIndex;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * Índice mutable de una sola corrida. El conjunto responde pertenencia y
 * primera aparición en tiempo esperado O(1); el mapa conserva únicamente el
 * primer resultado asociado a cada clave. No debe compartirse entre lotes.
 */
public class SetMapRequestIndex implements RequestIndex {

    private final Set<String> seenRequestIds = new HashSet<>();
    private final Map<String, LoanRequestResult> firstResultsByRequestId = new HashMap<>();

    public SetMapRequestIndex() {
    }

    public SetMapRequestIndex(Collection<String> initialRequestIds) {
        if (initialRequestIds != null) {
            initialRequestIds.forEach(this::register);
        }
    }

    public boolean register(String requestId) {
        if (!isValidKey(requestId)) {
            return false;
        }
        return seenRequestIds.add(requestId);
    }

    public boolean register(LoanRequest request) {
        return request != null
                && request.isEligibleForDuplicateDetection()
                && register(request.requestId());
    }

    public boolean add(String requestId) {
        return register(requestId);
    }

    public boolean add(LoanRequest request) {
        return register(request);
    }

    public boolean addRequest(LoanRequest request) {
        return register(request);
    }

    public boolean registerIfAbsent(String requestId) {
        return register(requestId);
    }

    public boolean registerIfAbsent(LoanRequest request) {
        return register(request);
    }

    public boolean addIfAbsent(String requestId) {
        return register(requestId);
    }

    public boolean addIfAbsent(LoanRequest request) {
        return register(request);
    }

    public boolean markAsSeen(String requestId) {
        return register(requestId);
    }

    public boolean markAsSeen(LoanRequest request) {
        return register(request);
    }

    public boolean tryRegister(String requestId) {
        return register(requestId);
    }

    public boolean tryRegister(LoanRequest request) {
        return register(request);
    }

    public boolean isFirstOccurrence(String requestId) {
        return register(requestId);
    }

    public boolean isFirstOccurrence(LoanRequest request) {
        return register(request);
    }

    public boolean contains(String requestId) {
        return isValidKey(requestId) && seenRequestIds.contains(requestId);
    }

    public boolean contains(LoanRequest request) {
        return request != null
                && request.isEligibleForDuplicateDetection()
                && contains(request.requestId());
    }

    public boolean hasSeen(String requestId) {
        return contains(requestId);
    }

    public boolean hasSeen(LoanRequest request) {
        return contains(request);
    }

    public boolean alreadySeen(String requestId) {
        return contains(requestId);
    }

    public void storeFirstResult(String requestId, LoanRequestResult result) {
        requireValidKey(requestId);
        LoanRequestResult requiredResult = requireResult(result);
        firstResultsByRequestId.putIfAbsent(requestId, requiredResult);
    }

    public void storeFirstResult(LoanRequestResult result) {
        LoanRequestResult requiredResult = requireResult(result);
        storeFirstResult(requiredResult.requestId(), requiredResult);
    }

    public void saveFirstResult(String requestId, LoanRequestResult result) {
        storeFirstResult(requestId, result);
    }

    public void saveFirstResult(LoanRequestResult result) {
        storeFirstResult(result);
    }

    public void putFirstResult(String requestId, LoanRequestResult result) {
        storeFirstResult(requestId, result);
    }

    public void putFirstResult(LoanRequestResult result) {
        storeFirstResult(result);
    }

    public void registerResult(String requestId, LoanRequestResult result) {
        storeFirstResult(requestId, result);
    }

    public void registerResult(LoanRequestResult result) {
        storeFirstResult(result);
    }

    public boolean addFirstResult(String requestId, LoanRequestResult result) {
        requireValidKey(requestId);
        LoanRequestResult requiredResult = requireResult(result);
        return firstResultsByRequestId.putIfAbsent(requestId, requiredResult) == null;
    }

    public boolean addFirstResult(LoanRequestResult result) {
        LoanRequestResult requiredResult = requireResult(result);
        return addFirstResult(requiredResult.requestId(), requiredResult);
    }

    public LoanRequestResult putIfAbsent(String requestId, LoanRequestResult result) {
        requireValidKey(requestId);
        LoanRequestResult requiredResult = requireResult(result);
        LoanRequestResult existing = firstResultsByRequestId.putIfAbsent(requestId, requiredResult);
        return existing == null ? requiredResult : existing;
    }

    public LoanRequestResult keepFirst(String requestId, LoanRequestResult result) {
        return putIfAbsent(requestId, result);
    }

    public Optional<LoanRequestResult> findFirstResult(String requestId) {
        if (!isValidKey(requestId)) {
            return Optional.empty();
        }
        return Optional.ofNullable(firstResultsByRequestId.get(requestId));
    }

    public Optional<LoanRequestResult> findFirstResult(LoanRequest request) {
        if (request == null || !request.isEligibleForDuplicateDetection()) {
            return Optional.empty();
        }
        return findFirstResult(request.requestId());
    }

    public Optional<LoanRequestResult> firstResult(String requestId) {
        return findFirstResult(requestId);
    }

    public Optional<LoanRequestResult> firstResult(LoanRequest request) {
        return findFirstResult(request);
    }

    public Optional<LoanRequestResult> getFirstResult(String requestId) {
        return findFirstResult(requestId);
    }

    public Optional<LoanRequestResult> getFirstResult(LoanRequest request) {
        return findFirstResult(request);
    }

    public Optional<LoanRequestResult> firstResultFor(String requestId) {
        return findFirstResult(requestId);
    }

    public Optional<LoanRequestResult> resultFor(String requestId) {
        return findFirstResult(requestId);
    }

    public Optional<LoanRequestResult> getResult(String requestId) {
        return findFirstResult(requestId);
    }

    public int size() {
        return seenRequestIds.size();
    }

    public int seenCount() {
        return seenRequestIds.size();
    }

    public int indexedCount() {
        return seenRequestIds.size();
    }

    public int resultCount() {
        return firstResultsByRequestId.size();
    }

    public boolean isEmpty() {
        return seenRequestIds.isEmpty() && firstResultsByRequestId.isEmpty();
    }

    public Set<String> seenRequestIds() {
        return Set.copyOf(seenRequestIds);
    }

    public Set<String> seen() {
        return seenRequestIds();
    }

    public Set<String> getSeenRequestIds() {
        return seenRequestIds();
    }

    public Map<String, LoanRequestResult> firstResults() {
        return Map.copyOf(firstResultsByRequestId);
    }

    public Map<String, LoanRequestResult> getFirstResults() {
        return firstResults();
    }

    public Set<String> snapshotSeenRequestIds() {
        return seenRequestIds();
    }

    public Map<String, LoanRequestResult> snapshotFirstResults() {
        return firstResults();
    }

    public void clear() {
        seenRequestIds.clear();
        firstResultsByRequestId.clear();
    }

    private static boolean isValidKey(String requestId) {
        return requestId != null && !requestId.isBlank();
    }

    private static void requireValidKey(String requestId) {
        if (!isValidKey(requestId)) {
            throw new IllegalArgumentException(
                    "El requestId del índice no puede ser nulo ni blank.");
        }
    }

    private static LoanRequestResult requireResult(LoanRequestResult result) {
        return Objects.requireNonNull(
                result, "El primer resultado del índice no puede ser nulo.");
    }
}