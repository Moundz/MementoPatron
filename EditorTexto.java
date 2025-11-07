import java.util.ArrayDeque;
import java.util.Deque;

public class EditorTexto {
    private String contenido;
    private int cursor;
    private String formato;
    private final Deque<Memento> history = new ArrayDeque<>();

    public EditorTexto() {
        this.contenido = "";
        this.cursor = 0;
        this.formato = "normal";
    }

    public static final class Memento {
        private final String contenido;
        private final int cursor;
        private final String formato;
        private Memento(String c, int pos, String f) {
            this.contenido = c;
            this.cursor = pos;
            this.formato = f;
        }
    }

    private void guardar() {
        history.addFirst(new Memento(contenido, cursor, formato));
        if (history.size() > 10) history.removeLast();
    }

    public void escribir(String texto) {
        if (texto == null || texto.isEmpty()) return;
        guardar();
        String before = contenido.substring(0, cursor);
        String after = contenido.substring(cursor);
        contenido = before + texto + after;
        cursor += texto.length();
    }

    public void borrar(int numCaracteres) {
        if (numCaracteres <= 0) return;
        if (numCaracteres > cursor) return;
        guardar();
        int start = cursor - numCaracteres;
        String before = contenido.substring(0, start);
        String after = contenido.substring(cursor);
        contenido = before + after;
        cursor = start;
    }

    public void cambiarFormato(String formato) {
        if (formato == null) return;
        String f = formato.toLowerCase();
        if (!f.equals("normal") && !f.equals("negrita") && !f.equals("cursiva")) return;
        guardar();
        this.formato = f;
    }

    public void moverCursor(int posicion) {
        int pos = Math.max(0, Math.min(posicion, contenido.length()));
        guardar();
        this.cursor = pos;
    }

    public boolean deshacer() {
        if (history.isEmpty()) return false;
        Memento m = history.removeFirst();
        this.contenido = m.contenido;
        this.cursor = m.cursor;
        this.formato = m.formato;
        return true;
    }

    public String getContenido() { return contenido; }
    public int getCursor() { return cursor; }
    public String getFormato() { return formato; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Contenido: \"").append(contenido).append("\"\n");
        sb.append("Cursor: ").append(cursor).append("\n");
        sb.append("Formato: ").append(formato);
        return sb.toString();
    }
}
