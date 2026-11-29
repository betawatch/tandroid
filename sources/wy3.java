// default package

import java.io.IOException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class wy3 {
    public static final xy3 a;

    static {
        try {
            a = new xy3();
        } catch (IOException e) {
            et3.f("Unable to open emoji.pack", e);
        }
    }
}
