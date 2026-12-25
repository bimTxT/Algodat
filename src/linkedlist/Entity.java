package linkedlist;

import java.util.Objects;

/**
 * Pembungkus data generik berbasis {@link Object} untuk disimpan di dalam {@link Node}.
 */
public class Entity {
    /** Nilai data bebas yang disimpan di dalam entitas ini. */
    public Object bebas;

    /**
     * Membuat instance {@code Entity} baru dengan nilai tertentu.
     *
     * @param bebas nilai data yang akan disimpan
     */
    public Entity(Object bebas) {
        this.bebas = bebas;
    }

    /**
     * Membandingkan kesamaan nilai {@code bebas} dengan objek lain secara aman terhadap {@code null}.
     * Jika objek pembanding berupa {@code Entity}, perbandingan dilakukan pada field {@code bebas}.
     *
     * @param obj objek yang akan dibandingkan
     * @return {@code true} jika bernilai sama, {@code false} jika berbeda
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Entity) {
            return Objects.equals(this.bebas, ((Entity) obj).bebas);
        }
        return Objects.equals(this.bebas, obj);
    }

    /**
     * Menghasilkan kode hash berdasarkan nilai field {@code bebas}.
     *
     * @return nilai hash entitas
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(this.bebas);
    }

    /**
     * Mengembalikan representasi string dari nilai field {@code bebas}.
     *
     * @return string representasi data
     */
    @Override
    public String toString() {
        return String.valueOf(this.bebas);
    }
}
