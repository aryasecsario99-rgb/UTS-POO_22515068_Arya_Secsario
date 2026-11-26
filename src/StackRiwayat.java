public class StackRiwayat {
    private String[] data;
    private int top;
    private int kapasitas;

    public StackRiwayat() {
        this.kapasitas = 10;
        this.data = new String[kapasitas];
        this.top = -1;
    }

    public StackRiwayat(int kapasitas) {
        if (kapasitas <= 0) {
            throw new IllegalArgumentException("Kapasitas harus lebih dari 0");
        }
        this.kapasitas = kapasitas;
        this.data = new String[kapasitas];
        this.top = -1;
    }

    public void push(String aktivitas) {
        if (isFull()) {
            throw new IllegalStateException("Stack penuh, tidak bisa menambah aktivitas");
        }
        if (aktivitas == null || aktivitas.trim().isEmpty()) {
            throw new IllegalArgumentException("Aktivitas tidak boleh kosong");
        }
        top++;
        data[top] = aktivitas;
    }

    public String pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack kosong, tidak bisa mengambil aktivitas");
        }
        String aktivitas = data[top];
        data[top] = null;
        top--;
        return aktivitas;
    }

    public String peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack kosong, tidak bisa melihat aktivitas");
        }
        return data[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == kapasitas - 1;
    }

    public int size() {
        return top + 1;
    }

    public void tampilkan() {
        System.out.println("=== RIWAYAT AKTIVITAS (LIFO) ===");
        if (isEmpty()) {
            System.out.println("Stack kosong.");
        } else {
            System.out.println("Kapasitas: " + kapasitas + " | Terisi: " + size());
            System.out.println("--- Dari Atas (Top) ke Bawah ---");
            for (int i = top; i >= 0; i--) {
                System.out.println("[" + i + "] " + data[i]);
            }
        }
    }

    public int getKapasitas() {
        return kapasitas;
    }

    public int getTop() {
        return top;
    }
}