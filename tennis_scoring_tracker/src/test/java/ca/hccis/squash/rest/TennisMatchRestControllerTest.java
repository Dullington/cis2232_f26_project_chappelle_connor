package ca.hccis.squash.rest;

import ca.hccis.squash.util.TennisMatch;
import ca.hccis.squash.util.TennisMatchRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class TennisMatchRestControllerTest {

    @Mock
    private TennisMatchRepository repo;

    @InjectMocks
    private TennisMatchRestController controller;


    @Test
    void create_returnsCreatedMatch() {

        TennisMatch match = new TennisMatch();

        match.setPlayer1FirstName("Connor");
        match.setPlayer1LastName("Chappelle");
        match.setPlayer2FirstName("Scott");
        match.setPlayer2LastName("Sterling");

        match.setPlayer1SetsWon(2);
        match.setPlayer2SetsWon(1);

        when(repo.save(any(TennisMatch.class))).thenReturn(match);
        ResponseEntity<TennisMatch> response = controller.create(match);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Connor Chappelle", response.getBody().getWinnerName());
        verify(repo).save(match);
    }

    @Test
    void getAll_returnsMatches() {
        TennisMatch match = new TennisMatch();

        match.setPlayer1FirstName("Connor");
        match.setPlayer2FirstName("Scott");

        List<TennisMatch> matches = List.of(match);
        when(repo.findAll()).thenReturn(matches);
        ResponseEntity<List<TennisMatch>> response = controller.getAll();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        verify(repo).findAll();
    }
    @Test
    void getById_returnsMatch() {
        TennisMatch match = new TennisMatch();
        match.setId(1);
        match.setPlayer1FirstName("Connor");
        match.setPlayer2FirstName("Scott");
        when(repo.findById(1)).thenReturn(Optional.of(match));
        ResponseEntity<TennisMatch> response = controller.getById(1);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getId());
        assertEquals("Connor", response.getBody().getPlayer1FirstName());
        verify(repo).findById(1);
    }
    @Test
    void delete_removesMatch() {
        TennisMatch match = new TennisMatch();
        match.setId(1);
        when(repo.findById(1)).thenReturn(Optional.of(match));
        ResponseEntity<Void> response = controller.delete(1);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNull(response.getBody());
        verify(repo).findById(1);
        verify(repo).delete(match);
    }
}
