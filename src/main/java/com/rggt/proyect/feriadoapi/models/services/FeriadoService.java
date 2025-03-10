package com.rggt.proyect.feriadoapi.models.services;

import com.rggt.proyect.feriadoapi.models.dao.FeriadoDAO;
import com.rggt.proyect.feriadoapi.models.dto.FeriadoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeriadoService {

    @Autowired //Inyeccion de la clase DAO
    private FeriadoDAO feriadoDAO;

    //Obtenemos una lista de feriados que obtenemos del dao
    public List<FeriadoDTO> getFeriados() {
        return feriadoDAO.getFeriados();
    }
}
