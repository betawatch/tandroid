// default package

import java.io.IOException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class wz3 {
    public static final xz3 a;

    static {
        try {
            a = new xz3();
        } catch (IOException e) {
            lq3.e("Unable to open emoji.pack", e);
        }
    }
}
