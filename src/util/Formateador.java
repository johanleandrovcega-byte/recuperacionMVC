package util;

import java.text.DecimalFormat;

public class Formateador {

    public String formatearIMC(double imc) {
        DecimalFormat df = new DecimalFormat("#.00");
        return df.format(imc);
    }
}
