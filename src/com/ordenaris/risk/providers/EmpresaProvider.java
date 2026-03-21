package com.ordenaris.risk.providers;

import java.time.LocalDate;

public interface EmpresaProvider {
    LocalDate getFechaConstitucion(String empresaId);
}
