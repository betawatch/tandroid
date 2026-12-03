// default package

import java.io.IOException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class vv5 extends IOException {
    public boolean a;

    public static vv5 a() {
        return new vv5("Protocol message had invalid UTF-8.");
    }

    public static uv5 b() {
        return new uv5("Protocol message tag had invalid wire type.");
    }

    public static vv5 c() {
        return new vv5("CodedInputStream encountered a malformed varint.");
    }

    public static vv5 d() {
        return new vv5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static vv5 e() {
        return new vv5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
