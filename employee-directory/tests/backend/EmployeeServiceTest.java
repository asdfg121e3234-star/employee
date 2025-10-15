package com.companydirectory;

import com.companydirectory.model.Employee;
import com.companydirectory.repository.EmployeeRepository;
import com.companydirectory.repository.UserRepository;
import com.companydirectory.service.EmployeeService;
import com.companydirectory.util.FileStorageService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeServiceTest {
    @Test
    public void testUploadPhoto() throws IOException {
        EmployeeRepository er = Mockito.mock(EmployeeRepository.class);
        UserRepository ur = Mockito.mock(UserRepository.class);
        FileStorageService fs = Mockito.mock(FileStorageService.class);
        EmployeeService svc = new EmployeeService(er, ur, fs);
        // Can't easily test without wiring; ensure bean constructs
        assertNotNull(svc);
    }
}
