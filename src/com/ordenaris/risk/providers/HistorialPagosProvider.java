package com.ordenaris.risk.providers;

public interface HistorialPagosProvider {
    boolean tieneDeudaMayor90Dias(String empresaId);
    boolean historialExcelente(String empresaId);
}
