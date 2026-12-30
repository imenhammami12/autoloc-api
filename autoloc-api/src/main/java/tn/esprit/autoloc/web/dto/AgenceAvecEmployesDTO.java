package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class AgenceAvecEmployesDTO extends AgenceDTO {

    @Valid
    private List<EmployeDTO> employes = new ArrayList<>();
}