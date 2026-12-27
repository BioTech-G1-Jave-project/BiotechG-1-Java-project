import java.io.IOException;
import java.nio.channels.*;
import java.nio.file.*;
/** Prevents separate application/setup/backup processes from accessing the same state concurrently. */
public final class StateLock implements AutoCloseable {
    private final FileChannel channel;
    private final FileLock lock;
    private StateLock(FileChannel channel, FileLock lock){this.channel=channel;this.lock=lock;}
    public static StateLock acquire(Path data)throws IOException{
        Path target=data.toAbsolutePath().normalize();Files.createDirectories(target.getParent());
        Path file=target.resolveSibling(target.getFileName()+".lock");
        FileChannel ch=FileChannel.open(file,StandardOpenOption.CREATE,StandardOpenOption.WRITE);
        try {FileLock l=ch.tryLock();if(l==null)throw new IOException("State is in use. Stop the other server or setup process first.");return new StateLock(ch,l);}
        catch(IOException|RuntimeException e){ch.close();throw e;}
    }
    @Override public void close()throws IOException{try{lock.release();}finally{channel.close();}}
}
