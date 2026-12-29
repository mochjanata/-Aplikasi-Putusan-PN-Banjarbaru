
package com.kelompok.pnbanjarbaru.graph;

import java.util.Objects;

public class Edge {

    private final Vertex sumber;
    private final Vertex tujuan;
    private final double bobot;

    public Edge(
            Vertex sumber,
            Vertex tujuan,
            double bobot
    ) {

        this.sumber = Objects.requireNonNull(
                sumber,
                "Vertex sumber tidak boleh null."
        );

        this.tujuan = Objects.requireNonNull(
                tujuan,
                "Vertex tujuan tidak boleh null."
        );

        if (sumber.equals(tujuan)) {
            throw new IllegalArgumentException(
                    "Self-loop tidak diperbolehkan."
            );
        }

        if (!Double.isFinite(bobot) || bobot <= 0) {
            throw new IllegalArgumentException(
                    "Bobot harus berupa angka positif dan valid."
            );
        }

        this.bobot = bobot;
    }

    public Vertex getSumber() {
        return sumber;
    }

    public Vertex getTujuan() {
        return tujuan;
    }

    public double getBobot() {
        return bobot;
    }

    @Override
    public String toString() {
        return sumber.getId()
                + " -- "
                + tujuan.getId()
                + " (Bobot: "
                + bobot
                + ")";
    }
}
