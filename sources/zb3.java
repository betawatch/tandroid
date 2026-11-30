// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zb3 extends x54 implements Executor {
    public static final zb3 c = new zb3();
    public static final yx2 d;

    static {
        lcc lccVar = lcc.c;
        int i = sjb.a;
        if (64 >= i) {
            i = 64;
        }
        d = lccVar.e(p2f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(d34.a, runnable);
    }

    @Override // yx2
    public final String toString() {
        return "Dispatchers.IO";
    }
}
