import org.apache.commons.lang3.text.WordUtils;
import org.apache.commons.lang3.StringUtils;

/**
 * Formatea nombres y los escribe o devuelve en el formato correcto
 * 
 * @author Marina 
 * @version 1.0
 */
public class FormateadorNombres{
    
    /**
     * Método para corregir la escritura de los nombres
     */
    public String formatearNombres(String nombre){
        String resultado;
        
        if (StringUtils.isBlank(nombre)){
            resultado = null;
        }else{
            resultado = WordUtils.capitalizeFully(nombre);
        }
        
        return resultado; 
    }
    
}