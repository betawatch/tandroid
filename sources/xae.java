// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class xae extends IOException {
    public static xae a() {
        return new xae("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static xae b() {
        return new xae("Failed to parse the message.");
    }
}
