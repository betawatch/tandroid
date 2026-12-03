// default package

import java.io.IOException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class vz3 {
    public static final wz3 a;

    static {
        try {
            a = new wz3();
        } catch (IOException e) {
            yt3.f("Unable to open emoji.pack", e);
        }
    }
}
