import java.nio.file.*;
import java.time.*;
/** Offline, non-overwriting backup. Treat the resulting file as confidential. */
public final class BackupState {
    public static void main(String[] args)throws Exception{
        Path source=Path.of(args.length>0?args[0]:"data/lab-state.dat");
        Path dir=Path.of(args.length>1?args[1]:"backups");
        try(StateLock ignored=StateLock.acquire(source)){
            if(!Files.isRegularFile(source))throw new java.io.IOException("No saved data to back up.");
            BackendState.load(source); // refuse to copy an invalid state as a verified backup
            Files.createDirectories(dir);
            Path destination=dir.resolve("lab-state-"+Instant.now().toString().replace(':','-')+".dat");
            Files.copy(source,destination);
            System.out.println("Backup saved to "+destination.toAbsolutePath());
        }
    }
}
