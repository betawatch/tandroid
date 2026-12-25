// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class yv2 extends nj0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // nj0
    public final void e() {
        for (xv2 xv2Var : this.i.values()) {
            xv2Var.a.d(xv2Var.b);
        }
    }

    @Override // nj0
    public final void g() {
        for (xv2 xv2Var : this.i.values()) {
            xv2Var.a.f(xv2Var.b);
        }
    }

    @Override // nj0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((xv2) it.next()).a.k();
        }
    }

    @Override // nj0
    public void q() {
        HashMap hashMap = this.i;
        for (xv2 xv2Var : hashMap.values()) {
            nj0 nj0Var = xv2Var.a;
            wv2 wv2Var = xv2Var.c;
            nj0Var.p(xv2Var.b);
            nj0Var.s(wv2Var);
            nj0Var.r(wv2Var);
        }
        hashMap.clear();
    }

    public abstract qc7 u(Integer num, qc7 qc7Var);

    public abstract void x(Integer num, nj0 nj0Var, lbc lbcVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [rc7, vv2] */
    public final void y(final Integer num, nj0 nj0Var) {
        HashMap hashMap = this.i;
        tjf.f(!hashMap.containsKey(num));
        ?? r1 = new rc7() { // from class: vv2
            @Override // rc7
            public final void a(nj0 nj0Var2, lbc lbcVar) {
                yv2.this.x(num, nj0Var2, lbcVar);
            }
        };
        wv2 wv2Var = new wv2(this, num);
        hashMap.put(num, new xv2(nj0Var, r1, wv2Var));
        Handler handler = this.j;
        handler.getClass();
        nj0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) nj0Var.c.d;
        tc7 tc7Var = new tc7();
        tc7Var.a = handler;
        tc7Var.b = wv2Var;
        copyOnWriteArrayList.add(tc7Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = nj0Var.d.c;
        fy3 fy3Var = new fy3();
        fy3Var.a = handler2;
        fy3Var.b = wv2Var;
        copyOnWriteArrayList2.add(fy3Var);
        jw8 jw8Var = this.g;
        jw8Var.getClass();
        wf3 wf3Var = this.h;
        wf3Var.getClass();
        nj0Var.l(r1, jw8Var, wf3Var);
        if (this.b.isEmpty()) {
            nj0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
