package com.koda.kodaticket.ticket.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.koda.kodaticket.ticket.config.TicketProperties;
import com.koda.kodaticket.ticket.model.Ticket;
import com.koda.kodaticket.ticket.repository.TicketRepository;

@ExtendWith(MockitoExtension.class)
public class TicketServiceTest {
  @Mock
  private TicketRepository repository;
  private TicketService service;

  @BeforeEach
  void setup() {
    TicketProperties properties = new TicketProperties(10);

    service = new TicketService(repository, properties);
  }

  @Test
  void shouldReturnTicketWhenIdExists() {
    // Arrange
    Ticket product = new Ticket(
        4L,
        "TKT-2026-004",
        "Tagihan bulanan terpotong dua kali",
        "Pembayaran otomatis melalui virtual account tercatat ganda pada mutasi bulan ini.",
        "Dewi Lestari",
        "BILLING",
        "HIGH",
        "CLOSED",
        null);

    when(repository.findById(4L))
        .thenReturn(Optional.of(product));

    // ACT
    Optional<Ticket> result = service.findById(4L);

    // Assert
    assertTrue(result.isPresent());
    assertEquals(product, result.orElseThrow());

    verify(repository).findById(4L);
  }

  // Ticket NOT FOUND
  @Test
  void shouldReturnEmptyWhenTicketDoesNotExists() {
    // Arrange
    when(repository.findById(999L))
        .thenReturn(Optional.empty());
    // Act
    Optional<Ticket> result = service.findById(999L);

    // Assert
    assertTrue(result.isEmpty());
    verify(repository).findById(999L);
  }
  // @ParameterizedTest
  // @ValueSource(longs = {0L, -100L, 500L, 999L})
}