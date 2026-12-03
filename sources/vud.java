// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vud {
    public static final vud d = new vud();
    public final Runnable a;
    public final Executor b;
    public vud c;

    public vud() {
        this.a = null;
        this.b = null;
    }

    public vud(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
