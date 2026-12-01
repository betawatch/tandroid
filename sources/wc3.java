// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wc3 extends v64 implements Executor {
    public static final wc3 c = new wc3();
    public static final ty2 d;

    static {
        xec xecVar = xec.c;
        int i = emb.a;
        if (64 >= i) {
            i = 64;
        }
        d = xecVar.e(m5f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(d44.a, runnable);
    }

    @Override // ty2
    public final String toString() {
        return "Dispatchers.IO";
    }
}
