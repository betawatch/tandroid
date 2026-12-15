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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class v56 implements t56 {
    public final jdf a;
    public final qdf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final lwe f;

    public v56(vle vleVar, jdf jdfVar, Executor executor) {
        this.a = jdfVar;
        this.c = executor;
        this.d = new AtomicReference(vleVar);
        vleVar.getClass();
        this.f = lwe.b;
        this.b = new qdf(zm7.c().b(), (byte) 0);
    }

    public static final cwe e() {
        m1e m1eVar = new m1e();
        m1eVar.a = Float.valueOf(-1.0f);
        return new cwe(m1eVar);
    }

    @Override // l28
    public final xb4[] a() {
        return this.f == lwe.b ? m28.a : new xb4[]{m28.b};
    }

    public final Task c(final String str) {
        j7f.i(str, "Text can not be null");
        final vle vleVar = (vle) this.d.get();
        j7f.j("LanguageIdentification has been closed", vleVar != null);
        final boolean z = !((AtomicBoolean) vleVar.c).get();
        return vleVar.a(this.c, new Callable() { // from class: a9e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                v56 v56Var = v56.this;
                vle vleVar2 = vleVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = vleVar2.h(str2.substring(0, Math.min(str2.length(), rv7.d3)));
                    rle rleVar = new rle();
                    cw2 cw2Var = new cw2();
                    cw2Var.a = h;
                    rleVar.a = new u1f(cw2Var);
                    v56Var.d(elapsedRealtime, z2, new x2f(rleVar), rwe.b);
                    return h;
                } catch (RuntimeException e) {
                    v56Var.d(elapsedRealtime, z2, null, rwe.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override // t56, java.io.Closeable, java.lang.AutoCloseable
    @m08(n96.ON_DESTROY)
    public void close() {
        vle vleVar = (vle) this.d.getAndSet(null);
        if (vleVar == null) {
            return;
        }
        this.e.cancel();
        vleVar.g(this.c);
        o9d o9dVar = new o9d();
        o9dVar.c = this.f;
        zxd zxdVar = new zxd((byte) 9);
        zxdVar.c = e();
        o9dVar.d = new x3f(zxdVar);
        oy oyVar = new oy(o9dVar, 1);
        jdf jdfVar = this.a;
        Task task = jdfVar.e;
        j4c.c(1, new re1(jdfVar, oyVar, zwe.d, task.isSuccessful() ? (String) task.getResult() : k96.c.a(jdfVar.g), (byte) 3));
    }

    public final void d(long j, boolean z, x2f x2fVar, rwe rweVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        jdf jdfVar = this.a;
        zwe zweVar = zwe.b;
        jdfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = jdfVar.i;
        if (hashMap.get(zweVar) == null || elapsedRealtime2 - ((Long) hashMap.get(zweVar)).longValue() > 30000) {
            hashMap.put(zweVar, Long.valueOf(elapsedRealtime2));
            zxd zxdVar = new zxd((byte) 9);
            zxdVar.c = e();
            zxd zxdVar2 = new zxd((byte) 8);
            zxdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            zxdVar2.d = Boolean.valueOf(z);
            zxdVar2.c = rweVar;
            zxdVar.b = new zue(zxdVar2);
            if (x2fVar != null) {
                zxdVar.d = x2fVar;
            }
            o9d o9dVar = new o9d();
            o9dVar.c = this.f;
            o9dVar.d = new x3f(zxdVar);
            oy oyVar = new oy(o9dVar, 0);
            Task task = jdfVar.e;
            j4c.c(1, new re1(jdfVar, oyVar, zweVar, task.isSuccessful() ? (String) task.getResult() : k96.c.a(jdfVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        qdf qdfVar = this.b;
        int i = this.f == lwe.b ? 24603 : 24602;
        short s = rweVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (qdfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (qdfVar.b.get() == -1 || elapsedRealtime3 - qdfVar.b.get() > 1800000) {
                qdfVar.a.i(new mub(0, Arrays.asList(new rm7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(qdfVar, elapsedRealtime3, (byte) 11));
            }
        }
    }
}
