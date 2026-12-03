// default package

import java.io.IOException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
