// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class ys2 extends qh0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // qh0
    public final void e() {
        for (xs2 xs2Var : this.i.values()) {
            xs2Var.a.d(xs2Var.b);
        }
    }

    @Override // qh0
    public final void g() {
        for (xs2 xs2Var : this.i.values()) {
            xs2Var.a.f(xs2Var.b);
        }
    }

    @Override // qh0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((xs2) it.next()).a.k();
        }
    }

    @Override // qh0
    public void q() {
        HashMap hashMap = this.i;
        for (xs2 xs2Var : hashMap.values()) {
            qh0 qh0Var = xs2Var.a;
            ws2 ws2Var = xs2Var.c;
            qh0Var.p(xs2Var.b);
            qh0Var.s(ws2Var);
            qh0Var.r(ws2Var);
        }
        hashMap.clear();
    }

    public abstract d47 u(Integer num, d47 d47Var);

    public abstract void x(Integer num, qh0 qh0Var, nzb nzbVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [e47, vs2] */
    public final void y(final Integer num, qh0 qh0Var) {
        HashMap hashMap = this.i;
        q4f.f(!hashMap.containsKey(num));
        ?? r1 = new e47() { // from class: vs2
            @Override // e47
            public final void a(qh0 qh0Var2, nzb nzbVar) {
                ys2.this.x(num, qh0Var2, nzbVar);
            }
        };
        ws2 ws2Var = new ws2(this, num);
        hashMap.put(num, new xs2(qh0Var, r1, ws2Var));
        Handler handler = this.j;
        handler.getClass();
        qh0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) qh0Var.c.d;
        g47 g47Var = new g47();
        g47Var.a = handler;
        g47Var.b = ws2Var;
        copyOnWriteArrayList.add(g47Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = qh0Var.d.c;
        ot3 ot3Var = new ot3();
        ot3Var.a = handler2;
        ot3Var.b = ws2Var;
        copyOnWriteArrayList2.add(ot3Var);
        vm8 vm8Var = this.g;
        vm8Var.getClass();
        kc3 kc3Var = this.h;
        kc3Var.getClass();
        qh0Var.l(r1, vm8Var, kc3Var);
        if (this.b.isEmpty()) {
            qh0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
