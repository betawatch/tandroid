// default package

import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class v4f extends IOException {
    public static v4f a() {
        return new v4f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static v4f b() {
        return new v4f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static v4f c() {
        return new v4f("Protocol message had invalid UTF-8.");
    }
}
