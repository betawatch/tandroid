// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class xs2 extends ph0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // ph0
    public final void e() {
        for (ws2 ws2Var : this.i.values()) {
            ws2Var.a.d(ws2Var.b);
        }
    }

    @Override // ph0
    public final void g() {
        for (ws2 ws2Var : this.i.values()) {
            ws2Var.a.f(ws2Var.b);
        }
    }

    @Override // ph0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((ws2) it.next()).a.k();
        }
    }

    @Override // ph0
    public void q() {
        HashMap hashMap = this.i;
        for (ws2 ws2Var : hashMap.values()) {
            ph0 ph0Var = ws2Var.a;
            vs2 vs2Var = ws2Var.c;
            ph0Var.p(ws2Var.b);
            ph0Var.s(vs2Var);
            ph0Var.r(vs2Var);
        }
        hashMap.clear();
    }

    public abstract s37 u(Integer num, s37 s37Var);

    public abstract void x(Integer num, ph0 ph0Var, xxb xxbVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [t37, us2] */
    public final void y(final Integer num, ph0 ph0Var) {
        HashMap hashMap = this.i;
        w2f.f(!hashMap.containsKey(num));
        ?? r1 = new t37() { // from class: us2
            @Override // t37
            public final void a(ph0 ph0Var2, xxb xxbVar) {
                xs2.this.x(num, ph0Var2, xxbVar);
            }
        };
        vs2 vs2Var = new vs2(this, num);
        hashMap.put(num, new ws2(ph0Var, r1, vs2Var));
        Handler handler = this.j;
        handler.getClass();
        ph0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ph0Var.c.d;
        v37 v37Var = new v37();
        v37Var.a = handler;
        v37Var.b = vs2Var;
        copyOnWriteArrayList.add(v37Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = ph0Var.d.c;
        mt3 mt3Var = new mt3();
        mt3Var.a = handler2;
        mt3Var.b = vs2Var;
        copyOnWriteArrayList2.add(mt3Var);
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        kc3 kc3Var = this.h;
        kc3Var.getClass();
        ph0Var.l(r1, ol8Var, kc3Var);
        if (this.b.isEmpty()) {
            ph0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
