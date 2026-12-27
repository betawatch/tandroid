// default package

import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class z0h extends IOException {
    public static z0h a() {
        return new z0h("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static z0h b() {
        return new z0h("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static z0h c() {
        return new z0h("Protocol message had invalid UTF-8.");
    }
}
