import java.io.*;
import java.util.ArrayList;
public class InventoryFileManager {
    public static void saveInventory(ArrayList<Equipment> items,String fileName){write(items,fileName);}
    public static ArrayList<Equipment> loadInventory(String fileName){return read(fileName,Equipment.class);}
    public static void saveConsumables(ArrayList<Consumable> items,String fileName){write(items,fileName);}
    public static ArrayList<Consumable> loadConsumables(String fileName){return read(fileName,Consumable.class);}
    private static void write(ArrayList<?> items,String file){try(ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream(file))){out.writeObject(items);}catch(IOException e){throw new UncheckedIOException(e);}}
    private static <T> ArrayList<T> read(String file,Class<T> type){ArrayList<T> result=new ArrayList<>();if(!new File(file).exists())return result;try(ObjectInputStream in=new ObjectInputStream(new FileInputStream(file))){if(!(in.readObject() instanceof ArrayList<?> list))throw new IOException("Invalid inventory file");for(Object item:list){if(!type.isInstance(item))throw new IOException("Invalid inventory entry");result.add(type.cast(item));}return result;}catch(IOException e){throw new UncheckedIOException(e);}catch(ClassNotFoundException e){throw new IllegalStateException(e);}}
}
