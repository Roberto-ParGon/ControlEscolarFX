/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlescolarfx.dominio;

import com.google.gson.Gson;
import controlescolarfx.conexion.ConexionAPI;
import controlescolarfx.dto.RespuestaInicioSesion;
import controlescolarfx.pojo.Profesor;
import controlescolarfx.pojo.RespuestaHTTP;
import controlescolarfx.utilidad.Constantes;
import java.net.HttpURLConnection;

/**
 *
 * @author Lenovo
 */
public class InicioSesionImp {

    public static RespuestaInicioSesion verificarCredenciales(String noPesonal, String password) {
        RespuestaInicioSesion respuesta = new RespuestaInicioSesion();
        String URL = Constantes.URL_WS + "autenticacion/administracion";
        String parametros = "noPersonal=" + noPesonal + "&password=" + password;

        RespuestaHTTP respuestaAPI = ConexionAPI.peticionBody(URL, Constantes.METODO_POST, parametros, Constantes.CONTENT_FORM);

        if (respuestaAPI.getCodigo() == HttpURLConnection.HTTP_OK) {
            //Se crea el objeto 
            try {
                Gson gson = new Gson();
                respuesta = gson.fromJson(respuestaAPI.getContenido(), RespuestaInicioSesion.class);
            } catch (Exception e) {
                respuesta.setError(true);
                respuesta.setMensaje(e.getMessage());
            }
        } else {
            //Hubo un error al momento de hacer la petición
            respuesta.setError(true);
            switch (respuestaAPI.getCodigo()) {
                case Constantes.ERROR_MALFORMED_URL:
                    respuesta.setMensaje(Constantes.MSJ_ERROR_URL);
                    break;
                case Constantes.ERROR_PETICION:
                    respuesta.setMensaje(Constantes.MSJ_ERROR_PETICION);
                    break;
                case HttpURLConnection.HTTP_BAD_REQUEST:
                    respuesta.setMensaje(Constantes.MSJ_BAD_REQUEST);
                    break;
                default:
                    respuesta.setMensaje(Constantes.MSJ_DEFAULT_ERROR);
            }
        }
        return respuesta;
    }

}
