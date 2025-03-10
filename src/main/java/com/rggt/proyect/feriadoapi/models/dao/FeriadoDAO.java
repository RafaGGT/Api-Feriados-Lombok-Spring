package com.rggt.proyect.feriadoapi.models.dao;

import com.rggt.proyect.feriadoapi.models.dto.FeriadoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Repository
public class FeriadoDAO {
    @Autowired //Inyectamos restTemplate para la conexion con la api
    private RestTemplate restTemplate;

    //Url de la api de feriados
    private final String urlApi = "https://api.boostr.cl/holidays.json";

    //Realizamos la consulta externa
    public List<FeriadoDTO> getFeriados() {
        //Iniciamos una lista vacia que contendra los datos
        List<FeriadoDTO> listFeriados = new ArrayList<>();

        //Solicitud HTTP a la API
        ResponseEntity<FeriadoDTO> response = restTemplate.exchange(
                urlApi, //La url
                HttpMethod.GET, //El metodo HTTP (Solicitud GET)
                null, // Cuerpo de la solicitud, null ya que es una petición GET y no enviamos datos
                FeriadoDTO.class //Respuesta esperada(como objeto Clase FeriadoDTO)
        );
        //Añadimos la respuesta de la API a la lista
        listFeriados.add(response.getBody());

        //Retorna la lista de feriados
        return listFeriados;
    }
}
