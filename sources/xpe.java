// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xpe extends mo6 {
    public boolean d;
    public final yaf e;
    public final fpd f;
    public final ohf h;
    public final obf n;

    public xpe(xr5 xr5Var, fpd fpdVar, ohf ohfVar) {
        super((byte) 1);
        this.d = true;
        f5f.i(xr5Var, "ImageLabelerOptions can not be null");
        this.f = fpdVar;
        this.h = ohfVar;
        raf rafVar = new raf();
        rafVar.a = Float.valueOf(xr5Var.a);
        this.e = new yaf(rafVar);
        this.n = new obf(zl7.c().b(), (byte) 1);
    }

    @Override // ys2
    public final synchronized void d() {
        this.f.zzb();
        ohf ohfVar = this.h;
        dq dqVar = new dq();
        dqVar.c = g6f.b;
        qec qecVar = new qec((byte) 19, false);
        qecVar.b = this.e;
        upd updVar = fqd.f;
        Object[] objArr = {l6f.b};
        mef.a(1, objArr);
        qecVar.c = new ysd(1, objArr);
        dqVar.d = new oaf(qecVar);
        gwb.c(1, new ne1(ohfVar, new ny(dqVar, 0), r6f.e, ohfVar.b(), (byte) 4));
    }

    @Override // ys2
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        ohf ohfVar = this.h;
        dq dqVar = new dq();
        dqVar.c = g6f.b;
        gwb.c(1, new ne1(ohfVar, new ny(dqVar, 0), r6f.d, ohfVar.b(), (byte) 4));
    }

    @Override // mo6
    public final Object h(vv5 vv5Var) {
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(vv5Var);
                i(l6f.b, vv5Var, elapsedRealtime);
                this.d = false;
            } catch (am7 e) {
                i(e.a == 14 ? l6f.c : l6f.d, vv5Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void i(l6f l6fVar, vv5 vv5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        ohf ohfVar = this.h;
        r6f r6fVar = r6f.b;
        ohfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (ohfVar.c(r6fVar, elapsedRealtime2)) {
            ohfVar.i.put(r6fVar, Long.valueOf(elapsedRealtime2));
            dq dqVar = new dq();
            dqVar.c = g6f.b;
            r0e r0eVar = new r0e((byte) 10);
            ao2 ao2Var = new ao2((byte) 20, z);
            ao2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            ao2Var.c = l6fVar;
            ao2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            ao2Var.e = bool;
            ao2Var.f = bool;
            r0eVar.b = new y4f(ao2Var);
            Bitmap bitmap = vv5Var.a;
            f5f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            sxa sxaVar = new sxa((byte) 18, z);
            sxaVar.b = w3f.b;
            sxaVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            r0eVar.d = new g4f(sxaVar);
            r0eVar.c = this.e;
            dqVar.e = new daf(r0eVar);
            gwb.c(1, new ne1(ohfVar, new ny(dqVar, 0), r6fVar, ohfVar.b(), (byte) 4));
        }
        r0e r0eVar2 = new r0e((byte) 3);
        r0eVar2.d = this.e;
        r0eVar2.b = l6fVar;
        r0eVar2.c = Boolean.valueOf(this.d);
        gwb.c(1, new ihf(this.h, new r2e(r0eVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        obf obfVar = this.n;
        short s = l6fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (obfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (obfVar.b.get() == -1 || elapsedRealtime3 - obfVar.b.get() > 1800000) {
                obfVar.a.i(new rsb(0, Arrays.asList(new rl7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new xi2(obfVar, elapsedRealtime3, (byte) 11));
            }
        }
    }
}
