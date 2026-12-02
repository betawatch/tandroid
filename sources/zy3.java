// default package

import java.io.IOException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
