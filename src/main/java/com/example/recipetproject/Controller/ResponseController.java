package com.example.recipetproject.Controller;
import com.example.recipetproject.Dto.CategoryDto;
import com.example.recipetproject.Dto.ResponseDto;
import com.example.recipetproject.Repository.ResponseRepository;
import com.example.recipetproject.Service.MapStructImp;
import com.example.recipetproject.model.Response;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/response")
public class ResponseController {
    private final ResponseRepository responseRepository;
    private final MapStructImp mapStructImp;

    public ResponseController(ResponseRepository responseRepository, MapStructImp mapStructImp) {
        this.responseRepository = responseRepository;
        this.mapStructImp = mapStructImp;
    }
    @GetMapping("/getALL")
    public List<Response> getAll()
    {
        return responseRepository.findAll();
   }
    @GetMapping("/getALLDto")
    public List<ResponseDto> getAllDto()
    {
        return mapStructImp.toResponseDto(responseRepository.findAll());
    }
  @PostMapping("/post")
  public Response addResponse(@RequestBody Response response)
  {
      Response newResponse=responseRepository.save(response);
       return newResponse;
   }
 @PostMapping("/postDto")
 public ResponseDto addResponseDto(@RequestBody ResponseDto responseDto) {
     Response response = mapStructImp.toResponse(responseDto);
     Response saved = responseRepository.save(response);
     return mapStructImp.toResponseDto(saved);
 }


}
