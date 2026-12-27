// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yrh {
    public final /* synthetic */ kg1 a;

    public yrh(kg1 kg1Var) {
        this.a = kg1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((yrh) it.next()).a();
        }
    }

    public final void b(int i) {
        kg1 kg1Var = this.a;
        kg1.g(kg1Var, i);
        kg1Var.d(i);
        Iterator it = new HashSet(kg1Var.d).iterator();
        while (it.hasNext()) {
            ((yrh) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((yrh) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((yrh) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((yrh) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((yrh) it.next()).f();
        }
    }
}
