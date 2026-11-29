// default package

import java.io.IOException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class wt5 extends IOException {
    public boolean a;

    public static wt5 a() {
        return new wt5("Protocol message had invalid UTF-8.");
    }

    public static vt5 b() {
        return new vt5("Protocol message tag had invalid wire type.");
    }

    public static wt5 c() {
        return new wt5("CodedInputStream encountered a malformed varint.");
    }

    public static wt5 d() {
        return new wt5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static wt5 e() {
        return new wt5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
