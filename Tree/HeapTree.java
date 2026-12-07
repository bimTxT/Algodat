public class HeapTree {
    private int[] heap;
    private int ukuran;
    private int kapasitas;

    public HeapTree(int kapasitas) {
        this.kapasitas = kapasitas;
        this.heap = new int[kapasitas];
        this.ukuran = 0;
    }

    public void insert(int nilai) {
        if (this.ukuran == this.kapasitas) {
            return;
        }
        this.heap[this.ukuran] = nilai;
        this.ukuran++;
        geserAtas(this.ukuran - 1);
    }

    private void geserAtas(int idx) {
        while (idx > 0) {
            int induk = (idx - 1) / 2;
            if (this.heap[idx] <= this.heap[induk]) {
                break;
            }
            tukar(idx, induk);
            idx = induk;
        }
    }

    public int extractMax() {
        if (this.ukuran == 0) {
            return -1;
        }
        int akar = this.heap[0];
        this.heap[0] = this.heap[this.ukuran - 1];
        this.ukuran--;
        geserBawah(0);
        return akar;
    }

    private void geserBawah(int idx) {
        int terbesar = idx;
        int kiri = 2 * idx + 1;
        int kanan = 2 * idx + 2;
        if (kiri < this.ukuran && this.heap[kiri] > this.heap[terbesar]) {
            terbesar = kiri;
        }
        if (kanan < this.ukuran && this.heap[kanan] > this.heap[terbesar]) {
            terbesar = kanan;
        }
        if (terbesar != idx) {
            tukar(idx, terbesar);
            geserBawah(terbesar);
        }
    }

    private void tukar(int a, int b) {
        int temp = this.heap[a];
        this.heap[a] = this.heap[b];
        this.heap[b] = temp;
    }

    public void preOrder(int idx) {
        if (idx >= this.ukuran) {
            return;
        }
        System.out.print(this.heap[idx] + " ");
        preOrder(2 * idx + 1);
        preOrder(2 * idx + 2);
    }

    public void postOrder(int idx) {
        if (idx >= this.ukuran) {
            return;
        }
        postOrder(2 * idx + 1);
        postOrder(2 * idx + 2);
        System.out.print(this.heap[idx] + " ");
    }

    public void inOrder(int idx) {
        if (idx >= this.ukuran) {
            return;
        }
        inOrder(2 * idx + 1);
        System.out.print(this.heap[idx] + " ");
        inOrder(2 * idx + 2);
    }

    public void levelOrder() {
        for (int i = 0; i < this.ukuran; i++) {
            System.out.print(this.heap[i] + " ");
        }
    }
}
