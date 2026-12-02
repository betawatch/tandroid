// default package

import java.io.IOException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class wv5 extends IOException {
    public boolean a;

    public static wv5 a() {
        return new wv5("Protocol message had invalid UTF-8.");
    }

    public static vv5 b() {
        return new vv5("Protocol message tag had invalid wire type.");
    }

    public static wv5 c() {
        return new wv5("CodedInputStream encountered a malformed varint.");
    }

    public static wv5 d() {
        return new wv5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static wv5 e() {
        return new wv5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
