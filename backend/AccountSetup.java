import java.io.Console;
import java.nio.file.Path;
import java.util.Arrays;

/** Run locally with the server stopped. Creates first technician or provisions an existing technician. */
public class AccountSetup {
    public static void main(String[] args) throws Exception {
        Console c=System.console();
        if(c==null) throw new IllegalStateException("Run in an interactive terminal.");
        Path path=Path.of(args.length==0?"data/lab-state.dat":args[0]);
        try(StateLock ignored=StateLock.acquire(path)){
        BackendState state=BackendState.load(path);
        String id=c.readLine("Technician user ID: ");
        User u=state.users.searchUser(id);
        if(u==null) {
            if(!state.users.getUsers().isEmpty()) throw new IllegalArgumentException("Existing data: choose an existing technician ID.");
            u=new Technician(id,c.readLine("Full name: "),c.readLine("Institutional email: "),c.readLine("Department: "),true);
            state.users.addUser(u);
        }
        if(!(u instanceof Technician)||!u.isActive()) throw new IllegalArgumentException("An active technician is required.");
        char[] p=c.readPassword("Password (12–128 characters): "), q=c.readPassword("Confirm password: ");
        try { if(!Arrays.equals(p,q)) throw new IllegalArgumentException("Passwords do not match."); u.setPassword(new String(p),false);state.save(path); }
        finally {Arrays.fill(p,'\0');Arrays.fill(q,'\0');}
        System.out.println("Technician credentials saved. Start the web application and sign in.");
        }
    }
}
