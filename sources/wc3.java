// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
