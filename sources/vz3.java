// default package

import java.io.IOException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
