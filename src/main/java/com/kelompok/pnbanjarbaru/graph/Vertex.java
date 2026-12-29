
package com.kelompok.pnbanjarbaru.graph;

import com.kelompok.pnbanjarbaru.model.Putusan;

import java.util.Objects;

public class Vertex {

    private final String id;
    private final Putusan data;

    public Vertex(Putusan data) {

        Objects.requireNonNull(
                data,
                "Data putusan tidak boleh null."
        );

        if (data.getCaseId() == null
                || data.getCaseId().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Case ID tidak boleh kosong."
            );
        }

        this.id = data.getCaseId();
        this.data = data;
    }

    public String getId() {
        return id;
    }

    public Putusan getData() {
        return data;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Vertex)) {
            return false;
        }

        Vertex other = (Vertex) obj;

        return id.equalsIgnoreCase(other.id);
    }

    @Override
    public int hashCode() {
        return id.toUpperCase().hashCode();
    }

    @Override
    public String toString() {

        return "Vertex{" +
                "id='" + id + '\'' +
                ", nomorPerkara='" +
                data.getNomorPerkara() + '\'' +
                '}';
    }
}
