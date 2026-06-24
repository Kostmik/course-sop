package edu.rutmiit.demo.demorest.service;

import edu.rutmiit.demo.booksapicontract.dto.*;
import edu.rutmiit.demo.booksapicontract.exception.ResourceNotFoundException;
import edu.rutmiit.demo.demorest.storage.InMemoryStorage;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    private final InMemoryStorage storage;

    public ClientService(InMemoryStorage storage) {
        this.storage = storage;
    }

    public PagedResponse<ClientResponse> findAllClients(int page, int size) {

        List<ClientResponse> all = storage.clients.values().stream()
                .sorted(Comparator.comparingLong(ClientResponse::getId))
                .toList();

        int totalElements = all.size();
        int totalPages = size > 0
                ? (int) Math.ceil((double) totalElements / size)
                : 1;

        int from = page * size;
        int to = Math.min(from + size, totalElements);

        List<ClientResponse> content =
                from >= totalElements ? List.of() : all.subList(from, to);

        return new PagedResponse<>(
                content,
                page,
                size,
                totalElements,
                totalPages,
                page >= totalPages - 1
        );
    }

    public PagedResponse<ClientResponse> search(String query, int page, int size) {

        String q = query == null ? "" : query.toLowerCase();

        List<ClientResponse> filtered = storage.clients.values().stream()
                .filter(c ->
                        c.getFirstName().toLowerCase().contains(q) ||
                                c.getLastName().toLowerCase().contains(q)
                )
                .sorted(Comparator.comparingLong(ClientResponse::getId))
                .toList();

        int totalElements = filtered.size();
        int totalPages = size > 0 ? (int) Math.ceil((double) totalElements / size) : 1;

        int from = page * size;
        int to = Math.min(from + size, totalElements);

        List<ClientResponse> content =
                from >= totalElements ? List.of() : filtered.subList(from, to);

        return new PagedResponse<>(content, page, size, totalElements, totalPages, page >= totalPages - 1);
    }

    public ClientResponse findById(Long id) {
        return Optional.ofNullable(storage.clients.get(id))
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));
    }

    public ClientResponse create(ClientRequest request) {
        long id = storage.clientSequence.incrementAndGet();

        ClientResponse client = ClientResponse.builder()
                .id(id)
                .firstName(request.firstName())
                .lastName(request.lastName())
                .fullName(request.firstName() + " " + request.lastName())
                .email(request.email())
                .phone(request.phone())
                .birthDate(request.birthDate())
                .bankAccount(request.bankAccount())
                .build();

        storage.clients.put(id, client);
        return client;
    }

    public ClientResponse update(Long id, ClientRequest request) {
        findById(id);

        ClientResponse client = ClientResponse.builder()
                .id(id)
                .firstName(request.firstName())
                .lastName(request.lastName())
                .fullName(request.firstName() + " " + request.lastName())
                .email(request.email())
                .phone(request.phone())
                .birthDate(request.birthDate())
                .bankAccount(request.bankAccount())
                .build();

        storage.clients.put(id, client);
        return client;
    }

    public ClientResponse patchClient(Long id, PatchClientRequest request) {
        ClientResponse existing = findById(id);

        String firstName = request.firstName() != null ? request.firstName() : existing.getFirstName();
        String lastName = request.lastName() != null ? request.lastName() : existing.getLastName();

        ClientResponse updated = ClientResponse.builder()
                .id(id)
                .firstName(firstName)
                .lastName(lastName)
                .fullName(firstName + " " + lastName)
                .email(request.email() != null ? request.email() : existing.getEmail())
                .phone(request.phone() != null ? request.phone() : existing.getPhone())
                .birthDate(request.birthDate() != null ? request.birthDate() : existing.getBirthDate())
                .bankAccount(request.bankAccount() != null ? request.bankAccount() : existing.getBankAccount())
                .build();

        storage.clients.put(id, updated);
        return updated;
    }

    public void delete(Long id) {
        findById(id);
        storage.clients.remove(id);
    }
}