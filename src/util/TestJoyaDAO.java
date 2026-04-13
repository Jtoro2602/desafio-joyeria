package util;

import modelo.dao.JoyaDAO;
import modelo.vo.JoyaVO;

import java.util.List;

public class TestJoyaDAO {

    public static void main(String[] args) {
        JoyaDAO dao = new JoyaDAO();

        JoyaVO joya = new JoyaVO();
        joya.setNombre("Anillo de Plata");
        joya.setMaterial("Plata");
        joya.setPeso(6.5);
        joya.setPrecio(150000);
        joya.setStock(15);

        // INSERTAR  
        boolean insertado = dao.insertar(joya);
        System.out.println("Insertado: " + insertado);

        // ACTUALIZAR
        JoyaVO joyaActualizar = dao.buscarPorId(1);
        if (joyaActualizar != null) {
            joyaActualizar.setPrecio(300000);
            joyaActualizar.setStock(5);

            //boolean actualizado = dao.actualizar(joyaActualizar);
            //System.out.println("Actualizado: " + actualizado);
        }

        // ELIMINAR
        //boolean eliminado = dao.eliminar(1);
        //System.out.println("Eliminado: " + eliminado);
        List<JoyaVO> lista = dao.listar();
        for (JoyaVO j : lista) {
            System.out.println(
                    j.getId() + " - "
                    + j.getNombre() + " - "
                    + j.getMaterial() + " - "
                    + j.getPeso() + " - "
                    + j.getPrecio() + " - "
                    + j.getStock()
            );
        }
    }
}
