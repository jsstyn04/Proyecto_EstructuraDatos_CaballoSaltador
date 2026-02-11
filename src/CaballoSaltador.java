public class CaballoSaltador {
    public static final int N = 8;
    private int[][] tablero = new int[N + 1][N + 1];
    private boolean exito;
    private final int[][] MOVIMIENTOS = {{2,1},{1,2},{-1,2},{-2,1},{-2,-1},{-1,-2},{1,-2},{2,-1}};
    
    public CaballoSaltador(int x, int y) throws Exception {
        if (x < 1 || x > N || y < 1 || y > N) throw new Exception("Fuera de rango");
        for (int i = 1; i <= N; i++)
            for (int j = 1; j <= N; j++) tablero[i][j] = 0;
        
        tablero[x][y] = 1;
        this.exito = false;
        resolver(x, y, 2);
    }
    
    private void resolver(int x, int y, int paso) {
        if (paso > N * N) {
            exito = true;
            return;
        }
        
        // Heurística de Warnsdorff: ordenar movimientos por accesibilidad
        int[] mejorMovimiento = encontrarMejorMovimiento(x, y);
        
        if (mejorMovimiento != null) {
            int nx = mejorMovimiento[0];
            int ny = mejorMovimiento[1];
            tablero[nx][ny] = paso;
            resolver(nx, ny, paso + 1);
            
            if (!exito) {
                tablero[nx][ny] = 0; // Backtracking
            }
        }
        
        // Si el mejor movimiento no funcionó, probar todos los demás
        if (!exito) {
            for (int k = 0; k < 8; k++) {
                int nx = x + MOVIMIENTOS[k][0];
                int ny = y + MOVIMIENTOS[k][1];
                
                if (esValido(nx, ny)) {
                    tablero[nx][ny] = paso;
                    resolver(nx, ny, paso + 1);
                    if (exito) return;
                    tablero[nx][ny] = 0; // Backtracking puro
                }
            }
        }
    }
    
    private int[] encontrarMejorMovimiento(int x, int y) {
        int minAccesibilidad = 9;
        int[] mejor = null;
        
        for (int k = 0; k < 8; k++) {
            int nx = x + MOVIMIENTOS[k][0];
            int ny = y + MOVIMIENTOS[k][1];
            
            if (esValido(nx, ny)) {
                int accesibilidad = contarMovimientosDisponibles(nx, ny);
                if (accesibilidad < minAccesibilidad) {
                    minAccesibilidad = accesibilidad;
                    mejor = new int[]{nx, ny};
                }
            }
        }
        
        return mejor;
    }
    
    private int contarMovimientosDisponibles(int x, int y) {
        int count = 0;
        for (int k = 0; k < 8; k++) {
            int nx = x + MOVIMIENTOS[k][0];
            int ny = y + MOVIMIENTOS[k][1];
            if (esValido(nx, ny)) count++;
        }
        return count;
    }
    
    private boolean esValido(int x, int y) {
        return (x >= 1 && x <= N && y >= 1 && y <= N && tablero[x][y] == 0);
    }
    
    public int[][] getTablero() { return tablero; }
    public boolean tieneSolucion() { return exito; }
}