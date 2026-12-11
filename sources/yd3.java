// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yd3 extends w74 implements Executor {
    public static final yd3 c = new yd3();
    public static final tz2 d;

    static {
        aic aicVar = aic.c;
        int i = lpb.a;
        if (64 >= i) {
            i = 64;
        }
        d = aicVar.e(v8f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(e54.a, runnable);
    }

    @Override // tz2
    public final String toString() {
        return "Dispatchers.IO";
    }
}
