// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x8g {
    public final /* synthetic */ pg1 a;

    public x8g(pg1 pg1Var) {
        this.a = pg1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((x8g) it.next()).a();
        }
    }

    public final void b(int i) {
        pg1 pg1Var = this.a;
        pg1.g(pg1Var, i);
        pg1Var.d(i);
        Iterator it = new HashSet(pg1Var.d).iterator();
        while (it.hasNext()) {
            ((x8g) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((x8g) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((x8g) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((x8g) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((x8g) it.next()).f();
        }
    }
}
