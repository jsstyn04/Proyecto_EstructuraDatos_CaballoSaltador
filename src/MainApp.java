import javax.swing.*;
import java.awt.*;

public class MainApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> iniciarPrograma());
    }
    
    private static void iniciarPrograma() {
        try {
            int x = Integer.parseInt(JOptionPane.showInputDialog("Fila inicial (1-8):"));
            int y = Integer.parseInt(JOptionPane.showInputDialog("Columna inicial (1-8):"));
            
            CaballoSaltador motor = new CaballoSaltador(x, y);
            
            if (motor.tieneSolucion()) {
                JFrame frame = new JFrame("Proyecto Estructura de Datos - Salto del Caballo");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                
                // Panel principal que contendrá todo
                JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
                panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                
                // Agregar el tablero
                TableroGrafico tablero = new TableroGrafico(motor.getTablero());
                panelPrincipal.add(tablero, BorderLayout.CENTER);
                
                // Panel inferior con mensaje y botones
                JPanel panelInferior = new JPanel(new BorderLayout(5, 5));
                
                // Mensaje de éxito
                JLabel mensajeExito = new JLabel("¡Solución encontrada! Todos los saltos completados.", SwingConstants.CENTER);
                mensajeExito.setFont(new Font("Arial", Font.BOLD, 14));
                mensajeExito.setForeground(new Color(0, 128, 0));
                panelInferior.add(mensajeExito, BorderLayout.NORTH);
                
                // Panel de botones
                JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
                
                // Botón para resolver otro caso
                JButton btnNuevo = new JButton("Resolver Nuevo Caso");
                btnNuevo.setFont(new Font("Arial", Font.BOLD, 12));
                btnNuevo.setBackground(new Color(70, 130, 180));
                btnNuevo.setForeground(Color.WHITE);
                btnNuevo.setFocusPainted(false);
                btnNuevo.addActionListener(e -> {
                    frame.dispose();
                    iniciarPrograma();
                });
                
                // Botón para salir
                JButton btnSalir = new JButton("Salir");
                btnSalir.setFont(new Font("Arial", Font.BOLD, 12));
                btnSalir.setBackground(new Color(220, 53, 69));
                btnSalir.setForeground(Color.WHITE);
                btnSalir.setFocusPainted(false);
                btnSalir.addActionListener(e -> System.exit(0));
                
                panelBotones.add(btnNuevo);
                panelBotones.add(btnSalir);
                panelInferior.add(panelBotones, BorderLayout.CENTER);
                
                panelPrincipal.add(panelInferior, BorderLayout.SOUTH);
                
                frame.add(panelPrincipal);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            } else {
                int respuesta = JOptionPane.showConfirmDialog(
                    null,
                    "No se encontró solución para la posición (" + x + ", " + y + ").\n¿Desea intentar con otra posición?",
                    "Sin solución",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
                );
                
                if (respuesta == JOptionPane.YES_OPTION) {
                    iniciarPrograma();
                } else {
                    System.exit(0);
                }
            }
        } catch (NumberFormatException e) {
            int respuesta = JOptionPane.showConfirmDialog(
                null,
                "Error: Debe ingresar números válidos.\n¿Desea intentar de nuevo?",
                "Error de entrada",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.ERROR_MESSAGE
            );
            
            if (respuesta == JOptionPane.YES_OPTION) {
                iniciarPrograma();
            } else {
                System.exit(0);
            }
        } catch (Exception e) {
            int respuesta = JOptionPane.showConfirmDialog(
                null,
                "Error: " + e.getMessage() + "\n¿Desea intentar de nuevo?",
                "Error",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.ERROR_MESSAGE
            );
            
            if (respuesta == JOptionPane.YES_OPTION) {
                iniciarPrograma();
            } else {
                System.exit(0);
            }
        }
    }
}