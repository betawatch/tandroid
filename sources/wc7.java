// default package

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wc7 {
    public final ew8 a;
    public final pf3 b;
    public final ce4 f;
    public final ef3 i;
    public final tzb j;
    public boolean l;
    public d2b k = new d2b();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public wc7(ce4 ce4Var, ef3 ef3Var, tzb tzbVar, ew8 ew8Var, pf3 pf3Var) {
        this.a = ew8Var;
        this.b = pf3Var;
        this.f = ce4Var;
        this.i = ef3Var;
        this.j = tzbVar;
    }

    public final nud a(int i, ArrayList arrayList, d2b d2bVar) {
        if (!arrayList.isEmpty()) {
            this.k = d2bVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                vc7 vc7Var = (vc7) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    vc7 vc7Var2 = (vc7) arrayList2.get(i2 - 1);
                    vc7Var.d = vc7Var2.a.o.e.o() + vc7Var2.d;
                    vc7Var.e = false;
                    vc7Var.c.clear();
                } else {
                    vc7Var.d = 0;
                    vc7Var.e = false;
                    vc7Var.c.clear();
                }
                int o = vc7Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((vc7) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, vc7Var);
                this.e.put(vc7Var.b, vc7Var);
                if (this.l) {
                    e(vc7Var);
                    if (this.d.isEmpty()) {
                        this.h.add(vc7Var);
                    } else {
                        uc7 uc7Var = (uc7) this.g.get(vc7Var);
                        if (uc7Var != null) {
                            uc7Var.a.d(uc7Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final nud b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return nud.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            vc7 vc7Var = (vc7) arrayList.get(i2);
            vc7Var.d = i;
            i += vc7Var.a.o.e.o();
        }
        return new nw8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            vc7 vc7Var = (vc7) it.next();
            if (vc7Var.c.isEmpty()) {
                uc7 uc7Var = (uc7) this.g.get(vc7Var);
                if (uc7Var != null) {
                    uc7Var.a.d(uc7Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(vc7 vc7Var) {
        if (vc7Var.e && vc7Var.c.isEmpty()) {
            uc7 uc7Var = (uc7) this.g.remove(vc7Var);
            uc7Var.getClass();
            tc7 tc7Var = uc7Var.c;
            kj0 kj0Var = uc7Var.a;
            kj0Var.p(uc7Var.b);
            kj0Var.s(tc7Var);
            kj0Var.r(tc7Var);
            this.h.remove(vc7Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [kc7, pc7] */
    public final void e(vc7 vc7Var) {
        qy6 qy6Var = vc7Var.a;
        ?? r1 = new kc7() { // from class: pc7
            @Override // kc7
            public final void a(kj0 kj0Var, nud nudVar) {
                tzb tzbVar = wc7.this.f.h;
                tzbVar.i(2);
                tzbVar.j(22);
            }
        };
        tc7 tc7Var = new tc7(this, vc7Var);
        this.g.put(vc7Var, new uc7(qy6Var, r1, tc7Var));
        Handler handler = new Handler(ufe.B(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) qy6Var.c.d;
        mc7 mc7Var = new mc7();
        mc7Var.a = handler;
        mc7Var.b = tc7Var;
        copyOnWriteArrayList.add(mc7Var);
        Handler handler2 = new Handler(ufe.B(), null);
        CopyOnWriteArrayList copyOnWriteArrayList2 = qy6Var.d.c;
        ay3 ay3Var = new ay3();
        ay3Var.a = handler2;
        ay3Var.b = tc7Var;
        copyOnWriteArrayList2.add(ay3Var);
        qy6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            vc7 vc7Var = (vc7) arrayList.remove(i3);
            this.e.remove(vc7Var.b);
            int i4 = -vc7Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((vc7) arrayList.get(i5)).d += i4;
            }
            vc7Var.e = true;
            if (this.l) {
                d(vc7Var);
            }
        }
    }
}
