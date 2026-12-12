package by.kupreychik.bookinghub;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class BookingHubApplicationTests {

  @Test
  void contextLoads() {
  }

}
