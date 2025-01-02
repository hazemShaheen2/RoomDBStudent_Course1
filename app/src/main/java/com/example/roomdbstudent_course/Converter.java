package com.example.roomdbstudent_course;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import androidx.room.TypeConverter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Date;

public class Converter {

    @TypeConverter
    public Long toLong(Date date){
        return date.getTime();
    }

    @TypeConverter
    public Date toDate(Long date){
        return new Date(date);
    }

    @TypeConverter
    public static byte[] getBitmapasByteArray(Bitmap bitmap){
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG,0,stream);

        return stream.toByteArray();
    }


   @TypeConverter
    public static Bitmap getByteArrayAsBitmap(byte[] byteArray){
        return BitmapFactory.decodeByteArray(byteArray,0,byteArray.length);
    }


}





