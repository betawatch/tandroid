// default package

import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class w46 extends IOException {
    public boolean a;

    public static w46 a() {
        return new w46("Protocol message had invalid UTF-8.");
    }

    public static v46 b() {
        return new v46("Protocol message tag had invalid wire type.");
    }

    public static w46 c() {
        return new w46("CodedInputStream encountered a malformed varint.");
    }

    public static w46 d() {
        return new w46("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static w46 e() {
        return new w46("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
