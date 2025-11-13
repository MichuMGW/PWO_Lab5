package org.example.zad2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static java.time.Duration.ofSeconds;
import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

public class Tests {
    User user = new User("Paweł", "Paweł");
//    @BeforeEach
//    void init(){
//        User user = new User("Paweł", "Paweł");
//    }


    //ZAD5.2
    @Test
    @DisplayName("Check if user name or surname is Paweł")
    void groupedAssertions() {
//        User user = new User("Paweł","Paweł");
        assertAll("Transaction quota",
                () -> Assertions.assertEquals("Paweł", user.getName()),
                () -> Assertions.assertEquals("Paweł", user.getSurname())
        );
    }

    String timeout() throws InterruptedException {
        Thread.sleep(1000);
        return "Sleep ended";
    }

    //ZAD5.3
    @Test
    void timeoutExceededWithResult() {
        String result = assertTimeout(ofSeconds(3), () -> {
            return timeout();
        });
        assertEquals("Sleep ended", result);
    }

    @Test
    void timeoutExceeded() {
        String result = assertTimeoutPreemptively(ofSeconds(3), () -> {
            return timeout();
        });
        assertEquals("Sleep ended", result);
    }

//    @Test
//    void timeoutExceededWithResult2() {
//        String result = assertTimeoutPreemptively(ofSeconds(3), () -> {
//            return someRestService.request(request);
//        });
//        assertEquals(200, request.getStatus());
//    }


}
