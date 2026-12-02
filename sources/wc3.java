// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class wc3 extends u64 implements Executor {
    public static final wc3 c = new wc3();
    public static final ty2 d;

    static {
        zec zecVar = zec.c;
        int i = fmb.a;
        if (64 >= i) {
            i = 64;
        }
        d = zecVar.e(n5f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(c44.a, runnable);
    }

    @Override // ty2
    public final String toString() {
        return "Dispatchers.IO";
    }
}
