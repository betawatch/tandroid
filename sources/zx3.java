// default package

import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class zx3 {
    public static final ay3 a;

    static {
        try {
            a = new ay3();
        } catch (IOException e) {
            bv3.f("Unable to open emoji.pack", e);
        }
    }
}
