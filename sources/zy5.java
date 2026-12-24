// default package

import java.io.IOException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class zy5 extends IOException {
    public boolean a;

    public static zy5 a() {
        return new zy5("Protocol message had invalid UTF-8.");
    }

    public static yy5 b() {
        return new yy5("Protocol message tag had invalid wire type.");
    }

    public static zy5 c() {
        return new zy5("CodedInputStream encountered a malformed varint.");
    }

    public static zy5 d() {
        return new zy5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static zy5 e() {
        return new zy5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
