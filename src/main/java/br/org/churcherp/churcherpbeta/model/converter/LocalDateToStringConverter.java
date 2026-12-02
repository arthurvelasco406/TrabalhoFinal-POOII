package br.org.churcherp.churcherpbeta.model.converter;

import br.org.churcherp.churcherpbeta.util.ConversorData;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Converter(autoApply = true)
public class LocalDateToStringConverter implements AttributeConverter<LocalDate, String> {

    public LocalDateToStringConverter(){
        super();
    }

    @Override
    public String convertToDatabaseColumn(LocalDate data) {
        if (data == null){
            return null;
        }

        return ConversorData.converterLocalDate(data);
    }

    @Override
    public LocalDate convertToEntityAttribute(String data) {
        if (data == null){
            return null;
        }

        return ConversorData.converterData(data);
    }
}
