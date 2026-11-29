// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yc3 extends s64 implements Executor {
    public static final yc3 c = new yc3();
    public static final vy2 d;

    static {
        wcc wccVar = wcc.c;
        int i = ckb.a;
        if (64 >= i) {
            i = 64;
        }
        d = wccVar.e(b3f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(z34.a, runnable);
    }

    @Override // vy2
    public final String toString() {
        return "Dispatchers.IO";
    }
}
