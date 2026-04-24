package com.example.springMCP;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HeroeServiceTest {

    private HeroeService heroeService;

    @BeforeEach
    void setUp() {
        heroeService = new HeroeService();
    }

    @Test
    void findAll_ShouldReturnAllHeroes() {
        List<HeroeService.Heroe> heroes = heroeService.findAll();
        assertNotNull(heroes);
        assertFalse(heroes.isEmpty());
        assertEquals(101, heroes.size(), "Debería retornar los 101 héroes definidos");
    }

    @Test
    void findByName_ShouldReturnHero_WhenHeroExists() {
        HeroeService.Heroe hero = heroeService.findByName("spiderman");
        assertNotNull(hero);
        assertEquals("spiderman", hero.name());
        assertEquals("Los Vengadores", hero.group());
    }

    @Test
    void findByName_ShouldReturnHero_WhenCaseIsDifferent() {
        HeroeService.Heroe hero = heroeService.findByName("IRON MAN");
        assertNotNull(hero);
        assertEquals("iron man", hero.name());
    }

    @Test
    void findByName_ShouldReturnNull_WhenHeroDoesNotExist() {
        HeroeService.Heroe hero = heroeService.findByName("Batman"); // DC hero
        assertNull(hero);
    }

    @Test
    void findByGroup_ShouldReturnHeroes_WhenGroupExists() {
        String groupName = "X-Men";
        List<HeroeService.Heroe> heroes = heroeService.findByGroup(groupName);

        assertNotNull(heroes);
        assertFalse(heroes.isEmpty());
        assertTrue(heroes.stream().allMatch(h -> h.group().equalsIgnoreCase(groupName)));
    }

    @Test
    void findByGroup_ShouldReturnEmptyList_WhenGroupDoesNotExist() {
        List<HeroeService.Heroe> heroes = heroeService.findByGroup("Justice League");
        assertNotNull(heroes);
        assertTrue(heroes.isEmpty());
    }

    @Test
    void findByGroup_ShouldBeCaseInsensitive() {
        List<HeroeService.Heroe> heroesUpper = heroeService.findByGroup("LOS VENGADORES");
        List<HeroeService.Heroe> heroesLower = heroeService.findByGroup("los vengadores");

        assertEquals(heroesUpper.size(), heroesLower.size());
        assertFalse(heroesUpper.isEmpty());
    }
}