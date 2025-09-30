package Modelo;

public class Boletas {
    String comprador;
    String promotora;
    String tipoFuncion;
    int numBoletas;
    boolean tieneTarjeta;

    public Boletas(String comprador, String promotora, String tipoFuncion, int numBoletas, boolean tieneTarjeta) {
        this.comprador = comprador;
        this.promotora = normalizarPromotora(promotora);
        this.tipoFuncion = normalizarTipo(tipoFuncion);
        this.numBoletas = numBoletas;
        this.tieneTarjeta = tieneTarjeta;
    }

    private String normalizarPromotora(String p) {
        if (p == null) return "";
        String s = p.trim().toLowerCase();
        if (s.contains("cine") || s.contains("colombia")) return "Cine Colombia";
        if (s.contains("royal") || s.contains("film")) return "Royal Films";
        return capitalizarPalabras(p.trim());
    }

    private String normalizarTipo(String t) {
        if (t == null) return "";
        String s = t.trim().toLowerCase().replace(" ", "");
        if (s.contains("3d")) return "3D";
        if (s.contains("35")) return "35mm";
        return t.trim();
    }

    private String capitalizarPalabras(String s) {
        String[] parts = s.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (parts[i].length() == 0) continue;
            String w = parts[i];
            sb.append(Character.toUpperCase(w.charAt(0)));
            if (w.length() > 1) sb.append(w.substring(1).toLowerCase());
            if (i < parts.length - 1) sb.append(" ");
        }
        return sb.toString();
    }

    public double calcularValor() {
        double precio = 0;
        if (promotora.equalsIgnoreCase("Cine Colombia")) {
            if (tipoFuncion.equalsIgnoreCase("35mm")) precio = 8000;
            else if (tipoFuncion.equalsIgnoreCase("3D")) precio = 9500;
        } else if (promotora.equalsIgnoreCase("Royal Films")) {
            if (tipoFuncion.equalsIgnoreCase("35mm")) precio = 6500;
            else if (tipoFuncion.equalsIgnoreCase("3D")) precio = 8500;
        }
        double total = precio * numBoletas;
        if (tieneTarjeta) total = total * 0.9;
        return total;
    }

    public void mostrarInfo() {
        System.out.println("Comprador: " + comprador);
        System.out.println("Promotora: " + promotora);
        System.out.println("Tipo funcion: " + tipoFuncion);
        System.out.println("Numero de boletas: " + numBoletas);
        System.out.println("Tiene tarjeta: " + (tieneTarjeta ? "Si" : "No"));
        System.out.println("Valor total: " + calcularValor());
    }
}
