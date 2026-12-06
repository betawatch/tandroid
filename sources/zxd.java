// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class zxd extends IOException {
    public static zxd a() {
        return new zxd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static zxd b() {
        return new zxd("Failed to parse the message.");
    }
}
