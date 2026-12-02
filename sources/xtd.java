// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xtd {
    public static final xtd d = new xtd();
    public final Runnable a;
    public final Executor b;
    public xtd c;

    public xtd() {
        this.a = null;
        this.b = null;
    }

    public xtd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
