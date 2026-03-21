package com.ordenaris.risk.providers;

import java.math.BigDecimal;

public interface DatosContablesProvider {

    BigDecimal getVentasPromedio(String empresaId);
    BigDecimal getPasivos(String empresaId);
    BigDecimal getActivos(String empresaId);


}
