package com.example.springMCP;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class HeroeService {
    public record Heroe(Long id, String name, String group) {
    }
    private final List<Heroe> heroes = Arrays.asList(
            new Heroe(1L,"spiderman","Los Vengadores"),
            new Heroe(2L,"iron man","Los Vengadores"),
            new Heroe(3L,"capitan america","Los Vengadores"),
            new Heroe(4L,"thor","Los Vengadores"),
            new Heroe(5L,"hulk","Los Vengadores"),
            new Heroe(6L,"black widow","Los Vengadores"),
            new Heroe(7L,"hawkeye","Los Vengadores"),
            new Heroe(8L,"doctor strange","Los Vengadores"),
            new Heroe(9L,"black panther","Los Vengadores"),
            new Heroe(10L,"scarlet witch","Los Vengadores"),
            new Heroe(11L,"vision","Los Vengadores"),
            new Heroe(12L,"ant man","Los Vengadores"),
            new Heroe(13L,"wasp","Los Vengadores"),
            new Heroe(14L,"falcon","Los Vengadores"),
            new Heroe(15L,"winter soldier","Los Vengadores"),
            new Heroe(16L,"captain marvel","Los Vengadores"),
            new Heroe(17L,"war machine","Los Vengadores"),
            new Heroe(18L,"spider woman","Los Vengadores"),
            new Heroe(19L,"nova",""),
            new Heroe(20L,"deadpool",""),
            new Heroe(21L,"wolverine","X-Men"),
            new Heroe(22L,"profesor x","X-Men"),
            new Heroe(23L,"cyclops","X-Men"),
            new Heroe(24L,"storm","X-Men"),
            new Heroe(25L,"beast","X-Men"),
            new Heroe(26L,"rogue","X-Men"),
            new Heroe(27L,"nightcrawler","X-Men"),
            new Heroe(28L,"jean grey","X-Men"),
            new Heroe(29L,"gambit","X-Men"),
            new Heroe(30L,"jubilee","X-Men"),
            new Heroe(31L,"colossus","X-Men"),
            new Heroe(32L,"kitty pryde","X-Men"),
            new Heroe(33L,"iceman","X-Men"),
            new Heroe(34L,"archangel","X-Men"),
            new Heroe(35L,"bishop","X-Men"),
            new Heroe(36L,"emma frost","X-Men"),
            new Heroe(37L,"psylocke","X-Men"),
            new Heroe(38L,"magneto",""),
            new Heroe(39L,"dead girl",""),
            new Heroe(40L,"multiple man","X-Men"),
            new Heroe(41L,"mr fantastic","Los 4 Fantásticos"),
            new Heroe(42L,"mujer invisible","Los 4 Fantásticos"),
            new Heroe(43L,"la cosa","Los 4 Fantásticos"),
            new Heroe(44L,"antorcha humana","Los 4 Fantásticos"),
            new Heroe(45L,"silver surfer",""),
            new Heroe(46L,"galactus",""),
            new Heroe(47L,"medusa","Inhumanos"),
            new Heroe(48L,"black bolt","Inhumanos"),
            new Heroe(49L,"crystal","Inhumanos"),
            new Heroe(50L,"gorgon","Inhumanos"),
            new Heroe(51L,"karnak","Inhumanos"),
            new Heroe(52L,"quake","S.H.I.E.L.D."),
            new Heroe(53L,"maria hill","S.H.I.E.L.D."),
            new Heroe(54L,"nick fury","S.H.I.E.L.D."),
            new Heroe(55L,"mockingbird","S.H.I.E.L.D."),
            new Heroe(56L,"luke cage","Defenders"),
            new Heroe(57L,"daredevil","Defenders"),
            new Heroe(58L,"jessica jones","Defenders"),
            new Heroe(59L,"iron fist","Defenders"),
            new Heroe(60L,"punisher",""),
            new Heroe(61L,"ghost rider",""),
            new Heroe(62L,"blade",""),
            new Heroe(63L,"she hulk","Los Vengadores"),
            new Heroe(64L,"ms marvel","Young Avengers"),
            new Heroe(65L,"kate bishop","Young Avengers"),
            new Heroe(66L,"hulkling","Young Avengers"),
            new Heroe(67L,"wiccan","Young Avengers"),
            new Heroe(68L,"speed","Young Avengers"),
            new Heroe(69L,"patriot","Young Avengers"),
            new Heroe(70L,"america chavez","Young Avengers"),
            new Heroe(71L,"star-lord","Guardianes de la Galaxia"),
            new Heroe(72L,"gamora","Guardianes de la Galaxia"),
            new Heroe(73L,"drax","Guardianes de la Galaxia"),
            new Heroe(74L,"rocket raccoon","Guardianes de la Galaxia"),
            new Heroe(75L,"groot","Guardianes de la Galaxia"),
            new Heroe(76L,"mantis","Guardianes de la Galaxia"),
            new Heroe(77L,"nebula","Guardianes de la Galaxia"),
            new Heroe(78L,"adam warlock","Guardianes de la Galaxia"),
            new Heroe(79L,"yondu","Guardianes de la Galaxia"),
            new Heroe(80L,"valkyrie",""),
            new Heroe(81L,"thor girl",""),
            new Heroe(82L,"squirrel girl",""),
            new Heroe(83L,"moon knight",""),
            new Heroe(84L,"echo",""),
            new Heroe(85L,"shang-chi",""),
            new Heroe(86L,"eta",""),
            new Heroe(87L,"quicksilver","X-Men"),
            new Heroe(88L,"red guardian",""),
            new Heroe(89L,"rescue","Los Vengadores"),
            new Heroe(90L,"phoenix","X-Men"),
            new Heroe(91L,"miles morales","Spider-Verse"),
            new Heroe(92L,"gwen stacy","Spider-Verse"),
            new Heroe(93L,"spider man 2099","Spider-Verse"),
            new Heroe(94L,"spider ham","Spider-Verse"),
            new Heroe(95L,"scarlet spider","Spider-Verse"),
            new Heroe(96L,"ironheart",""),
            new Heroe(97L,"america","Young Avengers"),
            new Heroe(98L,"wonder man","Los Vengadores"),
            new Heroe(99L,"havok","X-Men"),
            new Heroe(100L,"silver sable",""),
            new Heroe(101L,"super Lopez","Mi Casa")
    );

    @Tool(description = "Lista todos los superheroes de marvel")
    public List<Heroe> findAll() {
        return heroes;
    }

    //Buscar un heroe solo
    @Tool(description = "Busca un heroe de marvel por su nombre")
    public Heroe findByName(String name) {
        return heroes.stream().filter(heroe -> heroe.name().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
    //Buscar por grupo
    @Tool(description = "Busca un heroe de marvel por su grupo")
    public List<Heroe> findByGroup(String group) {
        return heroes.stream().filter(heroe -> heroe.group().equalsIgnoreCase(group)).toList();
    }
}
