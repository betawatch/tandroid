// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xuf {
    public final /* synthetic */ se1 a;

    public xuf(se1 se1Var) {
        this.a = se1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((xuf) it.next()).a();
        }
    }

    public final void b(int i) {
        se1 se1Var = this.a;
        se1.g(se1Var, i);
        se1Var.d(i);
        Iterator it = new HashSet(se1Var.d).iterator();
        while (it.hasNext()) {
            ((xuf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((xuf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((xuf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((xuf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((xuf) it.next()).f();
        }
    }
}
