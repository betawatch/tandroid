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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class x46 implements v46 {
    public final hbf a;
    public final obf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final iue f;

    public x46(sje sjeVar, hbf hbfVar, Executor executor) {
        this.a = hbfVar;
        this.c = executor;
        this.d = new AtomicReference(sjeVar);
        sjeVar.getClass();
        this.f = iue.b;
        this.b = new obf(zl7.c().b(), (byte) 0);
    }

    public static final zte e() {
        lrd lrdVar = new lrd();
        lrdVar.a = Float.valueOf(-1.0f);
        return new zte(lrdVar);
    }

    @Override // f18
    public final hb4[] a() {
        return this.f == iue.b ? g18.a : new hb4[]{g18.b};
    }

    public final Task c(final String str) {
        f5f.i(str, "Text can not be null");
        final sje sjeVar = (sje) this.d.get();
        f5f.j("LanguageIdentification has been closed", sjeVar != null);
        final boolean z = !((AtomicBoolean) sjeVar.c).get();
        return sjeVar.a(this.c, new Callable() { // from class: y6e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                x46 x46Var = x46.this;
                sje sjeVar2 = sjeVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = sjeVar2.h(str2.substring(0, Math.min(str2.length(), ru7.d3)));
                    r6d r6dVar = new r6d((byte) 12);
                    c26 c26Var = new c26((byte) 2);
                    c26Var.b = h;
                    r6dVar.b = new rze(c26Var);
                    x46Var.d(elapsedRealtime, z2, new u0f(r6dVar), oue.b);
                    return h;
                } catch (RuntimeException e) {
                    x46Var.d(elapsedRealtime, z2, null, oue.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override // v46, java.io.Closeable, java.lang.AutoCloseable
    @kz7(p86.ON_DESTROY)
    public void close() {
        sje sjeVar = (sje) this.d.getAndSet(null);
        if (sjeVar == null) {
            return;
        }
        this.e.cancel();
        sjeVar.g(this.c);
        k7d k7dVar = new k7d();
        k7dVar.c = this.f;
        r0e r0eVar = new r0e((byte) 8);
        r0eVar.c = e();
        k7dVar.d = new u1f(r0eVar);
        ny nyVar = new ny(k7dVar, 1);
        hbf hbfVar = this.a;
        Task task = hbfVar.e;
        gwb.c(1, new ne1(hbfVar, nyVar, wue.d, task.isSuccessful() ? (String) task.getResult() : m86.c.a(hbfVar.g), (byte) 3));
    }

    public final void d(long j, boolean z, u0f u0fVar, oue oueVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        hbf hbfVar = this.a;
        wue wueVar = wue.b;
        hbfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = hbfVar.i;
        if (hashMap.get(wueVar) == null || elapsedRealtime2 - ((Long) hashMap.get(wueVar)).longValue() > 30000) {
            hashMap.put(wueVar, Long.valueOf(elapsedRealtime2));
            r0e r0eVar = new r0e((byte) 8);
            r0eVar.c = e();
            r0e r0eVar2 = new r0e((byte) 7);
            r0eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            r0eVar2.d = Boolean.valueOf(z);
            r0eVar2.c = oueVar;
            r0eVar.b = new wse(r0eVar2);
            if (u0fVar != null) {
                r0eVar.d = u0fVar;
            }
            k7d k7dVar = new k7d();
            k7dVar.c = this.f;
            k7dVar.d = new u1f(r0eVar);
            ny nyVar = new ny(k7dVar, 0);
            Task task = hbfVar.e;
            gwb.c(1, new ne1(hbfVar, nyVar, wueVar, task.isSuccessful() ? (String) task.getResult() : m86.c.a(hbfVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        obf obfVar = this.b;
        int i = this.f == iue.b ? 24603 : 24602;
        short s = oueVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (obfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (obfVar.b.get() == -1 || elapsedRealtime3 - obfVar.b.get() > 1800000) {
                obfVar.a.i(new rsb(0, Arrays.asList(new rl7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new xi2(obfVar, elapsedRealtime3, (byte) 10));
            }
        }
    }
}
