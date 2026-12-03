// default package

import java.io.IOException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
