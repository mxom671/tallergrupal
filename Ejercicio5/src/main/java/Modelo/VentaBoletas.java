package Modelo;

public class VentaBoletas {
    Boletas[] ventas;
    int numVentas;

    public VentaBoletas(int n) {
        ventas = new Boletas[n];
        numVentas = 0;
    }

    public void agregarVenta(Boletas b) {
        if (numVentas < ventas.length) {
            ventas[numVentas] = b;
            numVentas++;
        }
    }

    public double totalPromotora(String promotora) {
        double total = 0;
        for (int i = 0; i < numVentas; i++) {
            if (ventas[i] != null && ventas[i].promotora.equalsIgnoreCase(promotora)) {
                total += ventas[i].calcularValor();
            }
        }
        return total;
    }

    public String funcionMasVendida() {
        int c35 = 0, c3d = 0;
        for (int i = 0; i < numVentas; i++) {
            if (ventas[i] == null) continue;
            if ("35mm".equalsIgnoreCase(ventas[i].tipoFuncion)) c35 += ventas[i].numBoletas;
            else if ("3D".equalsIgnoreCase(ventas[i].tipoFuncion)) c3d += ventas[i].numBoletas;
        }
        if (c35 > c3d) return "35mm";
        if (c3d > c35) return "3D";
        return "Empate";
    }

    public void mostrarTodas() {
        for (int i = 0; i < numVentas; i++) {
            System.out.println("---- Venta " + (i+1) + " ----");
            ventas[i].mostrarInfo();
        }
    }
}
