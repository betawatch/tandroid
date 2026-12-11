// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class w6e {
    public static final w6e b;
    public static final w6e c;
    public final CancellationException a;

    static {
        if (mif.d) {
            c = null;
            b = null;
        } else {
            c = new w6e(null);
            b = new w6e(null);
        }
    }

    public w6e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
