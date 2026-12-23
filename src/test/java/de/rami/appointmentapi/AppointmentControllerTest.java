package de.rami.appointmentapi;



import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import de.rami.appointmentapi.domain.AppointmentEntity;
import de.rami.appointmentapi.repository.AppointmentRepository;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AppointmentControllerTest {

    @Autowired
    private AppointmentRepository repository;
    @Autowired
    private MockMvc mvc;

    @BeforeEach
    void cleanDatabase() {
        repository.deleteAll();
    }

    @Test
    void createAppointmentReturns201() throws Exception
    {
        mvc.perform(post("/appointments")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"patientName" : "Rami",
                         "doctorName" : "Dr. Noor",
                         "start" : "2026-12-22T11:00:00",
                         "durationMinutes" : 25
                        }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.patientName").value("Rami")
                );

    }

    @Test
    void createAppointmentWithBlankNameReturns400() throws Exception
    {
        mvc.perform(post("/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {"patientName" : "",
                         "doctorName" : "Dr. Noor",
                         "start" : "2026-12-22T11:00:00",
                         "durationMinutes" : 25
                        }
                        """))
                .andExpect(status().isBadRequest()
                );
    }



    @Test
    void appointmentsReturnsList() throws Exception {
        repository.save(new AppointmentEntity(
                "John Doe", "Dr. Example",
                LocalDateTime.of(2026, 12, 24, 9, 0), 30));

        mvc.perform(get("/appointments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].patientName").value("John Doe"));
    }

    @Test
    void unknownAppointmentReturns404() throws Exception {
        mvc.perform(get("/appointments/999"))
                .andExpect(status().isNotFound());
    }
}
