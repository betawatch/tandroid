// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wtd {
    public static final wtd d = new wtd();
    public final Runnable a;
    public final Executor b;
    public wtd c;

    public wtd() {
        this.a = null;
        this.b = null;
    }

    public wtd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
