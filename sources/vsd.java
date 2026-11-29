// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class vsd extends IOException {
    public static vsd a() {
        return new vsd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static vsd b() {
        return new vsd("Failed to parse the message.");
    }
}
