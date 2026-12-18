// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class xu2 extends ni0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // ni0
    public final void e() {
        for (wu2 wu2Var : this.i.values()) {
            wu2Var.a.d(wu2Var.b);
        }
    }

    @Override // ni0
    public final void g() {
        for (wu2 wu2Var : this.i.values()) {
            wu2Var.a.f(wu2Var.b);
        }
    }

    @Override // ni0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((wu2) it.next()).a.k();
        }
    }

    @Override // ni0
    public void q() {
        HashMap hashMap = this.i;
        for (wu2 wu2Var : hashMap.values()) {
            ni0 ni0Var = wu2Var.a;
            vu2 vu2Var = wu2Var.c;
            ni0Var.p(wu2Var.b);
            ni0Var.s(vu2Var);
            ni0Var.r(vu2Var);
        }
        hashMap.clear();
    }

    public abstract sb7 u(Integer num, sb7 sb7Var);

    public abstract void x(Integer num, ni0 ni0Var, uac uacVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [tb7, uu2] */
    public final void y(final Integer num, ni0 ni0Var) {
        HashMap hashMap = this.i;
        nif.f(!hashMap.containsKey(num));
        ?? r1 = new tb7() { // from class: uu2
            @Override // tb7
            public final void a(ni0 ni0Var2, uac uacVar) {
                xu2.this.x(num, ni0Var2, uacVar);
            }
        };
        vu2 vu2Var = new vu2(this, num);
        hashMap.put(num, new wu2(ni0Var, r1, vu2Var));
        Handler handler = this.j;
        handler.getClass();
        ni0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ni0Var.c.d;
        vb7 vb7Var = new vb7();
        vb7Var.a = handler;
        vb7Var.b = vu2Var;
        copyOnWriteArrayList.add(vb7Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = ni0Var.d.c;
        zw3 zw3Var = new zw3();
        zw3Var.a = handler2;
        zw3Var.b = vu2Var;
        copyOnWriteArrayList2.add(zw3Var);
        wv8 wv8Var = this.g;
        wv8Var.getClass();
        ve3 ve3Var = this.h;
        ve3Var.getClass();
        ni0Var.l(r1, wv8Var, ve3Var);
        if (this.b.isEmpty()) {
            ni0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
