// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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

    public abstract t37 u(Integer num, t37 t37Var);

    public abstract void x(Integer num, qh0 qh0Var, wxb wxbVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [u37, vs2] */
    public final void y(final Integer num, qh0 qh0Var) {
        HashMap hashMap = this.i;
        v2f.f(!hashMap.containsKey(num));
        ?? r1 = new u37() { // from class: vs2
            @Override // u37
            public final void a(qh0 qh0Var2, wxb wxbVar) {
                ys2.this.x(num, qh0Var2, wxbVar);
            }
        };
        ws2 ws2Var = new ws2(this, num);
        hashMap.put(num, new xs2(qh0Var, r1, ws2Var));
        Handler handler = this.j;
        handler.getClass();
        qh0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) qh0Var.c.d;
        w37 w37Var = new w37();
        w37Var.a = handler;
        w37Var.b = ws2Var;
        copyOnWriteArrayList.add(w37Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = qh0Var.d.c;
        nt3 nt3Var = new nt3();
        nt3Var.a = handler2;
        nt3Var.b = ws2Var;
        copyOnWriteArrayList2.add(nt3Var);
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        lc3 lc3Var = this.h;
        lc3Var.getClass();
        qh0Var.l(r1, ol8Var, lc3Var);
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
