package DataShare2;

import java.util.LinkedHashMap;
import java.util.Objects;

public class DataStoreAsMap {

    private DataStoreAsMap(){};
    private static LinkedHashMap<String, Object> dataMap
    =new LinkedHashMap<String,Object>();

    public static void setValue(String key, Object value){
        dataMap.put(key,value);
    }
    public static  Object getValue(String key)
    {
        return dataMap.get(key);
    }
}
