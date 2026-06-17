package com.wbw.Converter;

import org.springframework.core.convert.converter.Converter;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateConverter implements Converter<String, Date> {

    /**
     * Convert the source object of type {@code S} to target type {@code T}.
     *
     * @param source the source object to convert, which must be an instance of {@code S} (never {@code null})
     * @return the converted object, which must be an instance of {@code T} (potentially {@code null})
     * @throws IllegalArgumentException if the source cannot be converted to the desired target type
     */
    private  String datapattern ="yyyy-MM-dd";
    @Override
    public Date convert(String source) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(datapattern);
        try{
            return  simpleDateFormat.parse(source);
        }catch (Exception e){
            throw new IllegalArgumentException("无效日期格式，请使用这种格式"+datapattern);
        }
    }
}
