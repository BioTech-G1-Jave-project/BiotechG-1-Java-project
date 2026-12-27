import java.io.Serializable;
/** An unverified request for in-person password recovery; contains no credentials. */
public record RecoveryRequest(String userId,long requestedAt) implements Serializable {
    private static final long serialVersionUID=1L;
}
