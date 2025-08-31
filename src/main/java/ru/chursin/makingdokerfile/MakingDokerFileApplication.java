package ru.chursin.makingdokerfile;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Random;

@SpringBootApplication
public class MakingDokerFileApplication {

    private static final List<String> PHRASES = List.of(
            "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa",
            "bbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb",
            "ccccccccccccccccccccccccccccccccccccccccccc",
            "ddddddddddddddddddddddddddddddddddddddddddd"
    );

    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        SpringApplication.run(MakingDokerFileApplication.class, args);

        while(true) {
            String randomPhrase = PHRASES.get(RANDOM.nextInt(PHRASES.size()));
            System.out.println(randomPhrase);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
