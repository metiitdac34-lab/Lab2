package app.models;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.stream.Stream;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ShopModel {
    private  ItemInfo[] items;

    public ShopModel(){
        // items = load("")
    }

    public ItemInfo getItemInfo(String name){
        return Stream.of(items)
        .filter(i->i.id().equals(name))
        .findFirst()
        .orElse(null);
    }

    public static void save(String document , ItemInfo[] enteries) throws IOException{
        var serialize = new ObjectMapper();
        try(var output = new FileOutputStream(document){

            serialize.writeValue(output, entries);

        }catch(IOException  e){
            throw new RuntimeException(e);
        }
    }
}
