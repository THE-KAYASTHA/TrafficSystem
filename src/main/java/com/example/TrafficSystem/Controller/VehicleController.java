import com.example.TrafficSystem.DTOs.RequestDto.VehicleRequestDTO;
import com.example.TrafficSystem.DTOs.ResponseDto.VehicleResponseDTO;
import com.example.TrafficSystem.Services.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService service;

    // CREATE
    @PostMapping
    public VehicleResponseDTO createVehicle(
            @RequestBody VehicleRequestDTO dto) {

        return service.createVehicle(dto);
    }

    // GET BY ID
    @GetMapping("/{vehicleNumber}")
    public VehicleResponseDTO getVehicleById(
            @PathVariable String vehicleNumber) {

        return service.getVehicleById(vehicleNumber);
    }

    // GET ALL
    @GetMapping
    public List<VehicleResponseDTO> getAllVehicles() {

        return service.getAllVehicles();
    }

    // UPDATE
    @PutMapping("/{vehicleNumber}")
    public VehicleResponseDTO updateVehicle(
            @PathVariable String vehicleNumber,
            @RequestBody VehicleRequestDTO dto) {

        return service.updateVehicle(vehicleNumber, dto);
    }

    // DELETE
    @DeleteMapping("/{vehicleNumber}")
    public String deleteVehicle(
            @PathVariable String vehicleNumber) {

        return service.deleteVehicle(vehicleNumber);
    }
}