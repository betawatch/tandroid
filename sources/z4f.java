// default package

import java.io.IOException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class z4f extends IOException {
    public static z4f a() {
        return new z4f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static z4f b() {
        return new z4f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static z4f c() {
        return new z4f("Protocol message had invalid UTF-8.");
    }
}
