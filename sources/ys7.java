// default package

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ys7 implements Closeable, df6 {
    public static final pa5 e = new pa5("MobileVisionBase", "");
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final tu6 b;
    public final CancellationTokenSource c;
    public final Executor d;

    public ys7(tu6 tu6Var, Executor executor) {
        this.b = tu6Var;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.c = cancellationTokenSource;
        this.d = executor;
        ((AtomicInteger) tu6Var.b).incrementAndGet();
        tu6Var.a(executor, r1e.a, cancellationTokenSource.getToken()).addOnFailureListener(e4g.f);
    }

    public final synchronized Task c(q16 q16Var) {
        if (this.a.get()) {
            return Tasks.forException(new us7("This detector is already closed!", 14));
        }
        if (q16Var.b < 32 || q16Var.c < 32) {
            return Tasks.forException(new us7("InputImage width and height should be at least 32!", 3));
        }
        return this.b.a(this.d, new r1b(this, q16Var), this.c.getToken());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @z68(ue6.ON_DESTROY)
    public synchronized void close() {
        if (!this.a.getAndSet(true)) {
            this.c.cancel();
            this.b.t(this.d);
        }
    }
}
