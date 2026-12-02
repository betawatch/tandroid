// default package

import java.io.IOException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class zy3 {
    public static final az3 a;

    static {
        try {
            a = new az3();
        } catch (IOException e) {
            dt3.f("Unable to open emoji.pack", e);
        }
    }
}
