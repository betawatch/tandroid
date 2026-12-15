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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class y56 implements w56 {
    public final ndf a;
    public final udf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final pwe f;

    public y56(zle zleVar, ndf ndfVar, Executor executor) {
        this.a = ndfVar;
        this.c = executor;
        this.d = new AtomicReference(zleVar);
        zleVar.getClass();
        this.f = pwe.b;
        this.b = new udf(cn7.c().b(), (byte) 0);
    }

    public static final gwe e() {
        q1e q1eVar = new q1e();
        q1eVar.a = Float.valueOf(-1.0f);
        return new gwe(q1eVar);
    }

    @Override // p28
    public final yb4[] a() {
        return this.f == pwe.b ? q28.a : new yb4[]{q28.b};
    }

    public final Task c(final String str) {
        n7f.i(str, "Text can not be null");
        final zle zleVar = (zle) this.d.get();
        n7f.j("LanguageIdentification has been closed", zleVar != null);
        final boolean z = !((AtomicBoolean) zleVar.c).get();
        return zleVar.a(this.c, new Callable() { // from class: e9e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                y56 y56Var = y56.this;
                zle zleVar2 = zleVar;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = zleVar2.h(str2.substring(0, Math.min(str2.length(), uv7.d3)));
                    vle vleVar = new vle();
                    cw2 cw2Var = new cw2();
                    cw2Var.a = h;
                    vleVar.a = new y1f(cw2Var);
                    y56Var.d(elapsedRealtime, z2, new b3f(vleVar), vwe.b);
                    return h;
                } catch (RuntimeException e) {
                    y56Var.d(elapsedRealtime, z2, null, vwe.c);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override // w56, java.io.Closeable, java.lang.AutoCloseable
    @p08(q96.ON_DESTROY)
    public void close() {
        zle zleVar = (zle) this.d.getAndSet(null);
        if (zleVar == null) {
            return;
        }
        this.e.cancel();
        zleVar.g(this.c);
        s9d s9dVar = new s9d();
        s9dVar.c = this.f;
        dyd dydVar = new dyd((byte) 9);
        dydVar.c = e();
        s9dVar.d = new b4f(dydVar);
        oy oyVar = new oy(s9dVar, 1);
        ndf ndfVar = this.a;
        Task task = ndfVar.e;
        n4c.c(1, new re1(ndfVar, oyVar, dxe.d, task.isSuccessful() ? (String) task.getResult() : n96.c.a(ndfVar.g), (byte) 3));
    }

    public final void d(long j, boolean z, b3f b3fVar, vwe vweVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        ndf ndfVar = this.a;
        dxe dxeVar = dxe.b;
        ndfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = ndfVar.i;
        if (hashMap.get(dxeVar) == null || elapsedRealtime2 - ((Long) hashMap.get(dxeVar)).longValue() > 30000) {
            hashMap.put(dxeVar, Long.valueOf(elapsedRealtime2));
            dyd dydVar = new dyd((byte) 9);
            dydVar.c = e();
            dyd dydVar2 = new dyd((byte) 8);
            dydVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            dydVar2.d = Boolean.valueOf(z);
            dydVar2.c = vweVar;
            dydVar.b = new dve(dydVar2);
            if (b3fVar != null) {
                dydVar.d = b3fVar;
            }
            s9d s9dVar = new s9d();
            s9dVar.c = this.f;
            s9dVar.d = new b4f(dydVar);
            oy oyVar = new oy(s9dVar, 0);
            Task task = ndfVar.e;
            n4c.c(1, new re1(ndfVar, oyVar, dxeVar, task.isSuccessful() ? (String) task.getResult() : n96.c.a(ndfVar.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        udf udfVar = this.b;
        int i = this.f == pwe.b ? 24603 : 24602;
        short s = vweVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (udfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (udfVar.b.get() == -1 || elapsedRealtime3 - udfVar.b.get() > 1800000) {
                udfVar.a.i(new qub(0, Arrays.asList(new um7(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(udfVar, elapsedRealtime3, (byte) 11));
            }
        }
    }
}
