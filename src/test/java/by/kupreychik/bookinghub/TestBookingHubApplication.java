package by.kupreychik.bookinghub;

import org.springframework.boot.SpringApplication;

public class TestBookingHubApplication {

  public static void main(String[] args) {
    SpringApplication.from(BookingHubApplication::main).with(TestcontainersConfiguration.class)
        .run(args);
  }

}
