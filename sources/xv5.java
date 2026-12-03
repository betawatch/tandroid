// default package

import java.io.IOException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class xv5 extends IOException {
    public boolean a;

    public static xv5 a() {
        return new xv5("Protocol message had invalid UTF-8.");
    }

    public static wv5 b() {
        return new wv5("Protocol message tag had invalid wire type.");
    }

    public static xv5 c() {
        return new xv5("CodedInputStream encountered a malformed varint.");
    }

    public static xv5 d() {
        return new xv5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static xv5 e() {
        return new xv5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
