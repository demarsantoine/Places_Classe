import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonClassManager {

    private final ObjectMapper mapper = new ObjectMapper();
    private final File file = new File("my_classes.json");


    public void saveClass (Class c) throws Exception{
        mapper.writeValue(file, c);
    }

    public void saveClasses (ArrayList<Class> classes) throws Exception{
        mapper.writeValue(file, classes);
    }


    public Class loadClass () throws IOException {
        if (!file.exists()){
            return null;
        }
        return mapper.readValue(file,Class.class);
    }

    public ArrayList<Class> loadClasses () throws IOException {
        if (!file.exists()){
            return new ArrayList<>();
        }
        return mapper.readValue(file, new TypeReference<ArrayList<Class>>() {});
    }
}
