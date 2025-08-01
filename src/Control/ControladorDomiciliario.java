package Control;

import java.awt.Component;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JFrame;
import modelo.PedidoDAO;
import vista.frmDomiciliario;
/**
 * el ControladorDomiciliario se usa para la gestión de domiciliarios en el sistema.
 * Maneja la interacción entre la vista frmDomiciliario y el modelo PedidoDAO.
 * 
 */

public class ControladorDomiciliario implements ActionListener{
    private frmDomiciliario frmDomi;
    private PedidoDAO pedido;

    /**
     * Constructor principal que recibe la vista como parámetro.
     * 
     * @param frmDomi
     */
    public ControladorDomiciliario(frmDomiciliario frmDomi) {
        this.frmDomi = frmDomi;
        this.pedido = new PedidoDAO(); // Inicialización recomendada para consistencia
    }

    /**
     * Constructor alternativo que crea una nueva instancia de la vista.
     * Útil cuando se necesita instanciar el controlador sin una vista preexistente.
     */
    public ControladorDomiciliario() {
        this.frmDomi = new frmDomiciliario();
        this.pedido = new PedidoDAO();
    }
    
    /**
     * Inicializa la vista y configura los componentes principales.
     * */
    public void inciar(){
         frmDomi.setTitle("Consolidado Semanal");
        frmDomi.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        iniciarListener(frmDomi);
        frmDomi.setVisible(true);
    }
    
    
    @Override
    public void actionPerformed(ActionEvent e) {
    }

    
    
    /**
     * Configura los ActionListeners para todos los botones dentro del contenedor especificado.
     *
     * 
     */
    public void iniciarListener(Container contenedor) {
        for (Component control : contenedor.getComponents()) {
            if (control instanceof JButton) {
                ((JButton) control).addActionListener(this);
            } else if (control instanceof Container) {
                iniciarListener((Container) control);
            }
        }
    }
    
    
}
