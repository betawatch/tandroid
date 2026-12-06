// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vd3 extends t74 implements Executor {
    public static final vd3 c = new vd3();
    public static final rz2 d;

    static {
        qhc qhcVar = qhc.c;
        int i = tob.a;
        if (64 >= i) {
            i = 64;
        }
        d = qhcVar.e(j8f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(c54.a, runnable);
    }

    @Override // rz2
    public final String toString() {
        return "Dispatchers.IO";
    }
}
