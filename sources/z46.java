// default package

import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class z46 extends IOException {
    public boolean a;

    public static z46 a() {
        return new z46("Protocol message had invalid UTF-8.");
    }

    public static y46 b() {
        return new y46("Protocol message tag had invalid wire type.");
    }

    public static z46 c() {
        return new z46("CodedInputStream encountered a malformed varint.");
    }

    public static z46 d() {
        return new z46("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static z46 e() {
        return new z46("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
