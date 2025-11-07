public class Main {
    public static void main(String[] args) {
        EditorTexto e = new EditorTexto();
        System.out.println(e);
        e.escribir("A");
        e.escribir("B");
        e.escribir("C");
        e.moverCursor(1);
        e.escribir("1");
        e.moverCursor(e.getContenido().length());
        e.escribir(" DEF");
        e.cambiarFormato("negrita");
        e.borrar(2);
        e.cambiarFormato("cursiva");
        System.out.println("Después operaciones:");
        System.out.println(e);
        for (int i = 0; i < 10; i++) {
            boolean ok = e.deshacer();
            System.out.println("Deshacer " + (i + 1) + ": " + (ok ? "OK" : "Nada que deshacer"));
            System.out.println(e);
        }
    }
}
