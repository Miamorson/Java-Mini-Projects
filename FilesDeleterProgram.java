import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;



public class FilesDeleterProgram {

    public static void main(String[] args) {
       
        Path pathToDelete = Paths.get("C:\\Users\\Admin\\Documents\\gold.txt");
        
        try {
            
            if (Files.exists(pathToDelete)) {
                
                Files.delete(pathToDelete);
                
                System.out.println("File or Directory deleted successfully!");
                
                        
                
            }
            else {
                System.out.println("File or Directory does not exist!");
            }
        }
        catch(IOException e) {
            
            System.err.println("Failes to delete file or directory!" + e.getMessage());
        }
    }
}