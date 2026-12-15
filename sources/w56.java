// default package

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class w56 implements u56 {
    public final ldf a;
    public final sdf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final nwe f;

    public w56(xle xleVar, ldf ldfVar, Executor executor) {
        this.a = ldfVar;
        this.c = executor;
        this.d = new AtomicReference(xleVar);
        xleVar.getClass();
        this.f = nwe.b;
        this.b = new sdf(an7.c().b(), (byte) 0);
    }

    public static final ewe e() {
        o1e o1eVar = new o1e();
        o1eVar.a = Float.valueOf(-1.0f);
        return new ewe(o1eVar);
    }

    @Override // m28
    public final yb4[] a() {
        return this.f == nwe.b ? n28.a : new yb4[]{n28.b};
    }

    public final Task c(final String str) {
        l7f.i(str, "Text can not be null");
        final xle xleVar = (xle) this.d.get();
        l7f.j("LanguageIdentification has been closed", xleVar != null);
        final boolean z = !((AtomicBoolean) xleVar.c).get();
        return xleVar.a(this.c, new Callable() { // from class: c9e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                w56 w56Var = w56.this;
                xle xleVar2 = xleVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = xleVar2.h(str2.substring(0, Math.min(str2.length(), sv7.d3)));
                    tle tleVar = new tle();
                    cw2 cw2Var = new cw2();
                    cw2Var.a = h;
                    tleVar.a = new w1f(cw2Var);
                    w56Var.d(elapsedRealtime, z2, new z2f(tleVar), twe.b);
                    return h;
                } catch (RuntimeException e) {
                    w56Var.d(elapsedRealtime, z2, null, twe.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override // u56, java.io.Closeable, java.lang.AutoCloseable
    @n08(o96.ON_DESTROY)
    public void close() {
        xle xleVar = (xle) this.d.getAndSet(null);
        if (xleVar == null) {
            return;
        }
        this.e.cancel();
        xleVar.g(this.c);
        q9d q9dVar = new q9d();
        q9dVar.c = this.f;
        byd bydVar = new byd((byte) 9);
        bydVar.c = e();
        q9dVar.d = new z3f(bydVar);
        oy oyVar = new oy(q9dVar, 1);
        ldf ldfVar = this.a;
        Task task = ldfVar.e;
        l4c.c(1, new re1(ldfVar, oyVar, bxe.d, task.isSuccessful() ? (String) task.getResult() : l96.c.a(ldfVar.g), (byte) 3));
    }

    public final void d(long j, boolean z, z2f z2fVar, twe tweVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        ldf ldfVar = this.a;
        bxe bxeVar = bxe.b;
        ldfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = ldfVar.i;
        if (hashMap.get(bxeVar) == null || elapsedRealtime2 - ((Long) hashMap.get(bxeVar)).longValue() > 30000) {
            hashMap.put(bxeVar, Long.valueOf(elapsedRealtime2));
            byd bydVar = new byd((byte) 9);
            bydVar.c = e();
            byd bydVar2 = new byd((byte) 8);
            bydVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            bydVar2.d = Boolean.valueOf(z);
            bydVar2.c = tweVar;
            bydVar.b = new bve(bydVar2);
            if (z2fVar != null) {
                bydVar.d = z2fVar;
            }
            q9d q9dVar = new q9d();
            q9dVar.c = this.f;
            q9dVar.d = new z3f(bydVar);
            oy oyVar = new oy(q9dVar, 0);
            Task task = ldfVar.e;
            l4c.c(1, new re1(ldfVar, oyVar, bxeVar, task.isSuccessful() ? (String) task.getResult() : l96.c.a(ldfVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        sdf sdfVar = this.b;
        int i = this.f == nwe.b ? 24603 : 24602;
        short s = tweVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (sdfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (sdfVar.b.get() == -1 || elapsedRealtime3 - sdfVar.b.get() > 1800000) {
                sdfVar.a.i(new oub(0, Arrays.asList(new sm7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(sdfVar, elapsedRealtime3, (byte) 11));
            }
        }
    }
}
