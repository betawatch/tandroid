// default package

import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class x4f extends IOException {
    public static x4f a() {
        return new x4f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static x4f b() {
        return new x4f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static x4f c() {
        return new x4f("Protocol message had invalid UTF-8.");
    }
}
